package ku2;

import com.tencent.mm.plugin.game.autogen.chatroom.ReceiveChatroomMsgRequest;

/* loaded from: classes4.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ReceiveChatroomMsgRequest f294163d;

    /* renamed from: e */
    public final /* synthetic */ f f294164e;

    public e(f fVar, ReceiveChatroomMsgRequest receiveChatroomMsgRequest) {
        this.f294164e = fVar;
        this.f294163d = receiveChatroomMsgRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f294164e;
        fVar.f294168g = false;
        ReceiveChatroomMsgRequest receiveChatroomMsgRequest = this.f294163d;
        fVar.a(receiveChatroomMsgRequest.chatroom_name, receiveChatroomMsgRequest.seq, receiveChatroomMsgRequest.version);
    }
}
