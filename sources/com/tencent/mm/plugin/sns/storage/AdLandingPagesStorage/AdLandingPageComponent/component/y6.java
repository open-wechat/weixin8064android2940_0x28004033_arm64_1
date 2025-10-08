package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsAdQRBtnDownloadEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.ev;

/* loaded from: classes4.dex */
public class y6 extends z2 {
    public pw3.a0 B;
    public final nx3.f0 C;
    public String D;
    public com.tencent.mm.ui.widget.dialog.r3 E;
    public IListener F;
    public x9 G;
    public final pw3.z H;

    public y6(Context context, nx3.f0 f0Var, ViewGroup viewGroup) {
        super(context, f0Var, viewGroup);
        this.D = "";
        this.E = null;
        this.H = new v6(this);
        this.C = f0Var;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
        super.I();
        SnsMethodCalculate.markStartTimeMs("uninstallDownloadEventListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
        IListener iListener = this.F;
        if (iListener != null) {
            iListener.dead();
            this.F = null;
        }
        SnsMethodCalculate.markEndTimeMs("uninstallDownloadEventListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
        x9 x9Var = this.G;
        if (x9Var != null) {
            x9Var.getClass();
            SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate");
            kotlinx.coroutines.x0 x0Var = x9Var.f156105c;
            if (x0Var != null) {
                kotlinx.coroutines.y0.c(x0Var, null);
            }
            x9Var.f156105c = null;
            SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate");
        }
        try {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.E;
            if (r3Var != null && r3Var.isShowing()) {
                this.E.dismiss();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void W() {
        SnsMethodCalculate.markStartTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
        e0();
        nx3.f0 f0Var = this.C;
        int i16 = f0Var.f315146u1;
        Context context = this.f155306d;
        if (i16 == 1) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingPageQRCodeBtnComp", "qrScanDirectJump=" + f0Var.f315147v1, null);
                this.f155650t.a("qrScanDirectJump", (long) f0Var.f315147v1);
                x9 x9Var = this.G;
                if (x9Var != null) {
                    x9Var.c(context, s(), x(), this.B);
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAd.AdLandingPageQRCodeBtnComp", th6.toString(), null);
            }
        } else {
            if (this.E == null && (context instanceof Activity) && !((Activity) context).isFinishing()) {
                this.E = ps3.a.h(context, R.string.j7v, null);
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.E;
            if (r3Var != null && !r3Var.isShowing()) {
                this.E.show();
            }
            if (!TextUtils.isEmpty(this.D)) {
                try {
                    this.f155650t.b("qrUrl", f0Var.f315144s1);
                    this.f155650t.a("qrScanDirectJump", f0Var.f315147v1);
                    int i17 = f0Var.f315147v1;
                    pw3.z zVar = this.H;
                    if (i17 == 1) {
                        this.B.k(this.D, f0Var.f315144s1, zVar);
                    } else {
                        this.B.l(this.D, f0Var.f315144s1, zVar);
                    }
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.e("SnsAd.AdLandingPageQRCodeBtnComp", "the ad qr helper has something wrong. exception: " + th7, null);
                }
            }
            N();
        }
        SnsMethodCalculate.markEndTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
    }

    public final void e0() {
        SnsMethodCalculate.markStartTimeMs("ensureAdQRHelper", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
        if (this.B == null) {
            Bundle bundle = new Bundle();
            nx3.f0 f0Var = this.C;
            bundle.putString("qrExtInfo", f0Var != null ? f0Var.f315145t1 : "");
            bundle.putInt("qrIsDirectJump", f0Var != null ? f0Var.f315147v1 : 0);
            this.B = new pw3.a0(this.f155306d, s(), 3, bundle);
        }
        SnsMethodCalculate.markEndTimeMs("ensureAdQRHelper", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
    }

    public void f0(SnsAdQRBtnDownloadEvent snsAdQRBtnDownloadEvent) {
        ev evVar;
        nx3.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("onDownloadEventFromOthers", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
        if (snsAdQRBtnDownloadEvent == null || (evVar = snsAdQRBtnDownloadEvent.f52138g) == null || (f0Var = this.C) == null) {
            SnsMethodCalculate.markEndTimeMs("onDownloadEventFromOthers", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
            return;
        }
        String str = evVar.f212748a;
        String str2 = evVar.f212749b;
        int i16 = evVar.f212751d;
        if (!com.tencent.mm.sdk.platformtools.x8.D0(str, x()) && !TextUtils.isEmpty(evVar.f212750c)) {
            String str3 = evVar.f212750c;
            if (i16 == 0 && com.tencent.mm.sdk.platformtools.x8.D0(str2, f0Var.f315144s1) && TextUtils.isEmpty(this.D)) {
                this.D = str3;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDownloadEventFromOthers", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
        super.g();
        e0();
        SnsMethodCalculate.markStartTimeMs("installDownloadEventListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
        if (this.F == null) {
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            IListener<SnsAdQRBtnDownloadEvent> iListener = new IListener<SnsAdQRBtnDownloadEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp$3
                {
                    this.__eventId = 1862118658;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp$3");
                    SnsAdQRBtnDownloadEvent snsAdQRBtnDownloadEvent = (SnsAdQRBtnDownloadEvent) iEvent;
                    SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp$3");
                    try {
                        this.f155303d.f0(snsAdQRBtnDownloadEvent);
                    } catch (Throwable unused) {
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp$3");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp$3");
                    return false;
                }
            };
            this.F = iListener;
            iListener.alive();
        }
        SnsMethodCalculate.markEndTimeMs("installDownloadEventListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
        super.j();
        x9 x9Var = this.G;
        nx3.f0 f0Var = this.C;
        if (x9Var == null) {
            this.G = new x9(this, f0Var);
            SnsMethodCalculate.markStartTimeMs("onFillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate");
            SnsMethodCalculate.markEndTimeMs("onFillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate");
        }
        if (f0Var != null) {
            mx3.t0.c(f0Var.f315144s1, false, V().f315125e, 0, new x6(this, false));
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
    }
}
