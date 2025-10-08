package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IListener;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class d2 extends a2 {
    public nt0.i A;
    public IListener B;
    public int C;
    public int D;
    public int E;
    public int F;
    public final nt0.g G;
    public final String H;

    /* renamed from: s, reason: collision with root package name */
    public final Context f155402s;

    /* renamed from: t, reason: collision with root package name */
    public final js3.a f155403t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f155404u;

    /* renamed from: v, reason: collision with root package name */
    public final ss3.n f155405v;

    /* renamed from: w, reason: collision with root package name */
    public String f155406w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f155407x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f155408y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f155409z;

    public d2(Context context, js3.a aVar, ViewGroup viewGroup, boolean z16) {
        super(context, aVar, viewGroup);
        this.f155402s = context;
        this.f155403t = aVar;
        this.f155404u = z16;
        this.f155405v = new ss3.n();
        this.f155406w = "";
        this.G = new c2();
        this.H = "AdLandingPageBgmVoiceComponent";
    }

    public static final /* synthetic */ nt0.i L(d2 d2Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMAudioHelperTool$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        nt0.i iVar = d2Var.A;
        SnsMethodCalculate.markEndTimeMs("access$getMAudioHelperTool$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        return iVar;
    }

    public static final /* synthetic */ String N(d2 d2Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMBgmVoiceAudioPlayerId$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        String str = d2Var.f155406w;
        SnsMethodCalculate.markEndTimeMs("access$getMBgmVoiceAudioPlayerId$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        return str;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        if (!super.B(jSONObject)) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
            return false;
        }
        String str = this.H;
        if (jSONObject != null) {
            try {
                SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                ss3.n nVar = this.f155405v;
                nVar.getClass();
                SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ad.landingpage.helper.PlayedTimeReporter");
                nVar.a();
                long j16 = nVar.f358793a;
                SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ad.landingpage.helper.PlayedTimeReporter");
                SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                jSONObject.put("playedTime", j16);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e(str, "setComponentKVReportData, exp=" + e16, null);
                SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                return false;
            }
        }
        if (jSONObject != null) {
            jSONObject.put("musicDuration", this.F);
        }
        if (jSONObject != null) {
            jSONObject.put("playCompletedCount", this.D);
        }
        if (jSONObject != null) {
            jSONObject.put("playCount", this.C);
        }
        int i16 = this.E;
        yt0.d dVarD = yt0.c.d(this.f155406w);
        this.E = Math.max(i16, dVarD != null ? dVarD.f439340b : 0);
        if (this.D > 0) {
            this.E = this.F;
        }
        if (jSONObject != null) {
            jSONObject.put("maxPlayTime", this.E);
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "kv13387:" + jSONObject, null);
        SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        super.H();
        com.tencent.mm.sdk.platformtools.m2.j(this.H, "viewWillAppear() called", null);
        if (this.f155407x && !TextUtils.isEmpty(this.f155406w) && this.f155408y) {
            String str = this.f155406w;
            dl.f0 f0Var = new dl.f0();
            dl.d0 d0Var = f0Var.f212764a;
            d0Var.f212527a = 1;
            d0Var.f212528b = str;
            d0Var.f212531e = null;
            v93.c.a(f0Var);
            boolean z16 = f0Var.f212765b.f212667a;
            SnsMethodCalculate.markStartTimeMs("onResumePlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
            this.f155405v.b();
            SnsMethodCalculate.markEndTimeMs("onResumePlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
            this.C++;
            nt0.i iVar = this.A;
            if (iVar != null) {
                iVar.c(this.G);
            }
        }
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        super.I();
        com.tencent.mm.sdk.platformtools.m2.j(this.H, "viewWillDestroy() called", null);
        IListener iListener = this.B;
        if (iListener != null) {
            iListener.dead();
        }
        if (!TextUtils.isEmpty(this.f155406w)) {
            yt0.d dVarD = yt0.c.d(this.f155406w);
            this.E = dVarD != null ? dVarD.f439340b : 0;
            yt0.c.b(this.f155406w);
        }
        nt0.i iVar = this.A;
        if (iVar != null) {
            iVar.a();
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        super.K();
        com.tencent.mm.sdk.platformtools.m2.j(this.H, "viewWillDisappear() called", null);
        if (this.f155407x && !TextUtils.isEmpty(this.f155406w)) {
            yt0.c.e(this.f155406w);
            SnsMethodCalculate.markStartTimeMs("onPausePlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
            this.f155405v.a();
            SnsMethodCalculate.markEndTimeMs("onPausePlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
            nt0.i iVar = this.A;
            if (iVar != null) {
                iVar.a();
            }
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
    }

    public final boolean O() {
        SnsMethodCalculate.markStartTimeMs("getShouldAutoPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        js3.a aVar = this.f155403t;
        Integer numValueOf = aVar != null ? Integer.valueOf(aVar.G) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            SnsMethodCalculate.markEndTimeMs("getShouldAutoPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
            return false;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            SnsMethodCalculate.markEndTimeMs("getShouldAutoPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("getShouldAutoPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        return this.f155404u;
    }

    public final String P() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        return this.H;
    }
}
