package vd4;

/* loaded from: classes13.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f380977d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar) {
        super(1);
        this.f380977d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        lm0.c cVar = (lm0.c) obj;
        if (cVar != null) {
            h hVar = this.f380977d;
            r1 r1Var = hVar.f381071l;
            if (r1Var != null) {
                r1Var.F(!cVar.f298747f);
            }
            hVar.d(new m(hVar, cVar));
            hVar.i(cVar);
        }
        return oh5.f0.f319900a;
    }
}
