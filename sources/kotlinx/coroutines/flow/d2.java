package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class d2 implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j[] f292880d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.t f292881e;

    public d2(j[] jVarArr, di5.t tVar) {
        this.f292880d = jVarArr;
        this.f292881e = tVar;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(k kVar, Continuation continuation) {
        Object objA = al5.b0.a(kVar, this.f292880d, g2.f292921d, new c2(null, this.f292881e), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
