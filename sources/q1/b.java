package q1;

import di5.p;
import j1.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class b extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ h f332122d;

    /* renamed from: e */
    public final /* synthetic */ Object f332123e;

    /* renamed from: f */
    public final /* synthetic */ int f332124f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar, Object obj, int i16) {
        super(2);
        this.f332122d = hVar;
        this.f332123e = obj;
        this.f332124f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o nc6 = (o) obj;
        ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(nc6, "nc");
        this.f332122d.a(this.f332123e, nc6, this.f332124f | 1);
        return f0.f319900a;
    }
}
