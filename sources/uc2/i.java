package uc2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.gh1;

/* loaded from: classes.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f372091d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f372092e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m82.h hVar, Continuation continuation, a aVar) {
        super(2, continuation);
        this.f372091d = hVar;
        this.f372092e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f372091d, continuation, this.f372092e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        gh1 gh1Var = (gh1) ((m82.i) this.f372091d).f303345b;
        StringBuilder sb6 = new StringBuilder("handleFaceResult verify success is_passed: ");
        sb6.append(gh1Var.getBoolean(1));
        sb6.append(" verifyData: ");
        a aVar2 = this.f372092e;
        sb6.append(aVar2);
        m2.j("FinderLiveRestrictConsumePlugin", sb6.toString(), null);
        aVar2.f372065d.invoke(Boolean.valueOf(gh1Var.getBoolean(1)));
        return f0.f319900a;
    }
}
