package eu2;

import com.tencent.mm.plugin.game.autogen.chatroom.SyncChatroomMemberRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.SyncChatroomMemberResponse;

/* loaded from: classes4.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w f224048d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar) {
        super(0);
        this.f224048d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new SyncChatroomMemberRequest();
        lVar.f66575b = new SyncChatroomMemberResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/syncchatroommember";
        w wVar = this.f224048d;
        wVar.getClass();
        lVar.f66577d = 4713;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        if (fVar instanceof SyncChatroomMemberRequest) {
            SyncChatroomMemberRequest syncChatroomMemberRequest = (SyncChatroomMemberRequest) fVar;
            syncChatroomMemberRequest.chatroom_name = wVar.f224049d;
            syncChatroomMemberRequest.last_version = wVar.f224050e;
        }
        return oVarA;
    }
}
