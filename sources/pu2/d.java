package pu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.game.autogen.chatroom.GetUserAtMemberListRequest;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f330735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f330736e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(n1 n1Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f330735d = n1Var;
        this.f330736e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f330735d, this.f330736e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        HashMap mapC = m.f330752d.c();
        com.tencent.mm.protobuf.f fVar = ((eu2.n) this.f330735d).getCommReqResp().f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.GetUserAtMemberListRequest");
        du2.m mVar = (du2.m) mapC.get(((GetUserAtMemberListRequest) fVar).chatroom_name);
        if (mVar != null) {
            ((u) mVar).a(this.f330736e);
        }
        return f0.f319900a;
    }
}
