package l23;

import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.udr.api.WxUdrResource;

/* loaded from: classes8.dex */
public final class i implements f {

    /* renamed from: a, reason: collision with root package name */
    public final WxUdrResource f295332a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f295333b;

    public i(o oVar, WxUdrResource udrInfo) {
        kotlin.jvm.internal.o.g(udrInfo, "udrInfo");
        this.f295333b = oVar;
        this.f295332a = udrInfo;
    }

    @Override // l23.f
    public int a() {
        return this.f295332a.version;
    }

    @Override // l23.f
    public t1 b() {
        return o.h(this.f295333b, new m0(this.f295332a.getPath()));
    }

    @Override // l23.f
    public g0 c(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        return new k0(this.f295332a.getPath(), path);
    }

    @Override // l23.f
    public String d() {
        return this.f295332a.getMd5();
    }
}
