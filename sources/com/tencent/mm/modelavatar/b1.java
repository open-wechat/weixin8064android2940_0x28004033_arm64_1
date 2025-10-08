package com.tencent.mm.modelavatar;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import rg0.j1;

@cv4.b
/* loaded from: classes8.dex */
public class b1 extends bv4.w {

    /* renamed from: d */
    public r0 f66319d;

    /* renamed from: e */
    public y f66320e;

    /* renamed from: f */
    public r f66321f;

    /* renamed from: g */
    public n0 f66322g;

    /* renamed from: h */
    public final e4 f66323h = new e4(j1.e().a(), (d4) new a1(this), false);

    public static r aa() {
        j1.b().c();
        if (fa().f66321f == null) {
            fa().f66321f = new r();
        }
        return fa().f66321f;
    }

    public static y da() {
        j1.b().c();
        if (fa().f66320e == null) {
            fa().f66320e = new y();
        }
        return fa().f66320e;
    }

    public static b1 fa() {
        return (b1) bv4.n0.c(b1.class);
    }

    public static n0 ga() {
        j1.b().c();
        if (fa().f66322g == null) {
            fa().f66322g = new n0(j1.u().f345459f);
        }
        return fa().f66322g;
    }

    public static r0 ma() {
        j1.b().c();
        if (fa().f66319d == null) {
            fa().f66319d = new r0(j1.u().f345459f);
        }
        return fa().f66319d;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        if (j1.b().f345548f.f345561a) {
            j1.u().d().w(90113, Boolean.TRUE);
        }
        this.f66323h.c(10000L, 10000L);
        so4.b.b(new wf1.c(), "//avatar");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        this.f66323h.d();
        if (fa().f66320e != null && y.f66467d == null) {
            y.f66467d = new a(100);
        }
        r rVar = fa().f66321f;
        if (rVar != null) {
            j1.d().s(123, rVar);
        }
        r0 r0Var = fa().f66319d;
        if (r0Var != null) {
            ((on0.f) r0Var.f66430e).clear();
        }
        so4.b.c("//avatar");
    }
}
