package com.tencent.mm.plugin.account.ui;

import android.graphics.Bitmap;
import java.io.IOException;
import java.util.TimeZone;
import wq4.hs6;
import wq4.ib5;
import wq4.nh5;

/* loaded from: classes11.dex */
public class fe implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qu0.g f69534d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f69535e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f69536f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f69537g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69538h;

    public fe(RegByMobileRegAIOUI regByMobileRegAIOUI, qu0.g gVar, String str, String str2, String str3) {
        this.f69538h = regByMobileRegAIOUI;
        this.f69534d = gVar;
        this.f69535e = str;
        this.f69536f = str2;
        this.f69537g = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap;
        synchronized (this.f69534d) {
            if (this.f69534d.isCanceled()) {
                return;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f69538h.f69256J)) {
                ((tq4.tg) this.f69534d.f340166d.getReqObj()).f366669a.f412493z = this.f69538h.f69256J;
            }
            xc3.r rVar = xc3.r.INSTANCE;
            if (rVar.Sd("ie_reg")) {
                rVar.W6("ie_reg");
            }
            ib5 ib5Var = new ib5();
            ib5Var.f401449d = this.f69535e;
            RegByMobileRegAIOUI regByMobileRegAIOUI = this.f69538h;
            if (regByMobileRegAIOUI.A && (bitmap = regByMobileRegAIOUI.F) != null && !bitmap.isRecycled()) {
                ib5Var.f401451f = com.tencent.mm.sdk.platformtools.z2.b(com.tencent.mm.sdk.platformtools.x.a(this.f69538h.F));
            }
            ib5Var.f401452g = this.f69536f;
            ib5Var.f401450e = this.f69537g;
            ib5Var.f401453h = com.tencent.mm.sdk.platformtools.x8.j0();
            ib5Var.f401454i = TimeZone.getDefault().getID();
            synchronized (this.f69534d) {
                if (this.f69534d.isCanceled()) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RegByMobileRegAIOUI", "%s,%s", ib5Var.f401453h, ib5Var.f401454i);
                hs6 hs6Var = new hs6();
                nh5 nh5Var = new nh5();
                nh5Var.d(rVar.mg("ie_reg"));
                hs6Var.f401005d = nh5Var;
                nh5 nh5Var2 = new nh5();
                nh5Var2.d(rVar.Ug("ce_reg"));
                hs6Var.f401006e = nh5Var2;
                nh5 nh5Var3 = new nh5();
                nh5Var3.d(rVar.a5(1));
                hs6Var.f401007f = nh5Var3;
                nh5 nh5Var4 = new nh5();
                nh5Var4.d(rVar.J8());
                hs6Var.f401011m = nh5Var4;
                String strUe = rVar.ue("ce_reg");
                if (strUe != null) {
                    nh5 nh5Var5 = new nh5();
                    nh5Var5.d(strUe.getBytes());
                    hs6Var.f401012n = nh5Var5;
                }
                try {
                    nh5 nh5Var6 = new nh5();
                    nh5Var6.d(ib5Var.toByteArray());
                    hs6Var.f401008g = nh5Var6;
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RegByMobileRegAIOUI", e16, "convert to byte error ! %s", e16.getMessage());
                }
                this.f69534d.U(hs6Var);
                synchronized (this.f69534d) {
                    if (this.f69534d.isCanceled()) {
                        return;
                    }
                    rg0.j1.d().g(this.f69534d);
                }
            }
        }
    }
}
