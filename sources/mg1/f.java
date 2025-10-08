package mg1;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.c4;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k4;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import qg1.x;
import qt1.s;
import sn0.g0;
import wq4.gc;
import wq4.oh5;
import yy0.j1;

/* loaded from: classes7.dex */
public class f implements p {
    public static boolean c(String str) {
        int iIndexOf = str.indexOf(60);
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf);
        }
        return da.c(str, "msg", null) != null;
    }

    @Override // mg1.p
    public int a(String str, gc gcVar, i8 i8Var) throws Throwable {
        a aVar;
        i8Var.g1(gcVar.f399771h.f406577d);
        String str2 = gcVar.f399769f.f406577d;
        String str3 = gcVar.f399770g.f406577d;
        pg1.n nVarH = pg1.k.g().h();
        if (nVarH.f327022o == 0) {
            throw new nt0.c();
        }
        if (((String) nVarH.f327008a.l(2, null)).equals(str2)) {
            str2 = str3;
        }
        String str4 = gcVar.f399771h.f406577d;
        Map mapC = da.c(str4, "msg", null);
        k4 k4VarP = ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).P(str4, str2);
        if (k4VarP == null) {
            m2.s("MicroMsg.BakOldItemEmoji", "EmojiMsgInfo is null", null);
            return -1;
        }
        EmojiInfo emojiInfoN = ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).N(k4VarP.f183544d);
        if (emojiInfoN == null) {
            m2.s("MicroMsg.BakOldItemEmoji", "EmojiInfo is null", null);
            return -1;
        }
        if (mapC.get(".msg.emoji.$androidmd5") == null) {
            String str5 = k4VarP.f183544d;
            if (b.f304860c == null) {
                b.f304860c = new b();
            }
            b bVar = b.f304860c;
            if (bVar.f304861b == null) {
                bVar.c();
            }
            Iterator it = ((HashMap) bVar.f304861b).values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    aVar = null;
                    break;
                }
                aVar = (a) it.next();
                String str6 = aVar.f304857b;
                if (str6 != null && str6.equals(str5)) {
                    break;
                }
            }
            String str7 = aVar == null ? null : aVar.f304856a;
            if (!x8.K0(str7)) {
                k4VarP.f183544d = str7;
            }
        }
        String str8 = (String) mapC.get(".msg.emoji.$productid");
        if (!TextUtils.isEmpty(str8)) {
            k4VarP.f183547g = str8;
        }
        i8Var.setType(47);
        if (!g0.U0.e()) {
            i8Var.m1(k4VarP.f183544d);
        }
        i8Var.g1(c4.e(k4VarP.f183542b, 0L, (emojiInfoN.k() || emojiInfoN.D1()) ? false : true, k4VarP.f183544d, false, ""));
        if (!emojiInfoN.H0()) {
            String strB = pg1.k.g().h().b();
            if (TextUtils.isEmpty(str8)) {
                kg1.a.h(gcVar, 4, strB + k4VarP.f183544d + "_thumb");
                StringBuilder sb6 = new StringBuilder();
                sb6.append(strB);
                sb6.append(k4VarP.f183544d);
                kg1.a.h(gcVar, 5, sb6.toString());
            } else {
                z7 z7VarA = z7.a(strB + str8);
                String str9 = z7VarA.f199965f;
                if (str9 != null) {
                    String strK = e8.k(str9, false, false);
                    if (!str9.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                b3 b3Var = a3.f199467a;
                z2 z2VarO = b3Var.o(z7VarA, null);
                if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                    z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                    if (z2VarO2.a()) {
                        z2VarO2.f199952a.t(z2VarO2.f199953b);
                    }
                }
                kg1.a.h(gcVar, 4, strB + str8 + "/" + k4VarP.f183544d + "_cover");
                StringBuilder sb7 = new StringBuilder();
                sb7.append(strB);
                sb7.append(str8);
                sb7.append("/");
                sb7.append(k4VarP.f183544d);
                kg1.a.h(gcVar, 5, sb7.toString());
            }
            EmojiInfo emojiInfo = new EmojiInfo(strB);
            emojiInfo.field_md5 = k4VarP.f183544d;
            emojiInfo.field_svrid = k4VarP.f183543c;
            emojiInfo.field_catalog = 65;
            emojiInfo.field_type = k4VarP.f183545e;
            emojiInfo.field_size = k4VarP.f183546f;
            emojiInfo.field_state = 0;
            if (!TextUtils.isEmpty(str8)) {
                emojiInfo.field_groupId = str8;
            }
            if (!x8.K0(k4VarP.f183566z)) {
                emojiInfo.field_activityid = k4VarP.f183566z;
            }
            pg1.k.g().h().e().replace(emojiInfo);
        }
        pg1.o.c(i8Var);
        return 0;
    }

    @Override // mg1.p
    public int b(gc gcVar, boolean z16, i8 i8Var, String str, LinkedList linkedList, HashMap map, boolean z17, long j16) throws Throwable {
        int iA;
        int iA2;
        String strSubstring = "";
        int length = x8.K0(i8Var.j()) ? 0 : i8Var.j().getBytes().length;
        String strTrim = new c4(i8Var.j()).f183301e.trim();
        if (!c(strTrim)) {
            strTrim = i8Var.j();
            if (!c(strTrim)) {
                EmojiInfo emojiInfoX1 = pg1.k.g().h().e().X1(i8Var.I0());
                if (emojiInfoX1 == null) {
                    strSubstring = null;
                } else {
                    String md52 = emojiInfoX1.getMd5();
                    if (b.f304860c == null) {
                        b bVar = new b();
                        b.f304860c = bVar;
                        zf1.a.a(bVar);
                    }
                    b bVar2 = b.f304860c;
                    if (bVar2.f304861b == null) {
                        bVar2.c();
                    }
                    a aVar = (a) ((HashMap) bVar2.f304861b).get(md52);
                    if (aVar == null) {
                        aVar = new a(emojiInfoX1.getMd5(), emojiInfoX1.getMd5(), emojiInfoX1.getMd5(), emojiInfoX1.getMd5());
                    }
                    StringWriter stringWriter = new StringWriter();
                    try {
                        XmlSerializer xmlSerializerNewSerializer = XmlPullParserFactory.newInstance().newSerializer();
                        xmlSerializerNewSerializer.setOutput(stringWriter);
                        xmlSerializerNewSerializer.startDocument(rv.f32703b, Boolean.TRUE);
                        xmlSerializerNewSerializer.startTag(null, "msg");
                        xmlSerializerNewSerializer.startTag(null, "emoji");
                        xmlSerializerNewSerializer.attribute(null, "fromusername", gcVar.f399769f.f406577d);
                        xmlSerializerNewSerializer.attribute(null, "tousername", gcVar.f399770g.f406577d);
                        xmlSerializerNewSerializer.attribute(null, "type", emojiInfoX1.field_type + "");
                        String str2 = emojiInfoX1.field_svrid;
                        if (str2 == null) {
                            str2 = "";
                        }
                        xmlSerializerNewSerializer.attribute(null, "idbuffer", str2);
                        xmlSerializerNewSerializer.attribute(null, "md5", aVar.f304857b);
                        xmlSerializerNewSerializer.attribute(null, "len", "1024");
                        xmlSerializerNewSerializer.attribute(null, "androidmd5", aVar.f304856a);
                        xmlSerializerNewSerializer.attribute(null, "androidlen", "1024");
                        xmlSerializerNewSerializer.attribute(null, "productid", emojiInfoX1.field_groupId);
                        xmlSerializerNewSerializer.endTag(null, "emoji");
                        if (emojiInfoX1.k()) {
                            xmlSerializerNewSerializer.startTag(null, "gameext");
                            Map mapC = da.c(emojiInfoX1.j(), "gameext", null);
                            String str3 = (String) mapC.get(".gameext.$type");
                            if (str3 == null) {
                                str3 = "";
                            }
                            String str4 = (String) mapC.get(".gameext.$content");
                            if (str4 == null) {
                                str4 = "";
                            }
                            if (!str3.equals("") && !str4.equals("")) {
                                xmlSerializerNewSerializer.attribute(null, "type", str3.concat(""));
                                xmlSerializerNewSerializer.attribute(null, "content", str4.concat(""));
                                xmlSerializerNewSerializer.endTag(null, "gameext");
                                xmlSerializerNewSerializer.endTag(null, "msg");
                                xmlSerializerNewSerializer.endDocument();
                                stringWriter.flush();
                                stringWriter.close();
                                String string = stringWriter.getBuffer().toString();
                                try {
                                    strSubstring = string.substring(string.indexOf("<msg>"), string.indexOf("</msg>") + 6);
                                } catch (Exception unused) {
                                }
                            }
                            stringWriter.close();
                        } else {
                            xmlSerializerNewSerializer.endTag(null, "msg");
                            xmlSerializerNewSerializer.endDocument();
                            stringWriter.flush();
                            stringWriter.close();
                            String string2 = stringWriter.getBuffer().toString();
                            strSubstring = string2.substring(string2.indexOf("<msg>"), string2.indexOf("</msg>") + 6);
                        }
                    } catch (IOException e16) {
                        m2.n("MicroMsg.EmojiConvert", e16, "", new Object[0]);
                    } catch (IllegalArgumentException e17) {
                        m2.n("MicroMsg.EmojiConvert", e17, "", new Object[0]);
                    } catch (IllegalStateException e18) {
                        m2.n("MicroMsg.EmojiConvert", e18, "", new Object[0]);
                    } catch (XmlPullParserException e19) {
                        m2.n("MicroMsg.EmojiConvert", e19, "", new Object[0]);
                    }
                }
                if (i8Var.J0() == 1 || !pg1.o.d(i8Var.V0())) {
                    strTrim = strSubstring;
                } else {
                    strTrim = i8Var.V0() + " :\n " + strSubstring;
                }
            }
        }
        if (strTrim == null || !c(strTrim)) {
            x8.G1(strTrim);
            return -1;
        }
        oh5 oh5Var = new oh5();
        oh5Var.c(strTrim);
        gcVar.f399771h = oh5Var;
        EmojiInfo emojiInfoX12 = pg1.k.g().h().e().X1(i8Var.I0());
        if ((emojiInfoX12 != null && emojiInfoX12.N1()) || emojiInfoX12 == null) {
            return length;
        }
        if (TextUtils.isEmpty(emojiInfoX12.field_groupId)) {
            String str5 = pg1.k.g().h().b() + emojiInfoX12.getMd5() + "_thumb";
            if (w6.l(str5) < 0) {
                m2.e("MicroMsg.BakOldItemEmoji", "thumbPath error", null);
                return -1;
            }
            iA = o.a(new n(str5, gcVar, linkedList, 4, z16, "_thumb", z17, (x) null));
        } else {
            String str6 = pg1.k.g().h().b() + emojiInfoX12.field_groupId + "/" + emojiInfoX12.getMd5() + "_cover";
            if (w6.l(str6) < 0) {
                m2.e("MicroMsg.BakOldItemEmoji", "thumbPath error", null);
                return -1;
            }
            iA = o.a(new n(str6, gcVar, linkedList, 4, z16, "_thumb", z17, (x) null));
        }
        int i16 = length + iA;
        if (TextUtils.isEmpty(emojiInfoX12.field_groupId) && emojiInfoX12.H0()) {
            iA2 = o.a(new n(pg1.k.g().h().b() + emojiInfoX12.getMd5(), gcVar, linkedList, 5, z16, z17, (x) null, pg1.k.g().h().e().X1(new c4(j1.g(gcVar.f399771h)).f183300d)));
        } else {
            if (!emojiInfoX12.S1()) {
                return i16;
            }
            iA2 = o.a(new n(pg1.k.g().h().b() + emojiInfoX12.field_groupId + "/" + emojiInfoX12.getMd5(), gcVar, linkedList, 5, z16, z17, (x) null, pg1.k.g().h().e().X1(new c4(j1.g(gcVar.f399771h)).f183300d)));
        }
        return i16 + iA2;
    }
}
