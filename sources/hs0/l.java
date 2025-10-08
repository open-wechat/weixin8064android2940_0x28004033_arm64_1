package hs0;

import di5.p;
import gt0.d0;
import kotlin.jvm.internal.q;
import oh5.f0;
import v1.t;

/* loaded from: classes12.dex */
public final class l extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ d0 f264680d;

    /* renamed from: e */
    public final /* synthetic */ t f264681e;

    /* renamed from: f */
    public final /* synthetic */ int f264682f;

    /* renamed from: g */
    public final /* synthetic */ int f264683g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(d0 d0Var, t tVar, int i16, int i17) {
        super(2);
        this.f264680d = d0Var;
        this.f264681e = tVar;
        this.f264682f = i16;
        this.f264683g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f264682f | 1;
        m.b(this.f264680d, this.f264681e, (j1.o) obj, i16, this.f264683g);
        return f0.f319900a;
    }
}
