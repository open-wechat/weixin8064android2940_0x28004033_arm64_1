package s72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.bs0;

/* loaded from: classes2.dex */
public final class v5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f353424d;

    /* renamed from: e */
    public final /* synthetic */ e6 f353425e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f353426f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(m82.h hVar, Continuation continuation, e6 e6Var, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f353424d = hVar;
        this.f353425e = e6Var;
        this.f353426f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v5(this.f353424d, continuation, this.f353425e, this.f353426f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v5 v5Var = (v5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        bs0 bs0Var = (bs0) ((m82.i) this.f353424d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f353425e.f352912e, "[requestClickFeedBack] success", null);
        this.f353426f.f292782d = bs0Var;
        return oh5.f0.f319900a;
    }
}
