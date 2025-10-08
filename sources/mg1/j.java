package mg1;

import aw0.a3;
import aw0.r2;
import aw0.t2;
import aw0.u2;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import p53.t0;
import qg1.x;
import sn0.g0;
import v55.w;
import wq4.gc;
import wq4.oh5;

/* loaded from: classes7.dex */
public class j implements p {
    @Override // mg1.p
    public int a(String str, gc gcVar, i8 i8Var) {
        String strD;
        t2 t2Var = new t2();
        t2Var.f9980q = gcVar.f399769f.f406577d;
        t2Var.f9973j = i8Var.getCreateTime();
        t2Var.f9965c = gcVar.f399782v;
        Map mapC = da.c(gcVar.f399771h.f406577d, "msg", null);
        if (mapC != null) {
            try {
                t2Var.f9969f = x8.O((String) mapC.get(".msg.videomsg.$length"), 0);
                t2Var.f9976m = x8.O((String) mapC.get(".msg.videomsg.$playlength"), 0);
                t2Var.f9982s = (String) mapC.get(".msg.videomsg.$fromusername");
                t2Var.f9983t = x8.O((String) mapC.get(".msg.videomsg.$type"), 0) == 44 ? 1 : 0;
            } catch (Exception e16) {
                m2.e("MicroMsg.BakOldItemVideo", "parsing voice msg xml failed", null);
                m2.n("MicroMsg.BakOldItemVideo", e16, "", new Object[0]);
            }
        } else {
            m2.e("MicroMsg.BakOldItemVideo", "videomsg paseXml failed:%s", gcVar.f399771h.f406577d);
            i8Var.g1(gcVar.f399771h.f406577d);
        }
        if (kg1.a.a(gcVar, 10) || kg1.a.a(gcVar, 12)) {
            t2Var.p(199);
        } else {
            t2Var.p(111);
        }
        String strH = t2Var.h();
        rj.l lVar = u2.f10015c;
        String strA = a3.a(strH);
        if (!g0.U0.i()) {
            t2Var.f9961a = strA;
        }
        if (i8Var.getType() != 62) {
            i8Var.setType(43);
        }
        i8Var.g1(r2.a(t2Var.e(), t2Var.f9975l, false));
        t2Var.f9977n = pg1.o.c(i8Var);
        t2Var.n(i8Var.V0());
        t2Var.f9974k = x8.i1();
        t2Var.f9978o = 0;
        pg1.n nVarH = pg1.k.g().h();
        if (nVarH.f327022o == 0) {
            throw new nt0.c();
        }
        nVarH.f327015h.u(t2Var);
        String strLb = ((y40.b) ((t0) n0.c(t0.class))).lb(i8Var, strA, true);
        if (i8Var.getType() == 62) {
            kg1.a.h(gcVar, 13, strLb);
            strD = kg1.a.d(gcVar, 12, null);
        } else {
            kg1.a.h(gcVar, 11, strLb);
            strD = kg1.a.d(gcVar, 10, null);
        }
        if (strD != null) {
            w6.c(kg1.a.f(strD), ((y40.b) ((t0) n0.c(t0.class))).cb(i8Var, w.f378991s, strA, true));
        }
        return 0;
    }

