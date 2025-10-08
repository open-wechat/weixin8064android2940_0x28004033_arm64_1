package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.AdminInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.BatchGetSimpleChatroomMemberResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserSimpleData;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Result;
import ph5.d0;

/* loaded from: classes9.dex */
public final class l extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f224017d;

    /* renamed from: e, reason: collision with root package name */
    public final String f224018e;

    /* renamed from: f, reason: collision with root package name */
    public final AdminInfo f224019f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f224020g;

    /* renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.q f224021h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f224022i;

    /* renamed from: m, reason: collision with root package name */
    public u0 f224023m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f224024n;

    public /* synthetic */ l(LinkedList linkedList, String str, AdminInfo adminInfo, boolean z16, kotlinx.coroutines.q qVar, int i16, kotlin.jvm.internal.i iVar) {
        this(linkedList, str, adminInfo, (i16 & 8) != 0 ? false : z16, (i16 & 16) != 0 ? null : qVar);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224023m = u0Var;
        Object value = this.f224024n.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return dispatch(sVar, (com.tencent.mm.modelbase.o) value, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4952;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        String str2;
        LinkedList<String> linkedList;
        m2.j("ChatroomMemberPreloadManager.SyncRoomMember", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        if (i17 == 0 && i18 == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object value = this.f224024n.getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) value).f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.BatchGetSimpleChatroomMemberResponse");
            LinkedList<ChatroomUserSimpleData> simple_data_list = ((BatchGetSimpleChatroomMemberResponse) fVar).simple_data_list;
            kotlin.jvm.internal.o.f(simple_data_list, "simple_data_list");
            ArrayList arrayList = new ArrayList(d0.q(simple_data_list, 10));
            Iterator<T> it = simple_data_list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                str2 = this.f224018e;
                if (!zHasNext) {
                    break;
                }
                ChatroomUserSimpleData chatroomUserSimpleData = (ChatroomUserSimpleData) it.next();
                hu2.g gVar = new hu2.g();
                gVar.field_compositionKey = str2 + chatroomUserSimpleData.username;
                String username = chatroomUserSimpleData.username;
                gVar.field_userName = username;
                gVar.field_nickName = chatroomUserSimpleData.nickname;
                gVar.field_roomName = str2;
                gVar.field_avatarURL = chatroomUserSimpleData.avatar;
                kotlin.jvm.internal.o.f(username, "username");
                AdminInfo adminInfo = this.f224019f;
                if (!kotlin.jvm.internal.o.b(adminInfo != null ? adminInfo.owner_username : null, username)) {
                    i = ((adminInfo == null || (linkedList = adminInfo.admin_username_list) == null || !linkedList.contains(username)) ? 0 : 1) != 0 ? 2 : 0;
                }
                gVar.field_role = i;
                gVar.field_updateTime = jCurrentTimeMillis;
                arrayList.add(gVar);
            }
            kotlinx.coroutines.q qVar = this.f224021h;
            if (qVar != null) {
                kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) qVar;
                if (rVar.m()) {
                    rVar.resumeWith(Result.m311constructorimpl(arrayList));
                }
            }
            ((hu2.h) this.f224022i.getValue()).j2(arrayList, str2);
        }
        u0 u0Var = this.f224023m;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    public l(LinkedList userNameList, String chatroomName, AdminInfo adminInfo, boolean z16, kotlinx.coroutines.q qVar) {
        kotlin.jvm.internal.o.g(userNameList, "userNameList");
        kotlin.jvm.internal.o.g(chatroomName, "chatroomName");
        this.f224017d = userNameList;
        this.f224018e = chatroomName;
        this.f224019f = adminInfo;
        this.f224020g = z16;
        this.f224021h = qVar;
        oh5.i iVar = oh5.i.f319905f;
        this.f224022i = oh5.h.b(iVar, k.f224016d);
        this.f224024n = oh5.h.b(iVar, new j(this));
    }
}
