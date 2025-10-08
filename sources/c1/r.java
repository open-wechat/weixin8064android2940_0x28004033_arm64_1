package c1;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y0;
import o2.z;
import oh5.f0;

/* loaded from: classes12.dex */
public final class r extends b implements p2.d, e {

    /* renamed from: g, reason: collision with root package name */
    public m f19014g;

    /* renamed from: h, reason: collision with root package name */
    public oh5.l f19015h;

    /* renamed from: i, reason: collision with root package name */
    public oh5.l f19016i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(e defaultParent) {
        super(defaultParent);
        kotlin.jvm.internal.o.g(defaultParent, "defaultParent");
    }

    public static final Object b(r rVar, oh5.l lVar, z zVar, Continuation continuation) {
        rVar.f19016i = lVar;
        z1.g localRect = (z1.g) lVar.f319907d;
        m mVar = rVar.f19014g;
        if (mVar == null) {
            kotlin.jvm.internal.o.o("responder");
            throw null;
        }
        x0.h hVar = (x0.h) mVar;
        kotlin.jvm.internal.o.g(localRect, "localRect");
        i3.q qVar = hVar.f418744m;
        if (qVar == null) {
            throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.".toString());
        }
        Object objF = y0.f(new q(rVar, hVar.a(localRect, qVar.f266512a), zVar, localRect, null), continuation);
        return objF == uh5.a.f373049d ? objF : f0.f319900a;
    }

    @Override // c1.e
    public Object a(z1.g gVar, z zVar, Continuation continuation) {
        Object objF = y0.f(new o(this, zVar, gVar, null), continuation);
        return objF == uh5.a.f373049d ? objF : f0.f319900a;
    }

    @Override // p2.d
    public p2.f getKey() {
        return d.f18983a;
    }

    @Override // p2.d
    public Object getValue() {
        return this;
    }
}
