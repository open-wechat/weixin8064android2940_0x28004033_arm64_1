package ku2;

import com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomRealtimeInfoRequest;

/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GetChatroomRealtimeInfoRequest f294145d;

    /* renamed from: e */
    public final /* synthetic */ b f294146e;

    public a(b bVar, GetChatroomRealtimeInfoRequest getChatroomRealtimeInfoRequest) {
        this.f294146e = bVar;
        this.f294145d = getChatroomRealtimeInfoRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f294146e;
        bVar.f294150g = false;
        GetChatroomRealtimeInfoRequest getChatroomRealtimeInfoRequest = this.f294145d;
        bVar.a(getChatroomRealtimeInfoRequest.chatroom_name, getChatroomRealtimeInfoRequest.version);
    }
}
