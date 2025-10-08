package eu2;

import com.tencent.mm.plugin.game.autogen.chatroom.BatchGetSimpleChatroomMemberRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.BatchGetSimpleChatroomMemberResponse;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f224015d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar) {
        super(0);
        this.f224015d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new BatchGetSimpleChatroomMemberRequest();
        lVar.f66575b = new BatchGetSimpleChatroomMemberResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/batchgetsimplechatroommember";
        l lVar2 = this.f224015d;
        lVar2.getClass();
        lVar.f66577d = 4952;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        if (fVar instanceof BatchGetSimpleChatroomMemberRequest) {
            ((BatchGetSimpleChatroomMemberRequest) fVar).username_list = lVar2.f224017d;
        }
        return oVarA;
    }
}
