package u51;

import com.tencent.mm.sdk.platformtools.m2;
import ia1.c1;

/* loaded from: classes8.dex */
public final class l implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f370026a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f370027b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f370028c;

    public l(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, m mVar) {
        this.f370026a = lVar;
        this.f370027b = i16;
        this.f370028c = mVar;
    }

    public final void a(boolean z16) {
        m2.j("MicroMsg.JsApiBindSocketToNetwork", "invoke, success: " + z16, null);
        this.f370026a.a(this.f370027b, this.f370028c.q(null, z16 ? f51.f.f225946a : f51.f.f225949d, null));
    }
}
