package q1;

import di5.p;
import j1.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class e extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f332134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f332135e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f332136f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f332137g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f332138h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f332139i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, Object obj, Object obj2, Object obj3, Object obj4, int i16) {
        super(2);
        this.f332134d = hVar;
        this.f332135e = obj;
        this.f332136f = obj2;
        this.f332137g = obj3;
        this.f332138h = obj4;
        this.f332139i = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o nc6 = (o) obj;
        ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(nc6, "nc");
        this.f332134d.f(this.f332135e, this.f332136f, this.f332137g, this.f332138h, nc6, this.f332139i | 1);
        return f0.f319900a;
    }
}
