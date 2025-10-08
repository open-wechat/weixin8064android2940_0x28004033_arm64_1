package f41;

import oh5.f0;

/* loaded from: classes8.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e f225801d;

    /* renamed from: e */
    public final /* synthetic */ int f225802e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f225803f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        super(1);
        this.f225801d = eVar;
        this.f225802e = i16;
        this.f225803f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            m41.a.b(this.f225801d, this.f225802e, this.f225803f, null);
        } else {
            m41.a.a(this.f225801d, this.f225802e, this.f225803f, 10008, "fail:system error, add service fail", null, 16, null);
        }
        return f0.f319900a;
    }
}
