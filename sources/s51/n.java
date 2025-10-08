package s51;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class n implements da1.b {

    /* renamed from: a */
    public final /* synthetic */ String f351930a;

    /* renamed from: b */
    public final /* synthetic */ c0 f351931b;

    /* renamed from: c */
    public final /* synthetic */ String f351932c;

    public n(q qVar, String str, c0 c0Var, String str2) {
        this.f351930a = str;
        this.f351931b = c0Var;
        this.f351932c = str2;
    }

    @Override // da1.b
    public void a(WxaPkgLoadProgress wxaPkgLoadProgress) {
        m2.j("MicroMsg.JsApiCreateLoadSubPackageTask", "hy: module name: %s progress: %s", this.f351930a, wxaPkgLoadProgress.toString());
        p.y(this.f351931b, this.f351932c, "progressUpdate", this.f351930a, wxaPkgLoadProgress.f71033d, wxaPkgLoadProgress.f71034e, wxaPkgLoadProgress.f71035f);
    }
}
