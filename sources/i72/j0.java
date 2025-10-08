package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267786d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(m82.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f267786d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f267786d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j0 j0Var = (j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f267786d).f303333b).f303331a;
        if (jVar == null || (str = jVar.f23799g) == null) {
            str = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "getNewAnchorPkInfoData fail, errCode: " + (jVar != null ? jVar.f23798f : 0) + " errMsg: " + str + " errType: " + (jVar != null ? jVar.f23797e : 0), null);
        return oh5.f0.f319900a;
    }
}
