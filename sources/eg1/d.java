package eg1;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.c4;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k4;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import dg1.i;
import java.util.LinkedList;
import java.util.Map;
import qt1.s;
import ru1.m;
import sn0.g0;
import wq4.gc;
import wq4.oh5;
import zf1.k;
import zf1.l;

/* loaded from: classes7.dex */
public class d implements i {
    @Override // dg1.i
    public boolean a(gc gcVar, i8 i8Var) {
        return false;
    }

    @Override // dg1.i
    public int b(String str, gc gcVar, i8 i8Var, dg1.a aVar) throws Throwable {
        i8Var.g1(gcVar.f399771h.f406577d);
        String str2 = gcVar.f399769f.f406577d;
        String str3 = gcVar.f399770g.f406577d;
        if (((String) ig1.f.f().e().b().l(2, null)).equals(str2)) {
            str2 = str3;
        }
        String str4 = gcVar.f399771h.f406577d;
        Map<String, String> mapC = da.c(str4, "msg", null);
        k4 k4VarP = ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).P(str4, str2);
        if (k4VarP == null) {
            m2.s("MicroMsg.BackupItemEmoji", "EmojiMsgInfo is null", null);
            return -1;
        }
        EmojiInfo emojiInfoN = ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).N(k4VarP.f183544d);
        if (emojiInfoN == null) {
            emojiInfoN = new EmojiInfo();
            m.b(k4VarP, emojiInfoN);
            emojiInfoN.field_catalog = 65;
            aVar.f211090h = emojiInfoN;
        }
        EmojiInfo emojiInfo = emojiInfoN;
        if (mapC.get(".msg.emoji.$androidmd5") == null) {
            String strA = k.a(k4VarP.f183544d);
            if (!x8.K0(strA)) {
                k4VarP.f183544d = strA;
            }
        }
        String str5 = k4VarP.f183547g;
        i8Var.setType(47);
        if (!g0.U0.e()) {
            i8Var.m1(k4VarP.f183544d);
        }
        wn4.b bVar = new wn4.b();
        try {
            bVar.fromXmlMap(mapC, "msg");
        } catch (Throwable th6) {
            m2.n("MicroMsg.BackupItemEmoji", th6, "recover parse extCommonInfo err", new Object[0]);
        }
        i8Var.g1(c4.e(k4VarP.f183542b, 0L, (emojiInfo.k() || emojiInfo.D1()) ? false : true, k4VarP.f183544d, false, bVar.k() != null ? bVar.toXml() : ""));
        if (!emojiInfo.H0()) {
            ig1.d dVarE = ig1.f.f().e();
            if (dVarE.f269902o == 0) {
                throw new nt0.c();
            }
            String str6 = dVarE.f269903p + "emoji/";
            if (TextUtils.isEmpty(str5)) {
                l.F(gcVar, 4, str6 + k4VarP.f183544d + "_thumb");
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str6);
                sb6.append(k4VarP.f183544d);
                l.F(gcVar, 5, sb6.toString());
            } else {
                z7 z7VarA = z7.a(str6 + str5);
                String str7 = z7VarA.f199965f;
                if (str7 != null) {
                    String strK = e8.k(str7, false, false);
                    if (!str7.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
                    z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
                    if (z2VarO2.a()) {
                        z2VarO2.f199952a.t(z2VarO2.f199953b);
                    }
                }
                l.F(gcVar, 4, str6 + str5 + "/" + k4VarP.f183544d + "_cover");
                StringBuilder sb7 = new StringBuilder();
                sb7.append(str6);
                sb7.append(str5);
                sb7.append("/");
                sb7.append(k4VarP.f183544d);
                l.F(gcVar, 5, sb7.toString());
            }
        }
        return 1;
    }

    @Override // dg1.i
    public int c(gc gcVar, boolean z16, i8 i8Var, String str, LinkedList linkedList, boolean z17) throws Throwable {
        m2.j("MicroMsg.BackupItemEmoji", "msg:" + i8Var.j() + ", msgId:" + i8Var.getMsgId() + ", svrId:" + i8Var.P0() + ", talker:" + i8Var.V0(), null);
        int length = x8.K0(i8Var.j()) ? 0 : i8Var.j().getBytes().length;
        String strTrim = new c4(i8Var.j()).f183301e.trim();
        if (!l.h(strTrim)) {
            strTrim = c4.c(i8Var.j());
            if (!l.h(strTrim)) {
                String strG0 = i8Var.G0();
                if (ig1.e.h(i8Var.V0())) {
                    int iIndexOf = i8Var.j().indexOf(58);
                    if (i8Var.J0() != 1 && iIndexOf != -1) {
                        strG0 = i8Var.j().substring(0, iIndexOf).trim();
                    }
                }
                i8Var.Y0();
                String strY0 = (!ig1.e.h(i8Var.V0()) || i8Var.J0() == 1) ? i8Var.Y0() : i8Var.G0();
                String strB = k.b(i8Var, strG0, strY0, gcVar);
                if (i8Var.J0() == 1 || !ig1.e.h(i8Var.V0())) {
                    strTrim = strB;
                } else {
                    strTrim = strG0 + " :\n " + strB;
                }
            }
        }
        if (strTrim == null || !l.g(strTrim)) {
            x8.G1(strTrim);
            return -1;
        }
        oh5 oh5Var = new oh5();
        oh5Var.c(strTrim);
        gcVar.f399771h = oh5Var;
        return length;
    }
}
