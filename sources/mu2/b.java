package mu2;

import bu2.i;
import com.tencent.mm.autogen.events.GetChatRoomMsgEvent;
import com.tencent.mm.plugin.game.autogen.chatroom.LocalMyChatRoom;
import com.tencent.mm.plugin.game.autogen.chatroom.MyChatroomInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.MyChatroomNotice;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import du2.e;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ku2.d;
import rg0.j1;

/* loaded from: classes4.dex */
public final class b implements e {

    /* renamed from: d */
    public static final b f307118d;

    /* renamed from: e */
    public static final d f307119e;

    /* renamed from: f */
    public static LocalMyChatRoom f307120f;

    /* renamed from: g */
    public static boolean f307121g;

    /* renamed from: h */
    public static long f307122h;

    /* renamed from: i */
    public static MyChatroomNotice f307123i;

    static {
        b bVar = new b();
        f307118d = bVar;
        f307119e = new d(i.KEEP_ALIVE_TYPE_GET_MY_CHAT_ROOM, bVar);
    }

    public final void a(String str) {
        Object objM = j1.u().d().m(y2.USERINFO_GAME_CHAT_ROOM_ENABLE_LONG, 0L);
        o.e(objM, "null cannot be cast to non-null type kotlin.Long");
        long jR1 = x8.r1((Long) objM);
        if ((com.tencent.mm.plugin.game.commlib.i.b() != null && com.tencent.mm.plugin.game.commlib.i.b().f386776d) || ((jR1 > 0L ? 1 : (jR1 == 0L ? 0 : -1)) != 0 && (Math.abs(x8.H1(jR1)) > 172800L ? 1 : (Math.abs(x8.H1(jR1)) == 172800L ? 0 : -1)) < 0)) {
            d dVar = f307119e;
            dVar.f294153d = this;
            synchronized (dVar) {
                try {
                    dVar.f294159m = str == null ? "" : str;
                    m2.j("GameChatRoom.GetMyChatRoomKeepAliveService", "startKeepAlive, topChatRoomName:%s", str);
                    if (dVar.f294156g) {
                        m2.o("GameChatRoom.GetMyChatRoomKeepAliveService", "service exist", new Object[0]);
                    } else {
                        dVar.f294156g = true;
                        m2.o("GameChatRoom.GetMyChatRoomKeepAliveService", "startKeepAlive success", new Object[0]);
                        j1.d().a(4989, dVar);
                        dVar.a(null, dVar.f294159m, "");
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
        }
    }

    public final void b() {
        d dVar = f307119e;
        synchronized (dVar) {
            m2.j("GameChatRoom.GetMyChatRoomKeepAliveService", "stopKeepAlive", null);
            dVar.f294153d = null;
            dVar.f294156g = false;
            dVar.f294157h = false;
            dVar.f294158i = false;
            dVar.f294159m = "";
            dVar.f294160n = "";
            dVar.f294161o = 2;
            ((LinkedList) dVar.f294162p).clear();
            j1.d().s(4989, dVar);
            if (dVar.f294155f != null) {
                j1.d().d(dVar.f294155f);
            }
        }
        f307120f = null;
        f307123i = null;
        f307121g = false;
    }

    @Override // du2.e
    public void s3(i iVar, f fVar) {
        LocalMyChatRoom localMyChatRoom = (LocalMyChatRoom) fVar;
        if ((iVar == null ? -1 : a.f307117a[iVar.ordinal()]) != 1 || localMyChatRoom == null) {
            return;
        }
        f307120f = localMyChatRoom;
        if (f307123i == null) {
            f307123i = localMyChatRoom.my_chatroom_notice;
        }
        f307121g = false;
        if (!x8.L0(localMyChatRoom.my_chatroom_info_list)) {
            Iterator<MyChatroomInfo> it = localMyChatRoom.my_chatroom_info_list.iterator();
            while (it.hasNext()) {
                if (it.next().unread_msg_count > 0) {
                    f307121g = true;
                    f307122h = System.currentTimeMillis();
                }
            }
        }
        GetChatRoomMsgEvent getChatRoomMsgEvent = new GetChatRoomMsgEvent();
        getChatRoomMsgEvent.f51729g.f213416a = localMyChatRoom.toByteArray();
        getChatRoomMsgEvent.e();
    }
}
