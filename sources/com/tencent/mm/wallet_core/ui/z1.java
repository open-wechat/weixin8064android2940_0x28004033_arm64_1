package com.tencent.mm.wallet_core.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public abstract class z1 implements View.OnClickListener {
    private static final long DEFAULT_CLICK_LIMIT_TIME = 3000;
    private static final String TAG = "MicroMsg.WalletClickListener";
    private byte _hellAccFlag_;
    private boolean avoidDoubleClick;
    private long clickLimitTime;
    private long lastClickTime;

    public z1(boolean z16) {
        this(z16, DEFAULT_CLICK_LIMIT_TIME);
    }

    public boolean isFastClick() {
        long j16 = this.clickLimitTime;
        if (j16 == 0) {
            j16 = DEFAULT_CLICK_LIMIT_TIME;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastClickTime < j16) {
            return true;
        }
        this.lastClickTime = jCurrentTimeMillis;
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wallet_core/ui/WalletOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.avoidDoubleClick && isFastClick()) {
            ie0.a.h(this, "com/tencent/mm/wallet_core/ui/WalletOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        onRealClick(view);
        b0.e(view);
        ie0.a.h(this, "com/tencent/mm/wallet_core/ui/WalletOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public abstract void onRealClick(View view);

    public z1(boolean z16, long j16) {
        this.avoidDoubleClick = z16;
        this.clickLimitTime = j16;
    }
}
