package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class x4 {

    /* renamed from: a */
    public final String f80487a;

    /* renamed from: b */
    public final String f80488b;

    /* renamed from: c */
    public final int f80489c;

    /* renamed from: d */
    public final int f80490d;

    /* renamed from: e */
    public final String f80491e;

    /* renamed from: f */
    public final String f80492f;

    /* renamed from: g */
    public final WxaAttributes$WxaVersionInfo f80493g;

    /* renamed from: h */
    public final w4 f80494h;

    /* renamed from: i */
    public final QualitySession f80495i;

    /* renamed from: j */
    public final com.tencent.luggage.sdk.launching.p f80496j;

    /* renamed from: k */
    public final ICommLibReader f80497k;

    /* renamed from: l */
    public final boolean f80498l;

    /* renamed from: m */
    public final boolean f80499m;

    public x4(AppBrandPrepareTask$PrepareParams appBrandPrepareTask$PrepareParams, w4 w4Var) {
        AppBrandInitConfigWC appBrandInitConfigWC = appBrandPrepareTask$PrepareParams.f79509f;
        this.f80487a = appBrandInitConfigWC.f28810x;
        this.f80488b = appBrandInitConfigWC.f72848d;
        this.f80489c = appBrandInitConfigWC.f28816z;
        this.f80490d = appBrandPrepareTask$PrepareParams.f79510g.f82713f;
        this.f80491e = appBrandInitConfigWC.f72853i;
        this.f80492f = appBrandInitConfigWC.f28813y;
        this.f80493g = appBrandInitConfigWC.N;
        this.f80494h = w4Var;
        this.f80495i = appBrandInitConfigWC.f72862a2;
        AppBrandInitConfigWC appBrandInitConfigWC2 = appBrandPrepareTask$PrepareParams.f79509f;
        this.f80496j = appBrandInitConfigWC2.M1;
        this.f80497k = appBrandPrepareTask$PrepareParams.f79511h;
        this.f80498l = appBrandInitConfigWC2.f28802s1;
        this.f80499m = false;
    }

    public void a() {
        if (this.f80493g == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.Launching.ContactSilentSyncProcess", "start with NULL WxaVersionInfo, notify NO_UPDATE with username(%s) appId(%s)", this.f80487a, this.f80488b);
            this.f80494h.a(b71.j.NO_UPDATE, 0, null, null, null);
        } else {
            String str = String.format(Locale.ENGLISH, "ContactSilentSyncProcess|%s|%s", this.f80487a, this.f80488b);
            ((rd5.t0) rd5.t0.f344539d).h(new s4(this, str), str);
        }
    }

    public x4(AppBrandInitConfigWC appBrandInitConfigWC, int i16, ICommLibReader iCommLibReader, w4 w4Var) {
        this.f80487a = appBrandInitConfigWC.f28810x;
        this.f80488b = appBrandInitConfigWC.f72848d;
        this.f80489c = appBrandInitConfigWC.f28816z;
        this.f80490d = i16;
        this.f80491e = appBrandInitConfigWC.f72853i;
        this.f80492f = appBrandInitConfigWC.f28813y;
        this.f80493g = appBrandInitConfigWC.N;
        this.f80494h = w4Var;
        this.f80495i = appBrandInitConfigWC.f72862a2;
        this.f80496j = appBrandInitConfigWC.M1;
        this.f80497k = iCommLibReader;
        this.f80498l = appBrandInitConfigWC.f28802s1;
        this.f80499m = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_skip_event_on_warm_attrsync_freq_limit, 0) > 0;
    }
}
