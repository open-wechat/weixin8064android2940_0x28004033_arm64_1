package wg1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import dw0.g1;
import dw0.r0;
import dw0.u0;
import dw0.v0;
import dw0.w0;
import gf5.c0;
import gf5.d0;
import java.io.IOException;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import sn0.g0;
import v55.p;
import v55.w;
import wk5.b0;
import yg1.n;

/* loaded from: classes7.dex */
public final class k implements b {
    @Override // wg1.b
    public vg1.h a(long j16, i8 msg, a backupExtraInfo) throws IOException {
        String xml;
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
        String strD = ig1.e.d(msg, msg.I0(), false);
        if (x8.K0(strD)) {
            n nVar = n.f436613a;
            String strV0 = msg.V0();
            o.f(strV0, "getTalker(...)");
            nVar.g("Backup", j16, strV0, yg1.e.f436590e, nVar.d(msg));
            return null;
        }
        long jL = w6.l(strD);
        if (jL <= 0) {
            n nVar2 = n.f436613a;
            String strV02 = msg.V0();
            o.f(strV02, "getTalker(...)");
            nVar2.g("Backup", j16, strV02, yg1.e.f436589d, nVar2.d(msg));
            return null;
        }
        if (x8.K0(msg.j())) {
            xml = null;
        } else {
            w0 w0VarX0 = r0.ga().x0(msg.P0());
            u0 u0Var = new u0(msg.j());
            bo4.a aVar = new bo4.a();
            aVar.x(w0VarX0 != null ? w0VarX0.f216748p : v0.d(p.a(msg, w.f378993u), strD, 0, true) ? "0" : "4");
            aVar.u((int) jL);
            aVar.r(1);
            aVar.p(0);
            aVar.y(u0Var.f216729b);
            String str2 = u0Var.f216728a;
            if (!x8.K0(str2)) {
                o.f(str2, "getHuman(...)");
                aVar.t(str2);
            }
            aVar.w(u0Var.f216730c ? 1 : 0);
            aVar.s(((j73.e) ((o50.e) n0.c(o50.e.class))).da(msg.V0(), msg.getMsgId()));
            xml = aVar.toXml();
            if (ig1.e.h(msg.V0())) {
                xml = b0.b("\n            " + str2 + ":\n            " + xml + "\n            ");
            }
        }
        d0Var.f239127g = xml;
        String strF = vg1.d.f381512b.f(msg.P0());
        o.f(strF, "getMediaID(...)");
        vg1.i.a(c0Var, strF, 9, strD, d0Var);
        m2.j("MicroMsg.RoamBackupItemVoice", "content : " + d0Var.f239127g, null);
        return new vg1.h(d0Var, c0Var);
    }

    @Override // wg1.b
    public boolean b(i8 msg, d0 msgItem, c0 mediaInfo, vg1.c cVar) {
        int iB;
        int i16;
        o.g(msg, "msg");
        o.g(msgItem, "msgItem");
        o.g(mediaInfo, "mediaInfo");
        String element = msgItem.f239127g;
        if (ig1.e.h(msg.V0()) && (iB = ig1.e.b(element)) != -1 && (i16 = iB + 2) < element.length()) {
            element = element.substring(i16);
        }
        try {
            bo4.a aVar = new bo4.a();
            o.f(element, "element");
            aVar.fromXml(element);
            msg.g1(u0.d(aVar.getFromUsername(), aVar.m(), aVar.o() == 1));
            if (cVar != null) {
                cVar.f381506f = aVar.k();
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.RoamBackupItemVoice", "parsing voice msg xml failed", null);
            m2.n("MicroMsg.RoamBackupItemVoice", e16, "", new Object[0]);
            n nVar = n.f436613a;
            String strV0 = msg.V0();
            o.f(strV0, "getTalker(...)");
            nVar.g("Restore", 0L, strV0, yg1.e.f436602t, nVar.d(msg));
        }
        String strS0 = g1.s0(msg.P0());
        if (!g0.U0.j()) {
            msg.m1(strS0);
        }
        m2.j("MicroMsg.RoamBackupItemVoice", "insert voice msg, svrId:" + msg.P0(), null);
        LinkedList linkedList = mediaInfo.f238740g;
        if (linkedList.size() == 1) {
            String strD = ig1.e.d(msg, strS0, true);
            w6.x((String) linkedList.get(0), strD);
            vg1.g.f381517a.j(msg.P0(), strD);
        } else {
            m2.e("MicroMsg.RoamBackupItemVoice", "mediaCount error, count:" + linkedList.size(), null);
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
        if (msgInfo.getType() == 34) {
            String strD = ig1.e.d(msgInfo, msgInfo.I0(), false);
            m2.j("MicroMsg.RoamBackupItemVoice", "complementMediaFile, existFullPath = " + strD + ", len = " + w6.l(strD), null);
            if (w6.l(strD) == 0) {
                LinkedList linkedList = mediaInfo.f238740g;
                if (linkedList.size() == 1) {
                    w6.x((String) linkedList.get(0), strD);
                } else {
                    m2.e("MicroMsg.RoamBackupItemVoice", "mediaCount error, count:" + linkedList.size(), null);
                }
                return true;
            }
        }
        return false;
    }

    @Override // wg1.b
    public long g(i8 msg, String mediaId, int i16) {
        o.g(msg, "msg");
        o.g(mediaId, "mediaId");
        String strD = ig1.e.d(msg, msg.I0(), false);
        if (i16 == 9) {
            return w6.l(strD);
        }
        return 0L;
    }
}
