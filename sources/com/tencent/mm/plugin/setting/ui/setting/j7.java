package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.PopupWindow;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class j7 implements PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ k7 f151698d;

    public j7(k7 k7Var) {
        this.f151698d = k7Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        String strD = nt0.w1.d();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
            strD = nt0.w1.s();
        }
        k7 k7Var = this.f151698d;
        k7Var.f151734d.f150922f.setText(k7Var.f151734d.getString(R.string.uh) + strD);
    }
}
