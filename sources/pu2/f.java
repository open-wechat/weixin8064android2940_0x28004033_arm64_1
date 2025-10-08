package pu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.plugin.game.autogen.chatroom.AdminInfo;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import rg0.j1;

/* loaded from: classes9.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f330742d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n1 n1Var, Continuation continuation) {
        super(2, continuation);
        this.f330742d = n1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f330742d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m mVar = m.f330752d;
        n1 n1Var = this.f330742d;
        LinkedList<String> member_username_list = ((eu2.w) n1Var).L().member_username_list;
        kotlin.jvm.internal.o.f(member_username_list, "member_username_list");
        String chatroom_name = ((eu2.w) n1Var).K().chatroom_name;
        kotlin.jvm.internal.o.f(chatroom_name, "chatroom_name");
        LinkedList linkedListD = mVar.d(member_username_list, chatroom_name);
        s1 s1VarD = j1.d();
        String chatroom_name2 = ((eu2.w) n1Var).K().chatroom_name;
        kotlin.jvm.internal.o.f(chatroom_name2, "chatroom_name");
        s1VarD.g(new eu2.l(linkedListD, chatroom_name2, (AdminInfo) mVar.b().get(((eu2.w) n1Var).K().chatroom_name), true, null, 16, null));
        return f0.f319900a;
    }
}
