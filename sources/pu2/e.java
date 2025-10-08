package pu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.game.autogen.chatroom.GetUserAtMemberListRequest;
import com.tencent.stubs.logger.Log;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f330739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f330740e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n1 f330741f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(LinkedList linkedList, n1 n1Var, Continuation continuation) {
        super(2, continuation);
        this.f330740e = linkedList;
        this.f330741f = n1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f330740e, this.f330741f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f330739d;
        n1 n1Var = this.f330741f;
        LinkedList userNames = this.f330740e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m mVar = m.f330752d;
            kotlin.jvm.internal.o.f(userNames, "$userNames");
            com.tencent.mm.protobuf.f fVar = ((eu2.n) n1Var).getCommReqResp().f66620a.f66594a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.GetUserAtMemberListRequest");
            String chatroom_name = ((GetUserAtMemberListRequest) fVar).chatroom_name;
            kotlin.jvm.internal.o.f(chatroom_name, "chatroom_name");
            this.f330739d = 1;
            obj = m.a(mVar, userNames, chatroom_name, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        List list = (List) obj;
        Log.i("GameChatRoom.ChatroomMemberPreloadManager", "getSimpleUsersFromDbOrNet  rawUserSize = " + userNames.size() + " resultSimpleUsers = " + list.size() + "  threadId = " + Thread.currentThread().getId() + "   threadName =  " + Thread.currentThread().getName());
        o0 o0Var = p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        d dVar = new d(n1Var, list, null);
        this.f330739d = 2;
        if (kotlinx.coroutines.l.g(f3Var, dVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
