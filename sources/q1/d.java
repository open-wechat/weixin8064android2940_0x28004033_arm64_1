package q1;

import di5.p;
import j1.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class d extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f332129d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f332130e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f332131f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f332132g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f332133h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, Object obj, Object obj2, Object obj3, int i16) {
        super(2);
        this.f332129d = hVar;
        this.f332130e = obj;
        this.f332131f = obj2;
        this.f332132g = obj3;
        this.f332133h = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o nc6 = (o) obj;
        ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(nc6, "nc");
        this.f332129d.e(this.f332130e, this.f332131f, this.f332132g, nc6, this.f332133h | 1);
        return f0.f319900a;
    }
}
