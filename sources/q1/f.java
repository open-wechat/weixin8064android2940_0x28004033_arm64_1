package q1;

import di5.p;
import j1.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class f extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f332140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f332141e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f332142f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f332143g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f332144h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f332145i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f332146m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i16) {
        super(2);
        this.f332140d = hVar;
        this.f332141e = obj;
        this.f332142f = obj2;
        this.f332143g = obj3;
        this.f332144h = obj4;
        this.f332145i = obj5;
        this.f332146m = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o nc6 = (o) obj;
        ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(nc6, "nc");
        this.f332140d.g(this.f332141e, this.f332142f, this.f332143g, this.f332144h, this.f332145i, nc6, this.f332146m | 1);
        return f0.f319900a;
    }
}
