package hs0;

import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;
import z0.l0;

/* loaded from: classes6.dex */
public final class n extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ l0 f264684d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f264685e;

    /* renamed from: f */
    public final /* synthetic */ int f264686f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(l0 l0Var, di5.a aVar, int i16) {
        super(2);
        this.f264684d = l0Var;
        this.f264685e = aVar;
        this.f264686f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f264686f | 1;
        o.a(this.f264684d, this.f264685e, (j1.o) obj, i16);
        return f0.f319900a;
    }
}
