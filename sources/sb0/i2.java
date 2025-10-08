package sb0;

import android.content.Context;
import com.tencent.liteapp.storage.WxaLiteAppInfo;

/* loaded from: classes9.dex */
public final class i2 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a */
    public final /* synthetic */ n2 f354322a;

    /* renamed from: b */
    public final /* synthetic */ Context f354323b;

    /* renamed from: c */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354324c;

    /* renamed from: d */
    public final /* synthetic */ mh4.b2 f354325d;

    public i2(n2 n2Var, Context context, kotlin.jvm.internal.h0 h0Var, mh4.b2 b2Var) {
        this.f354322a = n2Var;
        this.f354323b = context;
        this.f354324c = h0Var;
        this.f354325d = b2Var;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchLiteAppJsApiFeatureService", "preloadLiteApp fail: " + appId + ", errCode: " + i16, null);
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchLiteAppJsApiFeatureService", "checkLiteApp success: " + info + ", errCode: " + i16, null);
        this.f354322a.fa(this.f354323b, (String) this.f354324c.f292782d, this.f354325d);
    }
}
