package mg1;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.modelimage.o0;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.t2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.LinkedList;
import java.util.Map;
import p53.t0;
import qr.s0;
import sn0.g0;
import v55.w;
import wq4.gc;
import wq4.nh5;
import wq4.oh5;

/* loaded from: classes7.dex */
public class h implements p {
    @Override // mg1.p
    public int a(String str, gc gcVar, i8 i8Var) throws Throwable {
        oh5 oh5Var;
        e0 e0VarN2;
        String str2;
        e0 e0Var;
        byte[] bArrO;
        int i16;
        String str3;
        int i17;
        o0 o0Var;
        String str4;
        String str5;
        long j16;
        i8 i8Var2;
        int i18 = 0;
        String str6 = "MicroMsg.BakOldItemImg";
        if (gcVar == null || (oh5Var = gcVar.f399771h) == null) {
            m2.e("MicroMsg.BakOldItemImg", "recover bakitem or bakitem content is null", null);
            return 0;
        }
        String str7 = oh5Var.f406577d;
        boolean z16 = x8.f182599a;
        if (str7 == null) {
            str7 = "";
        }
        String str8 = new String(str7);
        nh5 nh5Var = gcVar.f399779s;
        if (nh5Var != null) {
            int i19 = nh5Var.f405658d;
        }
        LinkedList linkedList = gcVar.f399778r;
        if (linkedList != null) {
            linkedList.toString();
        }
        LinkedList linkedList2 = gcVar.f399777q;
        if (linkedList2 != null) {
            linkedList2.toString();
        }
        i8Var.g1(str8);
        o0 o0VarF = pg1.k.g().h().f();
        if (i8Var.J0() == 1) {
            e0VarN2 = i8Var.getMsgId() != 0 ? o0VarF.D2(i8Var.V0(), i8Var.getMsgId()) : null;
            if (e0VarN2 == null || e0VarN2.f66876a == 0) {
                e0VarN2 = o0VarF.N2(i8Var.V0(), i8Var.P0());
            }
        } else {
            e0VarN2 = o0VarF.N2(i8Var.V0(), i8Var.P0());
        }
        e0 e0Var2 = e0VarN2;
        Map mapC = da.c(str8, "msg", null);
        boolean z17 = mapC != null && x8.U((String) mapC.get(".msg.img.$hdlength"), 0L) > 0;
        String strD = kg1.a.d(gcVar, 3, null);
        String str9 = strD == null ? "" : strD;
        if (gcVar.f399781u == 3 && gcVar.f399779s != null) {
            w6.a(kg1.a.b() + "backupMeida/" + kg1.a.c(str9) + str9, gcVar.f399779s.f405660f.f181696a);
        }
        String strD2 = kg1.a.d(gcVar, 2, null);
        if (strD2 == null) {
            strD2 = "";
        }
        if (gcVar.f399781u == 2 && gcVar.f399779s != null) {
            w6.a(kg1.a.b() + "backupMeida/" + kg1.a.c(strD2) + strD2, gcVar.f399779s.f405660f.f181696a);
        }
        if (x8.K0(strD2)) {
            m2.e("MicroMsg.BakOldItemImg", "imgName is null, imgName = hdName", null);
            str2 = str9;
        } else {
            str2 = strD2;
        }
        byte[] bArrG = kg1.a.g(gcVar, 1);
        if (bArrG == null) {
            m2.j("MicroMsg.BakOldItemImg", "getThumbBuf is null and read from mediapath", null);
            String strF = kg1.a.f(str2);
            StringBuilder sb6 = new StringBuilder("");
            e0Var = e0Var2;
            sb6.append(System.currentTimeMillis());
            sb6.append(" ");
            String strG = rj.k.g(sb6.toString().getBytes());
            String str10 = kg1.a.b() + "backupMeida/" + kg1.a.c(strG);
            String str11 = str10 + strG;
            z7 z7VarA = z7.a(str10);
            String str12 = z7VarA.f199965f;
            if (str12 != null) {
                String strK = e8.k(str12, false, false);
                if (!str12.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            int iD = t2.d(str11);
            if (iD > 0) {
                if (!t2.b(strF, Bitmap.CompressFormat.JPEG, 90, str11, iD)) {
                    m2.e("MicroMsg.BakOldItemImg", "createLongPictureThumbNail failed", null);
                    return -1;
                }
            } else if (!x.s(strF, 120, 120, Bitmap.CompressFormat.JPEG, 90, str11)) {
                m2.e("MicroMsg.BakOldItemImg", "createThumbNail failed", null);
                return -1;
            }
            i18 = 0;
            bArrO = w6.O(str11, 0, -1);
        } else {
            e0Var = e0Var2;
            m2.j("MicroMsg.BakOldItemImg", "getThumbBuf len:%d", Integer.valueOf(bArrG.length));
            bArrO = bArrG;
        }
        if (bArrO == null) {
            m2.e("MicroMsg.BakOldItemImg", "img buf is null", null);
            return -1;
        }
        String str13 = str9;
        String strCa = ((y40.b) ((t0) n0.c(t0.class))).Ca(i8Var, w.f378982g, str9, "", "", true, true);
        String strCa2 = ((y40.b) ((t0) n0.c(t0.class))).Ca(i8Var, w.f378983h, str2, "", "", true, true);
        if (e0Var.f66876a == 0) {
            if (z17) {
                str3 = strCa2;
                i17 = -1;
                o0Var = o0VarF;
                str4 = str8;
                i16 = i18;
                long jZ4 = o0VarF.z4(i8Var, i8Var.V0(), bArrO, 2, gcVar.f399782v, true, str13, kg1.a.e(gcVar, 3), str8, new PString(), new PInt(), new PInt());
                str5 = strCa;
                if (kg1.a.h(gcVar, 3, str5)) {
                    str6 = "MicroMsg.BakOldItemImg";
                } else {
                    str6 = "MicroMsg.BakOldItemImg";
                    m2.e(str6, "writeItem MMBAK_HD_IMG failed:%s", str5);
                }
                j16 = jZ4;
            } else {
                str3 = strCa2;
                i17 = -1;
                o0Var = o0VarF;
                str4 = str8;
                i16 = i18;
                str5 = strCa;
                j16 = 0;
            }
            int iE = kg1.a.e(gcVar, 2);
            int iE2 = iE <= 0 ? kg1.a.e(gcVar, 3) : iE;
            PString pString = new PString();
            PInt pInt = new PInt();
            PInt pInt2 = new PInt();
            long j17 = j16;
            String str14 = str6;
            String str15 = str5;
            long jZ42 = o0Var.z4(i8Var, i8Var.V0(), bArrO, 2, gcVar.f399782v, false, str2, iE2, str4, pString, pInt, pInt2);
            if (!kg1.a.h(gcVar, 2, str3)) {
                m2.e(str14, "writeItem MMBAK_IMG failed:%s", str15);
            }
            if (jZ42 <= 0) {
                return i17;
            }
            if (g0.U0.f()) {
                i8Var2 = i8Var;
            } else {
                i8Var2 = i8Var;
                i8Var2.m1(pString.value);
            }
            ((t30.b) ((s0) n0.c(s0.class))).cb(i8Var2, pInt.value, pInt2.value);
            if (j17 > 0) {
                e0 e0VarI2 = pg1.k.g().h().f().i2(Long.valueOf(jZ42));
                e0VarI2.r(j17);
                pg1.k.g().h().f().a7(Long.valueOf(jZ42), e0VarI2);
            }
        } else {
            i16 = i18;
            String str16 = e0Var.f66882g;
            if (!g0.U0.f()) {
                if (str16 == null || !str16.startsWith("THUMBNAIL_DIRPATH://")) {
                    i8Var.m1("THUMBNAIL://" + e0Var.f66876a);
                } else {
                    i8Var.m1(str16);
                }
            }
        }
        pg1.o.c(i8Var);
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x04ed A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x04ee  */
    @Override // mg1.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int b(wq4.gc r29, boolean r30, com.tencent.mm.storage.i8 r31, java.lang.String r32, java.util.LinkedList r33, java.util.HashMap r34, boolean r35, long r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mg1.h.b(wq4.gc, boolean, com.tencent.mm.storage.i8, java.lang.String, java.util.LinkedList, java.util.HashMap, boolean, long):int");
    }
}
