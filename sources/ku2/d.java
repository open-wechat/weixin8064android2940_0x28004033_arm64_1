package ku2;

import bu2.i;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.game.autogen.chatroom.GetMyChatroomRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.GetMyChatroomResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.LocalMyChatRoom;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eu2.h;
import java.util.LinkedList;
import java.util.List;
import rd5.t0;
import rg0.j1;

/* loaded from: classes4.dex */
public class d implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public du2.e f294153d;

    /* renamed from: e, reason: collision with root package name */
    public final i f294154e;

    /* renamed from: f, reason: collision with root package name */
    public h f294155f;

    /* renamed from: m, reason: collision with root package name */
    public String f294159m;

    /* renamed from: n, reason: collision with root package name */
    public String f294160n;

    /* renamed from: g, reason: collision with root package name */
    public boolean f294156g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f294157h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f294158i = false;

    /* renamed from: o, reason: collision with root package name */
    public int f294161o = 2;

    /* renamed from: p, reason: collision with root package name */
    public final List f294162p = new LinkedList();

    public d(i iVar, du2.e eVar) {
        this.f294154e = iVar;
        this.f294153d = eVar;
    }

    public final synchronized void a(List list, String str, String str2) {
        boolean z16 = this.f294158i;
        if (!z16 && this.f294156g) {
            this.f294160n = str2;
            ((LinkedList) this.f294162p).clear();
            if (list != null) {
                ((LinkedList) this.f294162p).addAll(list);
            }
            this.f294158i = true;
            this.f294155f = new h(list, str, str2, this.f294161o, hashCode());
            j1.d().g(this.f294155f);
            return;
        }
        m2.j("GameChatRoom.GetMyChatRoomKeepAliveService", "mIsRunning\uff1a%b, mIsAlive: %b", Boolean.valueOf(z16), Boolean.valueOf(this.f294156g));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() == 4989) {
            h hVar = (h) n1Var;
            if (hVar.f224012f != hashCode()) {
                m2.j("GameChatRoom.GetMyChatRoomKeepAliveService", "instanceId is diff", null);
                return;
            }
            o oVar = hVar.f224011e;
            GetMyChatroomRequest getMyChatroomRequest = (GetMyChatroomRequest) oVar.f66620a.f66594a;
            GetMyChatroomResponse getMyChatroomResponse = (GetMyChatroomResponse) oVar.f66621b.f66604a;
            boolean z16 = true;
            if (i16 == 0 && i17 == 0 && getMyChatroomResponse != null) {
                String str2 = getMyChatroomRequest.version;
                boolean z17 = x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                if (!str2.equals(getMyChatroomResponse.next_version)) {
                    getMyChatroomRequest.version = getMyChatroomResponse.next_version;
                    synchronized (this) {
                        if (this.f294153d != null && getMyChatroomResponse.my_chatroom_info_list != null) {
                            LocalMyChatRoom localMyChatRoom = new LocalMyChatRoom();
                            localMyChatRoom.my_chatroom_info_list.addAll(getMyChatroomResponse.my_chatroom_info_list);
                            localMyChatRoom.my_chatroom_notice = getMyChatroomResponse.my_chatroom_notice;
                            m2.j("GameChatRoom.GetMyChatRoomKeepAliveService", "before reorder size:%d, after reorder size:%d", Integer.valueOf(getMyChatroomResponse.my_chatroom_info_list.size()), Integer.valueOf(localMyChatRoom.my_chatroom_info_list.size()));
                            this.f294153d.s3(this.f294154e, localMyChatRoom);
                        }
                    }
                    z16 = false;
                }
            }
            m2.j("GameChatRoom.GetMyChatRoomKeepAliveService", "hashcode = %d, newVersion:%s, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(hashCode()), getMyChatroomRequest.version, Integer.valueOf(i16), Integer.valueOf(i17), str);
            ((t0) t0.f344539d).j(new c(this, getMyChatroomRequest), z16 ? 2000L : 0L);
        }
    }
}
