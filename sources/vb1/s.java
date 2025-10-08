package vb1;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.wa;
import h21.n0;

/* loaded from: classes8.dex */
public final class s implements wa {

    /* renamed from: a */
    public final String f380774a;

    /* renamed from: b */
    public final WxaPkgWrappingInfo f380775b;

    /* renamed from: c */
    public final /* synthetic */ t f380776c;

    public s(String str, WxaPkgWrappingInfo wxaPkgWrappingInfo, t tVar) {
        this.f380776c = tVar;
        this.f380774a = str;
        this.f380775b = wxaPkgWrappingInfo;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.wa
    public boolean a() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.wa
    public void b(n0 configFileList) {
        kotlin.jvm.internal.o.g(configFileList, "configFileList");
        this.f380776c.getClass();
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.wa
    public WxaPkgWrappingInfo c() {
        return this.f380775b;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.wa
    public String getAppId() {
        return this.f380774a;
    }
}
