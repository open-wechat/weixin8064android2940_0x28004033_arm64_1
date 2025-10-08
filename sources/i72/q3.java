package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267910d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(m82.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f267910d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q3(this.f267910d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q3 q3Var = (q3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String message;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f267910d).f303333b;
        ch0.j jVar = aVar2.f303331a;
        int i16 = jVar != null ? jVar.f23798f : -1;
        if (jVar == null || (message = jVar.getMessage()) == null) {
            message = "";
        }
        ch0.j jVar2 = aVar2.f303331a;
        com.tencent.mm.sdk.platformtools.m2.j("VoiceRoomController", "modifyCityShow fail, errCode: " + i16 + " errType: " + (jVar2 != null ? jVar2.f23797e : -1) + " errMsg: " + message, null);
        return oh5.f0.f319900a;
    }
}
