package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class d2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f140742d;

    /* renamed from: e */
    public final /* synthetic */ String f140743e;

    /* renamed from: f */
    public final /* synthetic */ i4 f140744f;

    public d2(i4 i4Var, String str, String str2) {
        this.f140744f = i4Var;
        this.f140742d = str;
        this.f140743e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f140744f;
        String str = this.f140742d;
        i4Var.f140836p1 = str;
        String str2 = this.f140743e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "enter joinSync. %s,%s, %d, %b", str2, str, Integer.valueOf(i4Var.f140832n), Boolean.valueOf(i4Var.S));
        synchronized (i4Var.Q1) {
            if (i4Var.f140832n != 1 && !i4Var.S) {
                i4Var.S = true;
                i4Var.f140817c2 = System.currentTimeMillis();
                i4Var.H(new i3(i4Var, str2, str));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "hy: already in room!", null);
            i4Var.V = d4.ILinkErrEnterRepeated;
            i4Var.R();
        }
    }
}
