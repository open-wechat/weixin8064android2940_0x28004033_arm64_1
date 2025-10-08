package q1;

import di5.p;
import j1.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class g extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f332147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f332148e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f332149f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f332150g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f332151h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f332152i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f332153m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f332154n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f332155o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f332156p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, int i16) {
        super(2);
        this.f332147d = hVar;
        this.f332148e = obj;
        this.f332149f = obj2;
        this.f332150g = obj3;
        this.f332151h = obj4;
        this.f332152i = obj5;
        this.f332153m = obj6;
        this.f332154n = obj7;
        this.f332155o = obj8;
        this.f332156p = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o nc6 = (o) obj;
        ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(nc6, "nc");
        this.f332147d.h(this.f332148e, this.f332149f, this.f332150g, this.f332151h, this.f332152i, this.f332153m, this.f332154n, this.f332155o, nc6, this.f332156p | 1);
        return f0.f319900a;
    }
}
