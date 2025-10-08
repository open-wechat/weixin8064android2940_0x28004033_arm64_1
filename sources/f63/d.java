package f63;

import ah0.v;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.g4;
import com.tencent.mm.plugin.finder.extension.reddot.f2;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.newlife.FinderCmdItem;
import com.tencent.wechat.aff.newlife.FinderSyncClientInfo;
import dz0.w6;
import gf5.j3;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.o;
import ox.g2;
import pp2.f5;
import pp2.p;
import pp2.w8;
import u01.w0;
import u01.x0;
import urgen.ur_C563.UR_379F;
import wq4.fl2;
import wq4.jq2;
import z20.e;

/* loaded from: classes9.dex */
public final class d extends a {

    /* renamed from: a */
    public boolean f226100a;

    /* renamed from: b */
    public final ConcurrentLinkedQueue f226101b = new ConcurrentLinkedQueue();

    @Override // z20.f
    public boolean b(int i16, j3 j3Var) {
        if (i16 != 11) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("[canSendSyncRequest] bizScene=");
        sb6.append(j3Var != null ? Integer.valueOf(j3Var.f241189e) : null);
        sb6.append(" isAfterMMEcInit=");
        sb6.append(this.f226100a);
        m2.j("MMEcRedDotHandler", sb6.toString(), null);
        if (!this.f226100a) {
            return false;
        }
        int i17 = j3Var != null ? j3Var.f241189e : 0;
        return i17 == 5000 || i17 == 5001 || i17 == 5002;
    }

    @Override // z20.f
    public boolean f(int i16) {
        return i16 == 11;
    }

    @Override // z20.f
    public boolean g(String path) {
        o.g(path, "path");
        return o.b(path, "Card.Entrance.Left") || o.b(path, "Card.Entrance.Right") || o.b(path, "MyTab");
    }

    @Override // z20.f
    public byte[] i(int i16) {
        if (((w8) n0.c(w8.class)) == null) {
            return null;
        }
        p source = p.CardPackage;
        o.g(source, "source");
        int iB = g4.f96694a.b(source, null);
        FinderSyncClientInfo finderSyncClientInfoNewBuilder = FinderSyncClientInfo.newBuilder();
        finderSyncClientInfoNewBuilder.setFinderEntranceTitleLengthLimit(iB * 2);
        finderSyncClientInfoNewBuilder.setFinderEntranceSingleTitleLengthLimit(iB);
        return finderSyncClientInfoNewBuilder.build().toByteArray();
    }

    @Override // f63.a
    public void l(FinderCmdItem cmdItem, int i16) {
        o.g(cmdItem, "cmdItem");
        m2.j("MMEcRedDotHandler", "[doCmdItem] scene=" + i16 + " cmdId=" + cmdItem.cmdId, null);
        int i17 = cmdItem.cmdId;
        if (i17 == 50000) {
            try {
                jq2 jq2Var = new jq2();
                g gVar = cmdItem.cmdBuf;
                if (gVar != null) {
                    jq2Var.parseFrom(gVar.g());
                    m(jq2Var);
                    ((f2) ((w6) ((f5) n0.c(f5.class))).ke()).Z0(jq2Var, "mmec_processTabTips");
                } else {
                    m2.s("MMEcRedDotHandler", "processTabTips cmdBuf null", null);
                }
                return;
            } catch (Exception e16) {
                m2.n("MMEcRedDotHandler", e16, "processTabTips exception", new Object[0]);
                return;
            }
        }
        if (i17 == 50001) {
            try {
                fl2 fl2Var = new fl2();
                g gVar2 = cmdItem.cmdBuf;
                if (gVar2 != null) {
                    fl2Var.parseFrom(gVar2.g());
                    ((w6) ((f5) n0.c(f5.class))).ke().H0(fl2Var);
                } else {
                    m2.s("MMEcRedDotHandler", "processRevokeTabTips cmdBuf null", null);
                }
            } catch (Exception e17) {
                m2.n("MMEcRedDotHandler", e17, "processRevokeTabTips exception", new Object[0]);
            }
        }
    }

    public final void m(jq2 jq2Var) {
        boolean z16 = ((ty.a) ((g2) n0.c(g2.class))).da().f256998a != 0;
        m2.j("MMEcRedDotHandler", "[processTabTips] isUseNewCardEntrance=" + z16, null);
        if (z16) {
            return;
        }
        LinkedList list = jq2Var.getList(0);
        o.f(list, "getTab_tips_info(...)");
        v.c0(list, c.f226099d);
    }

    public final void n(String source) {
        o.g(source, "source");
        StringBuilder sb6 = new StringBuilder("[onMMEcInitCgiBackSuccessfully] source=");
        sb6.append(source);
        sb6.append(" pendingSyncList=");
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f226101b;
        sb6.append(concurrentLinkedQueue.size());
        m2.j("MMEcRedDotHandler", sb6.toString(), null);
        this.f226100a = true;
        m2.j("MMEcRedDotHandler", "[syncScene] syncScene=6", null);
        w0 w0VarAa = ((b30.a) ((e) n0.c(e.class))).aa();
        if (w0VarAa != null) {
            UR_379F.UR_D93D(((x0) w0VarAa).getCppPointer(), 11, 6);
        }
        if (true ^ concurrentLinkedQueue.isEmpty()) {
            w0 w0VarAa2 = ((b30.a) ((e) n0.c(e.class))).aa();
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (w0VarAa2 != null) {
                    byte[] recvData = bVar.f226098a;
                    o.g(recvData, "recvData");
                    UR_379F.UR_6FB1(((x0) w0VarAa2).getCppPointer(), 11L, 5L, recvData);
                }
            }
            concurrentLinkedQueue.clear();
        }
    }
}
