package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.vfs.w6;

/* loaded from: classes3.dex */
public class b2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f95102d;

    /* renamed from: e */
    public final /* synthetic */ c2 f95103e;

    public b2(c2 c2Var, String str) {
        this.f95103e = c2Var;
        this.f95102d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String strQ = w6.q(this.f95102d);
        n70.d0 d0Var = (n70.d0) bv4.n0.c(n70.d0.class);
        String str = this.f95103e.f95112c.F;
        ((m70.g) d0Var).getClass();
        yy0.x0.f440511a.b(strQ, str);
    }
}
