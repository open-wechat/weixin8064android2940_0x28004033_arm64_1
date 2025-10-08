package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import wq4.nf5;

/* loaded from: classes12.dex */
public class c1 implements l40.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f135292a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppInfo f135293b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LiteAppReporter f135294c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f135295d;

    public c1(z0 z0Var, String str, WxaLiteAppInfo wxaLiteAppInfo, LiteAppReporter liteAppReporter) {
        this.f135295d = z0Var;
        this.f135292a = str;
        this.f135293b = wxaLiteAppInfo;
        this.f135294c = liteAppReporter;
    }

    @Override // l40.f
    public void a(int i16, int i17, String str) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "pay liteapp checkUpdate fail, appId: %s, errorType: %d, errorCode: %d, errorMsg: %s", this.f135292a, Integer.valueOf(i16), Integer.valueOf(i17), str);
        z0.d(this.f135295d, this.f135292a, i16, i17, str, this.f135294c);
    }

    @Override // l40.f
    public void b(nf5 nf5Var) {
        z0.c(this.f135295d, this.f135292a, this.f135293b, nf5Var, this.f135294c);
    }
}
