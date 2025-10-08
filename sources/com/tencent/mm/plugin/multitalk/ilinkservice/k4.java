package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class k4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f140876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f140877e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f140878f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j4 f140879g;

    public k4(n4 n4Var, m4 m4Var, int i16, int i17, String str, j4 j4Var, boolean z16) {
        this.f140876d = m4Var;
        this.f140877e = i16;
        this.f140878f = i17;
        this.f140879g = j4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        j4 j4Var;
        d1 d1Var = (d1) this.f140876d;
        d1Var.getClass();
        if (this.f140877e == 0 && this.f140878f == 0 && (j4Var = this.f140879g) != null && j4Var.a()) {
            String str = j4Var.f140864a;
            g0.f140784c.UpdateAuthKey(str.getBytes(), str.getBytes().length);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Multitalk.ILinkService", "hy: refresh session key error!", null);
        i4 i4Var = d1Var.f140741a.f140758d.f140775a;
        c4 c4Var = c4.ReasonSessionUpdateFailed;
        i4 i4Var2 = i4.INSTANCE;
        i4Var.w(c4Var);
    }
}
