package eu2;

import com.tencent.mm.plugin.game.autogen.chatroom.PublishChatroomMsgRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.PublishChatroomMsgResponse;

/* loaded from: classes7.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f224036d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar) {
        super(0);
        this.f224036d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new PublishChatroomMsgRequest();
        lVar.f66575b = new PublishChatroomMsgResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/publishchatroommsg";
        r rVar = this.f224036d;
        rVar.getClass();
        lVar.f66577d = 4565;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        if (fVar instanceof PublishChatroomMsgRequest) {
            PublishChatroomMsgRequest publishChatroomMsgRequest = (PublishChatroomMsgRequest) fVar;
            publishChatroomMsgRequest.chatroom_name = rVar.f224037d;
            publishChatroomMsgRequest.seq = rVar.f224038e;
        }
        return oVarA;
    }
}
