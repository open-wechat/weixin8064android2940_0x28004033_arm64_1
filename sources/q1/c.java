package q1;

import di5.p;
import j1.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class c extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f332125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f332126e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f332127f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f332128g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, Object obj, Object obj2, int i16) {
        super(2);
        this.f332125d = hVar;
        this.f332126e = obj;
        this.f332127f = obj2;
        this.f332128g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o nc6 = (o) obj;
        ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(nc6, "nc");
        int i16 = this.f332128g | 1;
        this.f332125d.d(this.f332126e, this.f332127f, nc6, i16);
        return f0.f319900a;
    }
}
