package kd2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import wq4.cv0;

/* loaded from: classes.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f288491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f288492e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f288493f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(m82.h hVar, Continuation continuation, g0 g0Var, h0 h0Var) {
        super(2, continuation);
        this.f288491d = hVar;
        this.f288492e = g0Var;
        this.f288493f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f288491d, continuation, this.f288492e, this.f288493f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v vVar = (v) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        vVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f288491d).f303333b;
        m2.j(this.f288492e.f288471d, "result error: " + aVar2, null);
        ch0.j jVar = aVar2.f303331a;
        int i16 = jVar != null ? jVar.f23798f : -1;
        if (jVar == null || (str = jVar.f23799g) == null) {
            str = "";
        }
        Object obj2 = jVar != null ? jVar.f23800h : null;
        this.f288493f.f292782d = new h(i16, str, obj2 instanceof cv0 ? (cv0) obj2 : null);
        return oh5.f0.f319900a;
    }
}
