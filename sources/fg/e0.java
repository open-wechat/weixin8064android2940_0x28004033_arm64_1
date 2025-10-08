package fg;

import ng.x;

/* loaded from: classes8.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f228797d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(int i16) {
        super(1);
        this.f228797d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x it = (x) obj;
        kotlin.jvm.internal.o.g(it, "it");
        hd.a aVar = ((hd.o) it).f260596a;
        if (((com.tencent.luggage.sdk.jsapi.component.service.x) aVar.F()).a0() || ((com.tencent.luggage.sdk.jsapi.component.service.x) aVar.F()).isRunning()) {
            aVar.I0(this.f228797d);
        }
        return oh5.f0.f319900a;
    }
}
