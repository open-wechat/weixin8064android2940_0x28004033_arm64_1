package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e2 implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f292890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f292891e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.q f292892f;

    public e2(j jVar, j jVar2, di5.q qVar) {
        this.f292890d = jVar;
        this.f292891e = jVar2;
        this.f292892f = qVar;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(k kVar, Continuation continuation) {
        Object objA = al5.b0.a(kVar, new j[]{this.f292890d, this.f292891e}, g2.f292921d, new f2(this.f292892f, null), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
