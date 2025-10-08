package h1;

import java.util.Map;

/* loaded from: classes12.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f257413d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f257414e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i3.f f257415f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(Map map, di5.p pVar, i3.f fVar) {
        super(2);
        this.f257413d = map;
        this.f257414e = pVar;
        this.f257415f = fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        Float fValueOf = Float.valueOf(fFloatValue);
        Map map = this.f257413d;
        return Float.valueOf(((w4) this.f257414e.invoke(ph5.c1.g(map, fValueOf), ph5.c1.g(map, Float.valueOf(fFloatValue2)))).a(this.f257415f, fFloatValue, fFloatValue2));
    }
}
