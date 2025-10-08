package wj5;

/* loaded from: classes14.dex */
public final class u implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f392532d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ti5.d f392533e;

    public u(p pVar, ti5.d dVar) {
        this.f392532d = pVar;
        this.f392533e = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ti5.d second = (ti5.d) obj;
        o oVar = (o) this.f392532d;
        oVar.getClass();
        ti5.d first = this.f392533e;
        kotlin.jvm.internal.o.g(first, "first");
        kotlin.jvm.internal.o.g(second, "second");
        oVar.c(first, second);
        return oh5.f0.f319900a;
    }
}
