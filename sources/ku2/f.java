package ku2;

import bu2.i;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.game.autogen.chatroom.ReceiveChatroomMsgRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.ReceiveChatroomMsgResponse;
import com.tencent.mm.sdk.platformtools.m2;
import eu2.s;
import rd5.t0;
import rg0.j1;

/* loaded from: classes4.dex */
public class f implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public du2.e f294165d;

    /* renamed from: e, reason: collision with root package name */
    public s f294166e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f294167f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f294168g = false;

    public f(i iVar, du2.e eVar) {
        this.f294165d = eVar;
    }

    public final synchronized void a(String str, long j16, String str2) {
        boolean z16 = this.f294168g;
        if (!z16 && this.f294167f) {
            this.f294168g = true;
            this.f294166e = new s(str, j16, str2, hashCode());
            j1.d().g(this.f294166e);
            return;
        }
        m2.j("GameChatRoom.ReceiveChatRoomMsgKeepAliveService", "mIsRunning\uff1a%b, mIsAlive: %b", Boolean.valueOf(z16), Boolean.valueOf(this.f294167f));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        boolean z16;
        if (n1Var.getType() == 4302) {
            s sVar = (s) n1Var;
            if (sVar.f224043f != hashCode()) {
                m2.j("GameChatRoom.ReceiveChatRoomMsgKeepAliveService", "instanceId is diff", null);
                return;
            }
            o oVar = sVar.f224042e;
            ReceiveChatroomMsgRequest receiveChatroomMsgRequest = (ReceiveChatroomMsgRequest) oVar.f66620a.f66594a;
            ReceiveChatroomMsgResponse receiveChatroomMsgResponse = (ReceiveChatroomMsgResponse) oVar.f66621b.f66604a;
            if (i16 == 0 && i17 == 0 && receiveChatroomMsgResponse != null) {
                receiveChatroomMsgRequest.seq = receiveChatroomMsgResponse.next_seq;
                receiveChatroomMsgRequest.version = receiveChatroomMsgResponse.next_version;
                du2.e eVar = this.f294165d;
                if (eVar != null) {
                    eVar.s3(i.KEEP_ALIVE_TYPE_RECEIVE_CHATROOM_MSG, receiveChatroomMsgResponse);
                }
                z16 = false;
            } else {
                z16 = true;
            }
            m2.j("GameChatRoom.ReceiveChatRoomMsgKeepAliveService", "hashcode = %d, chatroom:%s, newSeq:%d, nextVersion:%s, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(hashCode()), receiveChatroomMsgRequest.chatroom_name, Long.valueOf(receiveChatroomMsgRequest.seq), receiveChatroomMsgRequest.version, Integer.valueOf(i16), Integer.valueOf(i17), str);
            ((t0) t0.f344539d).j(new e(this, receiveChatroomMsgRequest), z16 ? 2000L : 0L);
        }
    }
}
