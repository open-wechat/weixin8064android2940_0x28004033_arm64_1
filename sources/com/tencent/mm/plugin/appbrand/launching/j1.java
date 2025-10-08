package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public class j1 implements i3 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f79813d;

    /* renamed from: e */
    public final /* synthetic */ String f79814e;

    /* renamed from: f */
    public final /* synthetic */ AppBrandPrepareTask$PrepareParams f79815f;

    /* renamed from: g */
    public final /* synthetic */ int f79816g;

    /* renamed from: h */
    public final /* synthetic */ String f79817h;

    /* renamed from: i */
    public final /* synthetic */ m1 f79818i;

    public j1(m1 m1Var, com.tencent.mm.ipcinvoker.r rVar, String str, AppBrandPrepareTask$PrepareParams appBrandPrepareTask$PrepareParams, int i16, String str2) {
        this.f79818i = m1Var;
        this.f79813d = rVar;
        this.f79814e = str;
        this.f79815f = appBrandPrepareTask$PrepareParams;
        this.f79816g = i16;
        this.f79817h = str2;
    }

    public void a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "notifyStartOtherAppOnMigrateRequested, username[%s] appId[%s] targetAppId[%s]", this.f79817h, this.f79814e, str);
        AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult = new AppBrandPrepareTask$PrepareResult();
        appBrandPrepareTask$PrepareResult.f79512d = o1.EVENT_NOTIFY_START_MIGRATE_TARGET_APP;
        appBrandPrepareTask$PrepareResult.f79519n = str;
        this.f79813d.a(appBrandPrepareTask$PrepareResult);
    }

    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "onFallbackBackupWxaAttrsRequested, username[%s] appId[%s]", this.f79817h, this.f79814e);
        AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult = new AppBrandPrepareTask$PrepareResult();
        appBrandPrepareTask$PrepareResult.f79512d = o1.EVENT_ON_LAUNCH_TIMEOUT_FALLBACK_BACKUP_WXAATTRS_RELOAD_REQUESTED;
        this.f79813d.a(appBrandPrepareTask$PrepareResult);
    }

    public void q() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "notifyAppRestartOnLaunchRequestedLatestVersion, username[%s] appId[%s]", this.f79817h, this.f79814e);
        o1 o1Var = o1.EVENT_NOTIFY_APP_RESTART_ON_LAUNCH_REQUESTED;
        this.f79818i.getClass();
        AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult = new AppBrandPrepareTask$PrepareResult();
        appBrandPrepareTask$PrepareResult.f79512d = o1Var;
        this.f79813d.a(appBrandPrepareTask$PrepareResult);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.y4
    public void r(int i16) {
        AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult = new AppBrandPrepareTask$PrepareResult();
        appBrandPrepareTask$PrepareResult.f79512d = o1.EVENT_DATA_TRANSFER_STATS;
        appBrandPrepareTask$PrepareResult.f79518m = i16;
        this.f79813d.a(appBrandPrepareTask$PrepareResult);
    }
}
