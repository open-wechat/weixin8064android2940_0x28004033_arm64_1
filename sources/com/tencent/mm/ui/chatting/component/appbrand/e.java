package com.tencent.mm.ui.chatting.component.appbrand;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import h21.f5;
import qw4.c0;

/* loaded from: classes7.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f187003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f187004e;

    public e(f fVar, Runnable runnable) {
        this.f187004e = fVar;
        this.f187003d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strC;
        f fVar = this.f187004e;
        String strB = c0.b(fVar.f187020d.v());
        if (x8.K0(strB)) {
            strB = fVar.f187020d.v();
            strC = x8.K0(fVar.f187020d.u()) ? c0.c(fVar.f187020d.v()) : fVar.f187020d.u();
        } else {
            strC = c0.c(strB);
        }
        if (fVar.f187005e == 3 && TextUtils.isEmpty(fVar.f187007g.f73060h)) {
            fVar.f187007g.f73060h = strC;
        }
        int i16 = fVar.f187005e;
        if (i16 != 2 && i16 != 3) {
            f5 f5Var = new f5();
            f5Var.f258179a = c0.a(strB);
            f5Var.f258188j = 4;
            f5Var.f258182d = strB;
            f5Var.f258183e = strC;
            fVar.f187007g = f5Var.a();
        }
        Runnable runnable = this.f187003d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
