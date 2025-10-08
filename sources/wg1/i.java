package wg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import gf5.c0;
import gf5.d0;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes7.dex */
public final class i implements b {
    @Override // wg1.b
    public vg1.h a(long j16, i8 msg, a backupExtraInfo) {
        o.g(msg, "msg");
        o.g(backupExtraInfo, "backupExtraInfo");
        if (msg.P0() == 0) {
            return null;
        }
        d0 d0Var = new d0();
        d0Var.f239124d = msg.getType();
        d0Var.f239125e = msg.G0();
        d0Var.f239126f = msg.Y0();
        String strJ = msg.j();
        if (strJ == null) {
            strJ = "";
        }
        d0Var.f239127g = strJ;
        d0Var.f239128h = msg.getCreateTime();
        String str = msg.G;
        d0Var.f239129i = str != null ? str : "";
        d0Var.f239130m = msg.P0();
        d0Var.f239131n = msg.L0();
        if (msg.getType() == 570425393) {
            String strJ2 = msg.j();
            o.f(strJ2, "getContent(...)");
            if (n0.y(strJ2, "type=\"sysmsgtemplate\"", false)) {
                d0Var.f239124d = 10002;
            }
        }
        c0 c0Var = new c0();
        c0Var.f238737d = msg.P0();
        return new vg1.h(d0Var, c0Var);
    }

    @Override // wg1.b
    public boolean b(i8 msg, d0 msgItem, c0 mediaInfo, vg1.c cVar) {
        o.g(msg, "msg");
        o.g(msgItem, "msgItem");
        o.g(mediaInfo, "mediaInfo");
        msg.g1(msgItem.f239127g);
        m2.j("MicroMsg.RoamBackupItemSys", "msg.type:" + msg.getType() + ", content:" + msg.j() + ", msgSource:" + msgItem.f239129i, null);
        String content = msgItem.f239127g;
        o.f(content, "content");
        if (n0.I(content, "<sysmsg", 0, false, 6, null) >= 0) {
            msg.setType(570425393);
            return true;
        }
        msg.setType(10000);
        return true;
    }

    @Override // wg1.b
    public boolean c(i8 msg, long j16) {
        o.g(msg, "msg");
        return false;
    }

    @Override // wg1.b
    public boolean d(d0 msgItem, c0 mediaInfo, i8 msgInfo) {
        o.g(msgItem, "msgItem");
        o.g(mediaInfo, "mediaInfo");
        o.g(msgInfo, "msgInfo");
        return false;
    }

    @Override // wg1.b
    public long g(i8 msg, String mediaId, int i16) {
        o.g(msg, "msg");
        o.g(mediaId, "mediaId");
        return 0L;
    }
}
