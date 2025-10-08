package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ko1;
import wq4.yl1;

/* loaded from: classes.dex */
public final class fo extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f430656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ to f430657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430658f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo(m82.h hVar, Continuation continuation, to toVar, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f430656d = hVar;
        this.f430657e = toVar;
        this.f430658f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fo(this.f430656d, continuation, this.f430657e, this.f430658f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        fo foVar = (fo) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        foVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        yl1 yl1Var = (yl1) ((m82.i) this.f430656d).f303345b;
        String str = this.f430657e.f431830m;
        StringBuilder sb6 = new StringBuilder("getGiftInfo succ, ");
        ko1 ko1Var = (ko1) yl1Var.getCustom(2);
        sb6.append(ko1Var != null ? ko1Var.toJSON() : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        this.f430658f.f292782d = (ko1) yl1Var.getCustom(2);
        return oh5.f0.f319900a;
    }
}
