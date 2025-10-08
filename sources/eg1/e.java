package eg1;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.modelimage.f0;
import com.tencent.mm.modelimage.o0;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.t2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import d30.d0;
import dg1.i;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.Map;
import nt1.z;
import p53.t0;
import qr.s0;
import qt1.u;
import rj.k;
import sn0.g0;
import v55.t;
import v55.w;
import wq4.gc;
import wq4.ph5;
import zf1.l;

/* loaded from: classes7.dex */
public class e implements i {
    @Override // dg1.i
    public boolean a(gc gcVar, i8 i8Var) throws NoSuchAlgorithmException {
        boolean z16;
        e0 e0VarN2;
        boolean z17 = false;
        if (i8Var.C2()) {
            m2.j("MicroMsg.FastBackupItemImg", "complementMediaFile, msg.isClean", null);
            return false;
        }
        String str = gcVar.f399771h.f406577d;
        boolean z18 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        Map mapC = da.c(str, "msg", null);
        if (mapC != null) {
            z16 = x8.U((String) mapC.get(".msg.img.$hdlength"), 0L) > 0;
            Iterator it = gcVar.f399778r.iterator();
            while (it.hasNext()) {
                if (((ph5) it.next()).f407379d == 3) {
                    z16 = true;
                }
            }
        } else {
            z16 = false;
        }
        o0 o0VarF = ig1.f.f().e().f();
        if (i8Var.J0() == 1) {
            e0VarN2 = i8Var.getMsgId() != 0 ? o0VarF.D2(i8Var.V0(), i8Var.getMsgId()) : null;
            if (e0VarN2 == null || e0VarN2.f66876a == 0) {
                e0VarN2 = o0VarF.N2(i8Var.V0(), i8Var.P0());
            }
        } else {
            e0VarN2 = o0VarF.N2(i8Var.V0(), i8Var.P0());
        }
        ((c30.i) ((d0) n0.c(d0.class))).getClass();
        e0 e0VarD = f0.d(e0VarN2);
        if (!e0VarN2.k()) {
            m2.j("MicroMsg.FastBackupItemImg", " complementMediaFile img == null", null);
            return false;
        }
        if (w6.l(((y40.b) ((t0) n0.c(t0.class))).Pa(i8Var, e0VarN2.f66882g, true)) == 0) {
            byte[] bArrZ = l.z(gcVar, 1);
            PString pString = new PString();
            PInt pInt = new PInt();
            PInt pInt2 = new PInt();
            o0VarF.v1(i8Var, gcVar.f399782v, bArrZ, pString, pInt, pInt2);
            m2.j("MicroMsg.FastBackupItemImg", "genThumb, pThumbWidth = " + pInt + ", pThumbHeight = " + pInt2, null);
            z17 = true;
        }
        String strCa = ((y40.b) ((t0) n0.c(t0.class))).Ca(i8Var, t.f378974a.d(e0VarN2.l()), e0VarN2.f66880e, "", "", true, false);
        if (w6.l(strCa) != 0) {
            return z17;
        }
        if (z16 && e0VarN2.j() && e0VarD.k()) {
            m2.j("MicroMsg.FastBackupItemImg", "writeItem, BACKUPITEM_IMAGE_HD", null);
            l.F(gcVar, 3, strCa);
        } else {
            m2.j("MicroMsg.FastBackupItemImg", "writeItem, BACKUPITEM_IMAGE", null);
            l.F(gcVar, 2, strCa);
        }
        ((at1.a) ((mx.e) n0.c(mx.e.class))).Ia(strCa, i8Var.getType(), null, null);
        return true;
    }

