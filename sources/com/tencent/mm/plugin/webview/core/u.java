package com.tencent.mm.plugin.webview.core;

/* loaded from: classes6.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f171958d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f171959e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f171960f;

    public u(int i16, q0 q0Var, String str) {
        this.f171958d = i16;
        this.f171959e = q0Var;
        this.f171960f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        q0 q0Var = this.f171959e;
        int i16 = this.f171958d;
        String str2 = this.f171960f;
        if (q0Var.G(i16, str2)) {
            com.tencent.mm.sdk.platformtools.m2.j(q0Var.U(), "checkStatus:" + i16 + ' ' + str2 + " to [" + ph5.n0.e0(q0Var.A0, ",", null, null, 0, null, null, 62, null) + "] [" + ph5.n0.e0(q0Var.f171931z0, ",", null, null, 0, null, null, 62, null) + "] [" + ph5.n0.e0(q0Var.B0, ",", null, null, 0, null, null, 62, null) + ']', null);
            q0Var.f171931z0.add(Integer.valueOf(i16));
            q0Var.a1(q0Var.f171929y0, q0Var.B0, q0Var.D);
            return;
        }
        String strU = q0Var.U();
        StringBuilder sb6 = new StringBuilder("checkStatus skip: ");
        sb6.append(i16);
        sb6.append(", url=");
        sb6.append(str2);
        sb6.append(", startUrl=");
        sb6.append(q0Var.D);
        sb6.append(' ');
        if (q0Var.f171919t0.contains(Integer.valueOf(i16))) {
            str = ", spaUrl=" + q0Var.F;
        } else {
            str = "";
        }
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.s(strU, sb6.toString(), null);
    }
}
