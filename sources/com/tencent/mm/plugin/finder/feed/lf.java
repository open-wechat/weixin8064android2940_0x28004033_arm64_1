package com.tencent.mm.plugin.finder.feed;

import java.lang.ref.WeakReference;
import wq4.mz3;

/* loaded from: classes3.dex */
public final class lf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f101427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qf f101428e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeakReference f101429f;

    public lf(byte[] bArr, qf qfVar, WeakReference weakReference) {
        this.f101427d = bArr;
        this.f101428e = qfVar;
        this.f101429f = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArr = this.f101427d;
        String str = bArr != null ? new String(bArr, wk5.c.f393260a) : null;
        qf qfVar = this.f101428e;
        qfVar.h();
        boolean z16 = true;
        if (str != null && wk5.n0.y(str, "TencentStreamSEI", false)) {
            return;
        }
        if (!(str == null || str.length() == 0)) {
            try {
                lf0.g gVar = new lf0.g(str);
                int iOptInt = gVar.optInt("wxT");
                if (iOptInt != 0 && !com.tencent.mm.sdk.platformtools.x8.K0(gVar.optString("d"))) {
                    qf.a(qfVar, iOptInt, gVar, this.f101429f);
                }
            } catch (Exception unused) {
                z16 = false;
            }
        }
        if (z16) {
            return;
        }
        try {
            mz3 mz3Var = new mz3();
            if (bArr != null) {
                try {
                    mz3Var.parseFrom(bArr);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j(qfVar.h(), "handleSeiMessage seiData wxt:" + mz3Var.f405273d, null);
            qfVar.f102969j.d(mz3Var);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.s(qfVar.h(), "handleSeiMessage seiData Exception:" + e17.getMessage() + " seiMessage:" + str, null);
        }
    }
}
