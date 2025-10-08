package com.tencent.mm.wallet_core.model;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f200499d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f200500e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f200501f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletTextView f200502g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f200503h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f200504i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ TextView f200505m;

    public b0(View view, double d16, int i16, WalletTextView walletTextView, View view2, View view3, TextView textView) {
        this.f200499d = view;
        this.f200500e = d16;
        this.f200501f = i16;
        this.f200502g = walletTextView;
        this.f200503h = view2;
        this.f200504i = view3;
        this.f200505m = textView;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f200499d;
        int width = view.getWidth();
        long jLongValue = new Double(this.f200500e).longValue();
        int i16 = 0;
        int i17 = 0;
        while (jLongValue != 0) {
            int i18 = (int) (jLongValue % 10);
            jLongValue /= 10;
            i16++;
            i17 = i18;
        }
        if (i16 < this.f200501f) {
            View view2 = this.f200504i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/wallet_core/model/JumpItemUtil$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/wallet_core/model/JumpItemUtil$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        WalletTextView walletTextView = this.f200502g;
        int left = (int) (((this.f200503h.getLeft() + walletTextView.getLeft()) + ((i17 == 1 ? walletTextView.getPaint().measureText("1") : walletTextView.getPaint().measureText("2")) / 2.0f)) - (width / 2));
        if (left == 0) {
            View view3 = this.f200504i;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/wallet_core/model/JumpItemUtil$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/wallet_core/model/JumpItemUtil$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view4 = this.f200504i;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/wallet_core/model/JumpItemUtil$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/wallet_core/model/JumpItemUtil$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f200505m.setText(b2.a(i16));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.leftMargin = left;
        view.setLayoutParams(layoutParams);
    }
}
