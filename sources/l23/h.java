package l23;

import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;

/* loaded from: classes8.dex */
public final class h implements f {

    /* renamed from: a, reason: collision with root package name */
    public final WxaMagicPkgInfo f295330a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f295331b;

    public h(o oVar, WxaMagicPkgInfo bootsPkgInfo) {
        kotlin.jvm.internal.o.g(bootsPkgInfo, "bootsPkgInfo");
        this.f295331b = oVar;
        this.f295330a = bootsPkgInfo;
    }

    @Override // l23.f
    public int a() {
        String version = this.f295330a.f139153o;
        kotlin.jvm.internal.o.f(version, "version");
        return Integer.parseInt(version);
    }

    @Override // l23.f
    public t1 b() {
        String wxapath = this.f295330a.f139154p;
        kotlin.jvm.internal.o.f(wxapath, "wxapath");
        return o.h(this.f295331b, new m0(wxapath));
    }

    @Override // l23.f
    public g0 c(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        String wxapath = this.f295330a.f139154p;
        kotlin.jvm.internal.o.f(wxapath, "wxapath");
        return new k0(wxapath, path);
    }

    @Override // l23.f
    public String d() {
        return this.f295330a.f139147f;
    }
}
