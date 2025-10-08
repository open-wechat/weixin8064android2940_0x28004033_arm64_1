package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.kr2;

/* loaded from: classes9.dex */
public final class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f100016d;

    /* renamed from: e */
    public final /* synthetic */ String f100017e;

    /* renamed from: f */
    public final /* synthetic */ String f100018f;

    public r(s sVar, String str, String str2) {
        this.f100016d = sVar;
        this.f100017e = str;
        this.f100018f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        dz0.w6 w6Var = (dz0.w6) bv4.n0.c(dz0.w6.class);
        synchronized (w6Var.f217468i) {
            z16 = w6Var.f217468i[0] != null;
        }
        if (!z16 || !rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f100016d.f100100b, "checkPathAndNotify not ready!", null);
            return;
        }
        try {
            ra raVarR = pp2.c9.r(this.f100016d.f100099a, this.f100017e, this.f100018f, false, false, 12, null);
            boolean zS = this.f100016d.f100099a.s(this.f100017e, raVarR);
            if (raVarR != null) {
                kr2 kr2VarP0 = raVarR.P0(this.f100017e);
                if (kr2VarP0 != null) {
                    k9.b(k9.f99846a, "checkPathAndNotify", true, this.f100017e, kr2VarP0, raVarR, null, zS, 32, null);
                } else {
                    k9.f99846a.a("checkPathAndNotify_showInfoNull", false, this.f100017e, null, raVarR, this.f100018f, zS);
                }
            } else {
                k9.f99846a.a("checkPathAndNotify_null", false, this.f100017e, null, null, this.f100018f, zS);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(this.f100016d.f100100b, e16, "checkPathAndNotify exception!", new Object[0]);
        }
    }
}
