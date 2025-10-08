package wg1;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.c4;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k4;
import gf5.c0;
import gf5.d0;
import java.util.Map;
import kotlin.jvm.internal.o;
import qt1.s;
import ru1.m;
import sn0.g0;
import wk5.b0;
import wk5.n0;
import wq4.gc;
import wq4.oh5;
import yg1.n;
import zf1.l;

/* loaded from: classes7.dex */
public final class f implements b {
    @Override // wg1.b
    public vg1.h a(long j16, i8 msg, a backupExtraInfo) throws Throwable {
        String strG0;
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
        String str2 = new c4(msg.j()).f183301e;
        o.f(str2, "getOriginalContent(...)");
        int length = str2.length() - 1;
        int i16 = 0;
        boolean z16 = false;
        while (i16 <= length) {
            boolean z17 = o.i(str2.charAt(!z16 ? i16 : length), 32) <= 0;
            if (z16) {
                if (!z17) {
                    break;
                }
                length--;
            } else if (z17) {
                i16++;
            } else {
                z16 = true;
            }
        }
        String string = str2.subSequence(i16, length + 1).toString();
        if (!l.h(string)) {
            string = c4.c(msg.j());
            if (l.h(string)) {
                x8.G1(string);
            } else {
                if (ig1.e.h(msg.V0())) {
                    String strJ2 = msg.j();
                    o.f(strJ2, "getContent(...)");
                    int iH = n0.H(strJ2, ':', 0, false, 6, null);
                    if (msg.J0() == 1 || iH == -1) {
                        strG0 = msg.G0();
                    } else {
                        String strJ3 = msg.j();
                        o.f(strJ3, "getContent(...)");
                        String strSubstring = strJ3.substring(0, iH);
                        o.f(strSubstring, "substring(...)");
                        strG0 = n0.q0(strSubstring).toString();
                    }
                } else {
                    strG0 = msg.G0();
                }
                String strY0 = (!ig1.e.h(msg.V0()) || msg.J0() == 1) ? msg.Y0() : msg.G0();
                gc gcVar = new gc();
                oh5 oh5Var = new oh5();
                oh5Var.f406577d = msg.G0();
                oh5Var.f406578e = true;
                gcVar.f399769f = oh5Var;
                oh5 oh5Var2 = new oh5();
                oh5Var2.f406577d = msg.Y0();
                oh5Var2.f406578e = true;
                gcVar.f399770g = oh5Var2;
                String strB = zf1.k.b(msg, strG0, strY0, gcVar);
                if (msg.J0() == 1 || !ig1.e.h(msg.V0())) {
                    string = strB;
                } else {
                    string = b0.b(strG0 + " :\n                                    " + strB);
                }
            }
        }
        if (string != null && l.g(string)) {
            d0Var.f239127g = string;
            return new vg1.h(d0Var, c0Var);
        }
        m2.s("MicroMsg.RoamBackupItemEmoji", "emoji error:" + x8.G1(string), null);
        n nVar = n.f436613a;
        String strV0 = msg.V0();
        o.f(strV0, "getTalker(...)");
        nVar.g("Backup", j16, strV0, yg1.e.f436590e, nVar.d(msg));
        return null;
    }

    @Override // wg1.b
    public boolean b(i8 msg, d0 msgItem, c0 mediaInfo, vg1.c cVar) throws Throwable {
        o.g(msg, "msg");
        o.g(msgItem, "msgItem");
        o.g(mediaInfo, "mediaInfo");
        String str = msgItem.f239125e;
        String str2 = msgItem.f239126f;
        Object objL = ig1.f.f().e().b().l(2, null);
        o.e(objL, "null cannot be cast to non-null type kotlin.String");
        if (o.b((String) objL, str)) {
            str = str2;
        }
        String content = msgItem.f239127g;
        o.f(content, "content");
        Map<String, String> mapC = da.c(content, "msg", null);
        k4 k4VarP = ((cu1.h) ((gz.g) ((s) bv4.n0.c(s.class))).aa()).P(content, str);
        if (k4VarP == null) {
            m2.s("MicroMsg.RoamBackupItemEmoji", "EmojiMsgInfo is null", null);
            n nVar = n.f436613a;
            String strV0 = msg.V0();
            o.f(strV0, "getTalker(...)");
            nVar.g("Restore", 0L, strV0, yg1.e.f436599q, nVar.d(msg));
            return false;
        }
        EmojiInfo emojiInfoN = ((cu1.h) ((gz.g) ((s) bv4.n0.c(s.class))).aa()).N(k4VarP.f183544d);
        if (emojiInfoN == null) {
            emojiInfoN = new EmojiInfo();
            m.b(k4VarP, emojiInfoN);
            emojiInfoN.field_catalog = 65;
            o.d(cVar);
            cVar.f381501a = emojiInfoN;
        }
        if (mapC.get(".msg.emoji.$androidmd5") == null) {
            String strA = zf1.k.a(k4VarP.f183544d);
            if (!x8.K0(strA)) {
                k4VarP.f183544d = strA;
            }
        }
        String string = k4VarP.f183542b;
        if (ig1.e.h(msg.V0()) && ig1.e.h(string)) {
            String content2 = msgItem.f239127g;
            o.f(content2, "content");
            int I = n0.I(content2, ":", 0, false, 6, null);
            if (I != -1) {
                String content3 = msgItem.f239127g;
                o.f(content3, "content");
                String strSubstring = content3.substring(0, I);
                o.f(strSubstring, "substring(...)");
                string = n0.q0(strSubstring).toString();
            }
        }
        String str3 = string;
        msg.setType(47);
        if (!g0.U0.e()) {
            msg.m1(k4VarP.f183544d);
        }
        wn4.b bVar = new wn4.b();
        try {
            bVar.fromXmlMap(mapC, "msg");
        } catch (Throwable th6) {
            m2.n("MicroMsg.RoamBackupItemEmoji", th6, "recover parse extCommonInfo err", new Object[0]);
        }
        msg.g1(c4.e(str3, 0L, (emojiInfoN.k() || emojiInfoN.D1()) ? false : true, k4VarP.f183544d, false, bVar.k() != null ? bVar.toXml() : ""));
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
