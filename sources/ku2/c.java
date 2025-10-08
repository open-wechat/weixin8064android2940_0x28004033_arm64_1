package ku2;

import com.tencent.mm.plugin.game.autogen.chatroom.GetMyChatroomRequest;

/* loaded from: classes4.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GetMyChatroomRequest f294151d;

    /* renamed from: e */
    public final /* synthetic */ d f294152e;

    public c(d dVar, GetMyChatroomRequest getMyChatroomRequest) {
        this.f294152e = dVar;
        this.f294151d = getMyChatroomRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f294152e;
        dVar.f294158i = false;
        GetMyChatroomRequest getMyChatroomRequest = this.f294151d;
        dVar.a(getMyChatroomRequest.chatroom_name_list, dVar.f294159m, getMyChatroomRequest.version);
    }
}
