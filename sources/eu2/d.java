package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomMemberInfoRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomMemberInfoResponse;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class d extends com.tencent.mm.modelbase.i {
    public d(LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66575b = new GetChatroomMemberInfoResponse();
        GetChatroomMemberInfoRequest getChatroomMemberInfoRequest = new GetChatroomMemberInfoRequest();
        getChatroomMemberInfoRequest.username_list = linkedList;
        lVar.f66574a = getChatroomMemberInfoRequest;
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/getchatroommemberinfo";
        lVar.f66577d = 4982;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public /* bridge */ /* synthetic */ void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
    }
}
