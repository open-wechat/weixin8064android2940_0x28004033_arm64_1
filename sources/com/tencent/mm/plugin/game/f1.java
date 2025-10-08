package com.tencent.mm.plugin.game;

import com.tencent.mm.opensdk.utils.Log;

/* loaded from: classes6.dex */
public final class f1 implements cm4.j {

    /* renamed from: a */
    public final /* synthetic */ String f131037a;

    /* renamed from: b */
    public final /* synthetic */ String f131038b;

    public f1(String str, String str2) {
        this.f131037a = str;
        this.f131038b = str2;
    }

    @Override // cm4.j
    public void a(String errorMsg) {
        kotlin.jvm.internal.o.g(errorMsg, "errorMsg");
        Log.e("MicroMsg.GameLiteAppStoreService", "fetchLastLitePkg failed. errorMsg:" + errorMsg + " LiteApp pkgid:" + this.f131037a + ", AppId:" + this.f131038b);
    }

    @Override // cm4.j
    public void onSuccess(String str) {
        Log.e("MicroMsg.GameLiteAppStoreService", "fetchLastLitePkg success. LiteAppAppId:" + str);
        aw2.f.H(this.f131037a, this.f131038b, null);
    }
}
