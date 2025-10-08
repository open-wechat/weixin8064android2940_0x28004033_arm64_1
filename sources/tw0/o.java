package tw0;

import oh5.f0;

/* loaded from: classes13.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f367441d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar) {
        super(0);
        this.f367441d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        p pVar = this.f367441d;
        sw0.a aVar = pVar.f367442e;
        if (aVar != null) {
            ((sw0.h) aVar).f(pVar.f367406a, pVar.f367443f, pVar.f367444g, pVar.f367445h, pVar.f367446i);
        }
        sw0.o.f359407a.a(pVar);
        return f0.f319900a;
    }
}