    @Override // mg1.p
    public int b(gc gcVar, boolean z16, i8 i8Var, String str, LinkedList linkedList, HashMap map, boolean z17, long j16) throws Throwable {
        t2 t2VarG;
        int i16;
        t2 t2VarG2;
        int iA;
        int iA2 = 0;
        String strCb = ((y40.b) ((t0) n0.c(t0.class))).cb(i8Var, w.f378991s, i8Var.I0(), false);
        String strI0 = i8Var.I0();
        String string = null;
        if (x8.K0(strI0)) {
            t2VarG = null;
        } else {
            pg1.n nVarH = pg1.k.g().h();
            if (nVarH.f327022o == 0) {
                throw new nt0.c();
            }
            t2VarG = nVarH.f327015h.g(strI0);
        }
        boolean z18 = t2VarG == null || t2VarG.f9972i == 199;
        r6 r6Var = new r6(strCb);
        int iZ = (z18 && r6Var.m()) ? (int) r6Var.z() : 0;
        String strLb = ((y40.b) ((t0) n0.c(t0.class))).lb(i8Var, i8Var.I0(), false);
        r6 r6Var2 = new r6(strLb);
        int iZ2 = r6Var2.m() ? (int) r6Var2.z() : 0;
        if (z16) {
            return iZ2 + iZ;
        }
        if (iZ2 != 0) {
            if (i8Var.getType() == 62) {
                i16 = 62;
                iA = o.a(new n(strLb, gcVar, linkedList, 13, z16, "_thumb", z17, (x) null));
            } else {
                i16 = 62;
                iA = o.a(new n(strLb, gcVar, linkedList, 11, z16, "_thumb", z17, (x) null));
            }
            iA2 = 0 + iA;
        } else {
            i16 = 62;
        }
        if (z18 && iZ != 0) {
            iA2 += i8Var.getType() == i16 ? o.a(new n(strCb, gcVar, linkedList, 12, z16, z17, null)) : o.a(new n(strCb, gcVar, linkedList, 10, z16, z17, null));
        }
        String strI02 = i8Var.I0();
        if (x8.K0(strI02)) {
            t2VarG2 = null;
        } else {
            pg1.n nVarH2 = pg1.k.g().h();
            if (nVarH2.f327022o == 0) {
                throw new nt0.c();
            }
            t2VarG2 = nVarH2.f327015h.g(strI02);
        }
        if (t2VarG2 != null) {
            int i17 = i8Var.getType() == i16 ? i16 : 43;
            gcVar.f399767d = i17;
            if (!x8.K0(i8Var.j())) {
                String strE = pg1.o.d(i8Var.V0()) ? t2VarG2.e() : gcVar.f399769f.f406577d;
                StringWriter stringWriter = new StringWriter();
                try {
                    XmlSerializer xmlSerializerNewSerializer = XmlPullParserFactory.newInstance().newSerializer();
                    xmlSerializerNewSerializer.setOutput(stringWriter);
                    xmlSerializerNewSerializer.startTag(null, "msg");
                    xmlSerializerNewSerializer.startTag(null, "videomsg");
                    Map mapC = da.c(t2VarG2.g(), "msg", null);
                    if (mapC != null) {
                        xmlSerializerNewSerializer.attribute(null, "aeskey", "" + ((String) mapC.get(".msg.videomsg.$aeskey")));
                        xmlSerializerNewSerializer.attribute(null, "cdnthumbaeskey", "" + ((String) mapC.get(".msg.videomsg.$cdnthumbaeskey")));
                        xmlSerializerNewSerializer.attribute(null, "cdnvideourl", "" + ((String) mapC.get(".msg.videomsg.$cdnvideourl")));
                        xmlSerializerNewSerializer.attribute(null, "cdnthumburl", "" + ((String) mapC.get(".msg.videomsg.$cdnthumburl")));
                        xmlSerializerNewSerializer.attribute(null, "cdnthumblength", "" + ((String) mapC.get(".msg.videomsg.$cdnthumblength")));
                    }
                    xmlSerializerNewSerializer.attribute(null, "playlength", "" + t2VarG2.f9976m);
                    xmlSerializerNewSerializer.attribute(null, "length", "" + t2VarG2.f9969f);
                    xmlSerializerNewSerializer.attribute(null, "type", "" + i17);
                    if (!x8.K0(strE)) {
                        xmlSerializerNewSerializer.attribute(null, "fromusername", strE);
                    }
                    xmlSerializerNewSerializer.attribute(null, "md5", "" + t2VarG2.A);
                    xmlSerializerNewSerializer.endTag(null, "videomsg");
                    xmlSerializerNewSerializer.endTag(null, "msg");
                    xmlSerializerNewSerializer.endDocument();
                    stringWriter.flush();
                    stringWriter.close();
                    string = stringWriter.getBuffer().toString();
                } catch (Exception e16) {
                    m2.e("MicroMsg.BakOldItemVideo", "packetVoice xml error: " + e16.toString(), null);
                }
            }
        }
        if (string == null) {
            return iA2;
        }
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = string;
        oh5Var.f406578e = true;
        gcVar.f399771h = oh5Var;
        return iA2 + string.length();
    }
}
