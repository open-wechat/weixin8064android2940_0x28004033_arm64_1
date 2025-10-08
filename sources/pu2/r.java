package pu2;

import com.tencent.mm.plugin.game.autogen.chatroom.AdminInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f330763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f330764e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f330765f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AdminInfo f330766g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(List list, x xVar, String str, AdminInfo adminInfo, Continuation continuation) {
        super(2, continuation);
        this.f330763d = list;
        this.f330764e = xVar;
        this.f330765f = str;
        this.f330766g = adminInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f330763d, this.f330764e, this.f330765f, this.f330766g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r rVar = (r) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        rVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList<String> linkedList;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        List list = this.f330763d;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String str = this.f330765f;
            if (!zHasNext) {
                ((hu2.h) this.f330764e.f330784h.getValue()).j2(arrayList, str);
                return f0.f319900a;
            }
            ChatroomUserData chatroomUserData = (ChatroomUserData) it.next();
            hu2.g gVar = new hu2.g();
            gVar.field_compositionKey = str + chatroomUserData.username;
            String username = chatroomUserData.username;
            gVar.field_userName = username;
            gVar.field_nickName = chatroomUserData.nickname;
            gVar.field_roomName = str;
            gVar.field_avatarURL = chatroomUserData.avatar;
            kotlin.jvm.internal.o.f(username, "username");
            AdminInfo adminInfo = this.f330766g;
            if (!kotlin.jvm.internal.o.b(adminInfo != null ? adminInfo.owner_username : null, username)) {
                i = ((adminInfo == null || (linkedList = adminInfo.admin_username_list) == null || !linkedList.contains(username)) ? 0 : 1) != 0 ? 2 : 0;
            }
            gVar.field_role = i;
            gVar.field_updateTime = jCurrentTimeMillis;
            arrayList.add(gVar);
        }
    }
}
