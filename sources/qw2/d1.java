package qw2;

import android.content.Context;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveCommentWrapperInfoPayload;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveSingleCommentPayload;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$SimpleLiveStateChangePayload;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import qb2.ab;
import qb2.nc;
import wq4.n44;
import wq4.o44;

/* loaded from: classes8.dex */
public final class d1 implements vb5.n {

    /* renamed from: a */
    public final /* synthetic */ g1 f340588a;

    public d1(g1 g1Var) {
        this.f340588a = g1Var;
    }

    public void a(List list, n44 n44Var) {
        ((j20.u) bv4.n0.c(j20.u.class)).getClass();
        if (j20.u.f276170g.getBoolean("disableLiveInfo", false)) {
            m2.j("MicroMsg.GameLiveMainProcessService", "receive onLiveInfoChanged,but is disableLiveInfo", null);
            return;
        }
        GameLiveAppbrandEventService$LiveCommentWrapperInfoPayload gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload = new GameLiveAppbrandEventService$LiveCommentWrapperInfoPayload(0L, 0L, 0L, 0L, 0L, null);
        if (n44Var != null) {
            gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload.f133561d = n44Var.getLong(3);
            gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload.f133562e = n44Var.getLong(4);
            gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload.f133563f = n44Var.getLong(1);
            gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload.f133564g = n44Var.getLong(0);
            gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload.f133565h = n44Var.getLong(5);
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                o44 o44Var = (o44) it.next();
                GameLiveAppbrandEventService$LiveSingleCommentPayload gameLiveAppbrandEventService$LiveSingleCommentPayload = new GameLiveAppbrandEventService$LiveSingleCommentPayload(0, null, null, null, 0, 0L, 0, 0, null, null, null, 0);
                gameLiveAppbrandEventService$LiveSingleCommentPayload.f133585d = Integer.valueOf(o44Var.getInteger(0));
                gameLiveAppbrandEventService$LiveSingleCommentPayload.f133586e = o44Var.getString(1);
                gameLiveAppbrandEventService$LiveSingleCommentPayload.f133587f = o44Var.getString(9);
                gameLiveAppbrandEventService$LiveSingleCommentPayload.f133588g = o44Var.getString(2);
                gameLiveAppbrandEventService$LiveSingleCommentPayload.f133589h = Integer.valueOf(o44Var.getInteger(3));
                gameLiveAppbrandEventService$LiveSingleCommentPayload.f133590i = Long.valueOf(o44Var.getLong(4));
                gameLiveAppbrandEventService$LiveSingleCommentPayload.f133591m = Integer.valueOf(o44Var.getInteger(15));
                gameLiveAppbrandEventService$LiveSingleCommentPayload.f133592n = Integer.valueOf(o44Var.getInteger(8));
                gameLiveAppbrandEventService$LiveSingleCommentPayload.f133593o = o44Var.getString(10);
                gameLiveAppbrandEventService$LiveSingleCommentPayload.f133594p = o44Var.getString(12);
                gameLiveAppbrandEventService$LiveSingleCommentPayload.f133595q = o44Var.getString(13);
                if (o44Var.getInteger(15) != 0) {
                    gameLiveAppbrandEventService$LiveSingleCommentPayload.f133596r = o44Var.getInteger(11) / o44Var.getInteger(15);
                } else {
                    gameLiveAppbrandEventService$LiveSingleCommentPayload.f133596r = o44Var.getInteger(11);
                }
                arrayList.add(gameLiveAppbrandEventService$LiveSingleCommentPayload);
            }
            gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload.f133566i = arrayList;
        }
        m2.j("MicroMsg.GameLiveMainProcessService", "decide to send IPC msg", null);
        com.tencent.mm.ipcinvoker.extension.l.a(((j20.u) bv4.n0.c(j20.u.class)).aa(), new GameLiveCommonService$IPCLiveControlData(j20.l.F, null, 0, gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload, 6, null), j20.q.class, null);
    }

    public void b(int i16) {
        ((j20.u) bv4.n0.c(j20.u.class)).getClass();
        if (j20.u.f276170g.getBoolean("disableMicInfo", false)) {
            m2.j("MicroMsg.GameLiveMainProcessService", "receive LiveVoiceVolume msg, but disableMicInfo", null);
        } else {
            com.tencent.mm.ipcinvoker.extension.l.a(((j20.u) bv4.n0.c(j20.u.class)).aa(), new GameLiveCommonService$IPCLiveControlData(j20.l.G, null, 0, new GameLiveAppbrandEventService$SimpleLiveStateChangePayload(ph5.b1.d(new oh5.l("micVolume", Integer.valueOf(i16)))), 6, null), j20.q.class, null);
        }
    }

    public void c(boolean z16, String str, Integer num) {
        String str2 = "zbql:onMiniWindowStatusChange,isShown:" + z16 + ",isGameLiving:%b,appid:" + str + ",versionType:" + num + ",state:%s";
        Object[] objArr = new Object[2];
        objArr[0] = ((j20.u) bv4.n0.c(j20.u.class)).fa(str == null ? "" : str, num != null ? num.intValue() : 0);
        objArr[1] = ((j20.u) bv4.n0.c(j20.u.class)).da().h();
        m2.j("MicroMsg.GameLiveMainProcessService", str2, objArr);
        if (z16) {
            j20.u uVar = (j20.u) bv4.n0.c(j20.u.class);
            if (str == null) {
                str = "";
            }
            if (uVar.fa(str, num != null ? num.intValue() : 0).booleanValue() && ((j20.u) bv4.n0.c(j20.u.class)).da() == j20.j.f276134h) {
                this.f340588a.getClass();
                s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
                Context context = a3.f181960a;
                ((v4) x0Var).getClass();
                nc ncVar = nc.f334681a;
                ah0.v.V(new ab(false, context));
                m2.j("MicroMsg.GameLiveMainProcessService", "hide MinimizeGameLive", null);
            }
        }
    }

    public void d(boolean z16, int i16) {
        g1 g1Var = this.f340588a;
        if (z16) {
            m2.j("MicroMsg.GameLiveMainProcessService", "zbql:receive startLive success callback from finder", null);
            g1Var.getClass();
            m2.j("MicroMsg.GameLiveMainProcessService", "enableAudio", null);
            g1Var.f340598d = false;
            g1Var.da(true);
            g1Var.fa();
            com.tencent.mm.ipcinvoker.extension.l.a(((j20.u) bv4.n0.c(j20.u.class)).aa(), new GameLiveCommonService$IPCLiveControlData(j20.l.D, null, 0, null, 14, null), j20.q.class, null);
            return;
        }
        if (i16 != 1) {
            if (i16 != 2) {
                m2.j("MicroMsg.GameLiveMainProcessService", "zbql:invalid errType", null);
                return;
            }
            m2.e("MicroMsg.GameLiveMainProcessService", "zbql:PostErrType.ENTER_ROOM_FAIL", null);
            ((j20.u) bv4.n0.c(j20.u.class)).ma();
            g1Var.Ba();
            return;
        }
        m2.j("MicroMsg.GameLiveMainProcessService", "zbql:PostErrType.USER_CANCEL", null);
        j20.l lVar = j20.l.B;
        com.tencent.mm.plugin.appbrand.menu.t[] tVarArr = com.tencent.mm.plugin.appbrand.menu.t.f81028d;
        com.tencent.mm.plugin.appbrand.menu.s[] sVarArr = com.tencent.mm.plugin.appbrand.menu.s.f81025d;
        g1Var.sa(lVar, 3, 0);
        ((j20.u) bv4.n0.c(j20.u.class)).ma();
        g1Var.Ba();
    }

    public void e(boolean z16, int i16, int i17) {
        if (z16) {
            com.tencent.mm.ipcinvoker.extension.l.a(((j20.u) bv4.n0.c(j20.u.class)).aa(), new GameLiveCommonService$IPCLiveControlData(j20.l.E, null, 0, new GameLiveAppbrandEventService$SimpleLiveStateChangePayload(ph5.c1.j(new oh5.l("shareUserCount", Integer.valueOf(i16)), new oh5.l("shareRoomCount", Integer.valueOf(i17)))), 6, null), j20.q.class, null);
        } else {
            m2.j("MicroMsg.GameLiveMainProcessService", "ShareLiveToConversation failed", null);
        }
    }
}
