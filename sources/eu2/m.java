package eu2;

import com.tencent.mm.plugin.game.autogen.chatroom.GetUserAtMemberListRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.GetUserAtMemberListResponse;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f224025d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(0);
        this.f224025d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new GetUserAtMemberListRequest();
        lVar.f66575b = new GetUserAtMemberListResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/getuseratmemberlist";
        n nVar = this.f224025d;
        nVar.getClass();
        lVar.f66577d = 5069;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        if (fVar instanceof GetUserAtMemberListRequest) {
            ((GetUserAtMemberListRequest) fVar).chatroom_name = nVar.f224026d;
        }
        return oVarA;
    }
}
