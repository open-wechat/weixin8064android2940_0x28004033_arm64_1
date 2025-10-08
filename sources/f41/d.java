package f41;

import oh5.f0;

/* loaded from: classes8.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f225805d;

    /* renamed from: e */
    public final /* synthetic */ int f225806e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f225807f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        super(0);
        this.f225805d = eVar;
        this.f225806e = i16;
        this.f225807f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        m41.a.a(this.f225805d, this.f225806e, this.f225807f, 3, "fail:system permission denied", null, 16, null);
        return f0.f319900a;
    }
}
