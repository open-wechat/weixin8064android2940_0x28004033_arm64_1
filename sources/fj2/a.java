package fj2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f229699d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f229700e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f229701f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f fVar, int i16, int i17) {
        super(0);
        this.f229699d = fVar;
        this.f229700e = i16;
        this.f229701f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        f fVar = this.f229699d;
        wi2.m mVar = fVar.f229719i;
        if (mVar != null && (i16 = fVar.f229717g) == mVar.a()) {
            m2.j("FMTPScheduler", "onPreloadComplete " + i16, null);
            for (dj2.h hVar : mVar.b(mVar.a())) {
                dj2.g gVar = hVar.f211922d;
                if (gVar != null) {
                    ((f) gVar).x0("FMTPScheduler.onPreloadComplete." + mVar.a());
                }
                dj2.g gVar2 = hVar.f211922d;
                if (gVar2 != null) {
                    ((f) gVar2).y0("FMTPScheduler.onPreloadComplete." + mVar.a());
                }
            }
        }
        di5.p pVar = fVar.f229730w;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(this.f229700e), Integer.valueOf(this.f229701f));
        }
        return oh5.f0.f319900a;
    }
}
