package i91;

import com.tencent.mm.modelbase.l;
import kotlin.jvm.internal.o;
import wq4.fz4;
import wq4.gz4;

/* loaded from: classes8.dex */
public final class f extends com.tencent.mm.plugin.appbrand.networking.d {

    /* renamed from: o, reason: collision with root package name */
    public final fz4 f268555o;

    /* renamed from: p, reason: collision with root package name */
    public final String f268556p;

    public f(fz4 req, String str) {
        o.g(req, "req");
        this.f268555o = req;
        this.f268556p = str;
        l lVar = new l();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/pregetwxadownloadurl";
        lVar.f66577d = 1189;
        lVar.f66574a = req;
        lVar.f66575b = new gz4();
        k(lVar.a());
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String A() {
        String str = this.f268556p;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String B() {
        String str = this.f268555o.f399524d;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String w() {
        String str = this.f268555o.f399525e;
        return str == null ? "" : str;
    }
}
