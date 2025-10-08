package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f95125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f95126e;

    public f0(g0 g0Var, String str) {
        this.f95126e = g0Var;
        this.f95125d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String strQ = w6.q(this.f95125d);
        n70.d0 d0Var = (n70.d0) bv4.n0.c(n70.d0.class);
        String str = this.f95126e.f95131b;
        ((m70.g) d0Var).getClass();
        yy0.x0.f440511a.b(strQ, str);
    }
}
