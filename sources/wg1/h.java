package wg1;

import com.tencent.mm.plugin.voip.model.j0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import gf5.c0;
import gf5.d0;
import kotlin.jvm.internal.o;
import wq4.ym6;

/* loaded from: classes7.dex */
public final class h implements b {
    @Override // wg1.b
    public vg1.h a(long j16, i8 msg, a backupExtraInfo) {
        o.g(msg, "msg");
        o.g(backupExtraInfo, "backupExtraInfo");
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
        vg1.g gVar = vg1.g.f381517a;
        if (msgItem.f239124d == 50) {
            try {
                String strV0 = msg.V0();
                o.f(strV0, "getTalker(...)");
                if (gVar.c(strV0)) {
                    m2.j("MicroMsg.RoamBackupItemNormal", "conversation " + msg.V0() + " has voip message, avoid duplicate, return false", null);
                    return false;
                }
                msg.C1(6);
                j0 j0Var = j0.f166632a;
                String content = msgItem.f239127g;
                o.f(content, "content");
                ym6 ym6VarR = j0Var.r(content);
                String str = "voip_content_video";
                if (ym6VarR != null) {
                    msg.r3(ym6VarR.f415343d);
                    m2.j("MicroMsg.RoamBackupItemNormal", "msg.msgSource = " + msg.G, null);
                    msg.C1(ym6VarR.f415345f ? 3 : 6);
                    if (ym6VarR.f415344e == 0) {
                        int i16 = i8.f183483g2;
                    } else {
                        int i17 = i8.f183483g2;
                        str = "voip_content_voice";
                    }
                    msg.g1(str);
                } else {
                    ym6 ym6VarT = j0.t(msg.j());
                    if (ym6VarT == null) {
                        return false;
                    }
                    msg.r3(ym6VarT.f415343d);
                    if (ym6VarT.f415344e == 0) {
                        int i18 = i8.f183483g2;
                    } else {
                        int i19 = i8.f183483g2;
                        str = "voip_content_voice";
                    }
                    msg.g1(str);
                }
            } catch (Throwable th6) {
                m2.e("MicroMsg.RoamBackupItemNormal", "recover voip message error = " + th6.getMessage(), null);
                m2.n("MicroMsg.RoamBackupItemNormal", th6, "", new Object[0]);
                return false;
            }
        }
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