    @Override // dg1.i
    public int b(String str, gc gcVar, i8 i8Var, dg1.a aVar) throws Throwable {
        e0 e0VarN2;
        boolean z16;
        long j16;
        byte[] bArr;
        String str2;
        String str3;
        String str4;
        String str5;
        i8 i8Var2;
        String str6;
        int i16;
        boolean z17;
        boolean zF;
        String str7;
        if (gcVar == null || gcVar.f399771h == null) {
            m2.e("MicroMsg.FastBackupItemImg", "recover bakitem/Content is null", null);
            return 0;
        }
        StringBuilder sb6 = new StringBuilder();
        String str8 = gcVar.f399771h.f406577d;
        boolean z18 = x8.f182599a;
        if (str8 == null) {
            str8 = "";
        }
        i8Var.g1(str8);
        o0 o0VarF = ig1.f.f().e().f();
        if (i8Var.J0() == 1) {
            e0VarN2 = i8Var.getMsgId() != 0 ? o0VarF.D2(i8Var.V0(), i8Var.getMsgId()) : null;
            if (e0VarN2 == null || e0VarN2.f66876a == 0) {
                e0VarN2 = o0VarF.N2(i8Var.V0(), i8Var.P0());
            }
        } else {
            e0VarN2 = o0VarF.N2(i8Var.V0(), i8Var.P0());
        }
        e0 e0Var = e0VarN2;
        Map mapC = da.c(str8, "msg", null);
        if (mapC != null) {
            long jU = x8.U((String) mapC.get(".msg.img.$hdlength"), 0L);
            boolean z19 = jU > 0;
            Iterator it = gcVar.f399778r.iterator();
            while (it.hasNext()) {
                if (((ph5) it.next()).f407379d == 3) {
                    z19 = true;
                }
            }
            j16 = jU;
            z16 = z19;
        } else {
            z16 = false;
            j16 = 0;
        }
        String strX = l.x(gcVar, 3, null);
        if (strX == null) {
            strX = "";
        }
        if (gcVar.f399781u == 3 && gcVar.f399779s != null) {
            l.b(l.o(strX), strX, gcVar.f399779s.f405660f.f181696a);
        }
        String strX2 = l.x(gcVar, 2, null);
        if (strX2 == null) {
            strX2 = "";
        }
        if (gcVar.f399781u == 2 && gcVar.f399779s != null) {
            l.b(l.o(strX2), strX2, gcVar.f399779s.f405660f.f181696a);
        }
        if (x8.K0(strX2)) {
            strX2 = strX;
        }
        byte[] bArrZ = l.z(gcVar, 1);
        if (bArrZ == null) {
            String str9 = l.o(strX2) + strX2;
            String strG = k.g(("" + System.currentTimeMillis() + " ").getBytes());
            String strO = l.o(strG);
            String str10 = strO + strG;
            z7 z7VarA = z7.a(strO);
            String str11 = z7VarA.f199965f;
            if (str11 != null) {
                String strK = e8.k(str11, false, false);
                if (!str11.equals(strK)) {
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
            int iD = t2.d(str10);
            if (iD > 0) {
                if (!t2.b(str9, Bitmap.CompressFormat.JPEG, 90, str10, iD)) {
                    m2.e("MicroMsg.FastBackupItemImg", "createLongPictureThumbNail failed", null);
                    return -1;
                }
            } else if (!x.s(str9, 120, 120, Bitmap.CompressFormat.JPEG, 90, str10)) {
                m2.e("MicroMsg.FastBackupItemImg", "createThumbNail failed", null);
                return -1;
            }
            byte[] bArrO = w6.O(str10, 0, -1);
            if (bArrO == null) {
                m2.e("MicroMsg.FastBackupItemImg", "img buf is null", null);
                return -1;
            }
            bArr = bArrO;
        } else {
            m2.j("MicroMsg.FastBackupItemImg", "getThumbBuf len:%d", Integer.valueOf(bArrZ.length));
            bArr = bArrZ;
        }
        if (!dg1.c.f211100b) {
            str2 = strX;
            str3 = strX2;
        } else if (z16) {
            boolean zEquals = strX.equals(strX2);
            String str12 = o0.e1() + ResourcesUtils.JPG;
            if (zEquals) {
                str7 = str12;
            } else {
                str7 = o0.e1() + ResourcesUtils.JPG;
            }
            str3 = str7;
            str2 = str12;
        } else {
            strX2 = o0.e1() + ResourcesUtils.JPG;
            str2 = strX;
            str3 = strX2;
        }
        byte[] bArr2 = bArr;
        String strCa = ((y40.b) ((t0) n0.c(t0.class))).Ca(i8Var, w.f378982g, str2, "", "", true, true);
        String strCa2 = ((y40.b) ((t0) n0.c(t0.class))).Ca(i8Var, w.f378983h, str3, "", "", true, true);
        if (e0Var.f66876a == 0) {
            int iY = l.y(gcVar, 2);
            if (z16) {
                i16 = 3;
                aVar.f211086d = l.y(gcVar, 3);
                aVar.f211085c = str2;
                if (str2.equals(str3)) {
                    str6 = strCa;
                    zF = l.G(gcVar, 3, str6);
                } else {
                    str6 = strCa;
                    zF = l.F(gcVar, 3, str6);
                }
                if (zF) {
                    z17 = true;
                    i8Var2 = i8Var;
                    sb6.append(o0VarF.p3(i8Var2, str6, true));
                    sb6.append(";");
                    dg1.c.a(i8Var.P0(), sb6.toString());
                } else {
                    if (iY == j16) {
                        if (str2.equals(str3) ? l.G(gcVar, 3, strCa2) : l.F(gcVar, 3, strCa2)) {
                            m2.j("MicroMsg.FastBackupItemImg", "writeItem, try take img for hd img success:%s", strCa2);
                            z17 = false;
                            i8Var2 = i8Var;
                            sb6.append(o0VarF.p3(i8Var2, str6, true));
                            sb6.append(";");
                            dg1.c.a(i8Var.P0(), sb6.toString());
                        } else {
                            m2.e("MicroMsg.FastBackupItemImg", "writeItem, try take img for hd img failed:%s", strCa2);
                        }
                    } else {
                        m2.e("MicroMsg.FastBackupItemImg", "writeItem BACKUPITEM_IMAGE_HD failed:%s", str6);
                    }
                    z17 = true;
                    i8Var2 = i8Var;
                    sb6.append(o0VarF.p3(i8Var2, str6, true));
                    sb6.append(";");
                    dg1.c.a(i8Var.P0(), sb6.toString());
                }
            } else {
                i8Var2 = i8Var;
                str6 = strCa;
                i16 = 3;
                z17 = true;
            }
            if (iY <= 0) {
                iY = l.y(gcVar, i16);
            }
            aVar.f211084b = iY;
            aVar.f211083a = str3;
            PString pString = new PString();
            PInt pInt = new PInt();
            PInt pInt2 = new PInt();
            i8 i8Var3 = i8Var2;
            str5 = str6;
            o0VarF.v1(i8Var, gcVar.f399782v, bArr2, pString, pInt, pInt2);
            sb6.append(o0VarF.p3(i8Var3, pString.value, true));
            sb6.append(";");
            dg1.c.a(i8Var.P0(), sb6.toString());
            if (!g0.U0.f()) {
                i8Var3.m1(pString.value);
            }
            ((t30.b) ((s0) n0.c(s0.class))).cb(i8Var3, pInt.value, pInt2.value);
            m2.j("MicroMsg.FastBackupItemImg", "needAddImg = " + z17, null);
            str4 = strCa2;
            if (z17) {
                if (l.F(gcVar, 2, str4)) {
                    sb6.append(o0VarF.p3(i8Var3, pString.value, true));
                    sb6.append(";");
                    dg1.c.a(i8Var.P0(), sb6.toString());
                } else {
                    m2.e("MicroMsg.FastBackupItemImg", "writeItem BACKUPITEM_IMAGE failed:%s", str5);
                }
            }
        } else {
            str4 = strCa2;
            str5 = strCa;
            String str13 = e0Var.f66882g;
            if (!g0.U0.f()) {
                if (str13 == null || !str13.startsWith("THUMBNAIL_DIRPATH://")) {
                    i8Var.m1("THUMBNAIL://" + e0Var.f66876a);
                } else {
                    i8Var.m1(str13);
                }
            }
        }
        ((at1.a) ((mx.e) n0.c(mx.e.class))).Ia(z16 ? str5 : str4, i8Var.getType(), null, null);
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x04e0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04e1  */
    @Override // dg1.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int c(wq4.gc r31, boolean r32, com.tencent.mm.storage.i8 r33, java.lang.String r34, java.util.LinkedList r35, boolean r36) throws org.xmlpull.v1.XmlPullParserException, java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eg1.e.c(wq4.gc, boolean, com.tencent.mm.storage.i8, java.lang.String, java.util.LinkedList, boolean):int");
    }

    public final String d(String str) {
        if (!y1.g(str)) {
            return str;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        r7 r7Var = q7.f199827a;
        r6 r6VarI0 = vj0.b.i0("MicroMsg.BackupMoveServer");
        if (!r6VarI0.m()) {
            r6VarI0.H();
        }
        r6 r6VarN = r6VarI0.n();
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        r6 r6Var = new r6(r6VarN, strSubstring);
        int iCa = ((z) ((u) n0.c(u.class))).Ca(str, r6Var.o(), 0);
        m2.j("MicroMsg.FastBackupItemImg", "convertFromWxam2Jpg, duration = " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", ret = " + iCa, null);
        return iCa == 0 ? r6Var.o() : str;
    }
}
