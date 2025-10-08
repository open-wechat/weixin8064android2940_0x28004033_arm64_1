package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class pn implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn f138694d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f138695e;

    public pn(rn rnVar, View view) {
        this.f138694d = rnVar;
        this.f138695e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rn rnVar = this.f138694d;
        if (rnVar.isShowing()) {
            this.f138695e.getLocationInWindow(rnVar.f138777k);
            int[] iArr = rnVar.f138777k;
            rnVar.f138773g = iArr[0];
            int i16 = iArr[1];
            FrameLayout frameLayout = rnVar.f138768b;
            kotlin.jvm.internal.o.d(frameLayout);
            rnVar.f138774h = (i16 - frameLayout.getMeasuredHeight()) + com.tencent.mm.ui.lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36550dv);
            int i17 = rnVar.f138774h - rnVar.f138775i;
            if (Math.abs(i17) > 100) {
                com.tencent.mm.sdk.platformtools.m2.j(rnVar.f138767a, "update location  yDiff:%s", Integer.valueOf(i17));
                int i18 = rnVar.f138773g;
                rnVar.update(i18 >= 100 ? i18 : 0, rnVar.f138774h, -1, -1);
            }
            rnVar.f138775i = rnVar.f138774h;
        }
    }
}
