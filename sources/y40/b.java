package y40;

import bv4.n0;
import bv4.w;
import com.tencent.mm.feature.emoji.api.s5;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.feature.emoji.q0;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import d30.c0;
import ht.o0;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import jt.c1;
import kotlin.jvm.internal.o;
import nt1.z;
import p53.t0;
import qr.s0;
import qt1.s;
import qt1.u;
import sn0.g0;
import v55.n;
import v55.p;
import v55.q;
import wk5.i0;

@cv4.b
/* loaded from: classes7.dex */
public final class b extends w implements t0 {

    /* renamed from: d */
    public final CopyOnWriteArraySet f429458d = new CopyOnWriteArraySet();

    public static void da(b bVar, v55.w wVar, g73.f fVar, i8 i8Var, p pVar, String str, String str2, boolean z16, int i16, Object obj) {
        v55.m mVarB;
        v55.w wVar2 = (i16 & 1) != 0 ? null : wVar;
        g73.f fVar2 = (i16 & 2) != 0 ? null : fVar;
        i8 i8Var2 = (i16 & 4) != 0 ? null : i8Var;
        p pVar2 = (i16 & 8) != 0 ? null : pVar;
        bVar.getClass();
        if (wVar2 == v55.w.f378982g || wVar2 == v55.w.f378990r) {
            return;
        }
        if (i8Var2 != null) {
            mVarB = n.a(i8Var2);
        } else if (fVar2 != null) {
            mVarB = n.b(fVar2);
        } else if (pVar2 == null || (mVarB = pVar2.f378955f) == null) {
            mVarB = v55.m.f378943p;
        }
        if ((((t30.b) ((s0) n0.c(s0.class))).hb(mVarB) || ((gb0.c) ((dp4.m) n0.c(dp4.m.class))).Fa()) && z16 && o.b(str2, str)) {
            if (fVar2 == null && i8Var2 == null) {
                return;
            }
            m2.e("MicroMsg.C2CFileFeatureService", "file is same with oldPath: " + str, null);
            ((rd5.t0) rd5.t0.f344539d).h(new a(g0.U0.p(new Throwable()), bVar, i8Var2, fVar2, pVar2, str), "msg_c2c_error_report");
        }
    }

    public String Ba(i8 i8Var, v55.w wVar, String str, String str2, String str3) {
        return Ca(i8Var, wVar, str, str2, str3, true, false);
    }

    public String Ca(i8 i8Var, v55.w wVar, String str, String str2, String str3, boolean z16, boolean z17) {
        String strIa;
        String strKa = Ka(str, str2, str3, z16);
        if (wVar == v55.w.f378985m && !i0.l(strKa, "hd", false)) {
            strKa = strKa.concat("hd");
        } else if ((wVar == v55.w.f378986n || wVar == v55.w.f378987o) && !i0.l(strKa, "_hevc", false)) {
            strKa = ((z) ((u) n0.c(u.class))).fa(strKa);
            o.f(strKa, "getHevcPath(...)");
        } else if ((wVar == v55.w.f378988p || wVar == v55.w.f378989q) && !i0.l(strKa, "_lp", false)) {
            strKa = strKa.concat("_lp");
        }
        String str4 = strKa;
        String str5 = (wVar == null || (strIa = ((t30.b) ((s0) n0.c(s0.class))).Ia(wVar, i8Var, str4, z17, z16)) == null) ? str4 : strIa;
        StringBuilder sb6 = new StringBuilder("[f1]getFullPath, businessType: ");
        sb6.append(i8Var != null ? n.a(i8Var) : null);
        sb6.append(", resType: ");
        sb6.append(wVar);
        sb6.append(", oldPath: ");
        sb6.append(str4);
        sb6.append(", newPath: ");
        sb6.append(str5);
        sb6.append(", talker: ");
        sb6.append(i8Var != null ? i8Var.V0() : null);
        sb6.append(", msgType: ");
        sb6.append(i8Var != null ? Integer.valueOf(i8Var.getType()) : null);
        sb6.append(", msgId: ");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append(", msgSvrId: ");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.P0()) : null);
        sb6.append(", resType: ");
        sb6.append(wVar);
        sb6.append(", name: ");
        sb6.append(str);
        sb6.append(", prefix: ");
        sb6.append(str2);
        sb6.append(", ext: ");
        sb6.append(str3);
        sb6.append(", forWrite: ");
        sb6.append(z17);
        sb6.append(", mkDir: ");
        sb6.append(z16);
        aa(sb6.toString(), z17);
        da(this, wVar, null, i8Var, null, str5, str4, z17, 10, null);
        return str5;
    }

    public String Db(p pVar, String str, boolean z16, boolean z17) {
        PString pString = new PString();
        String strAa = ((o0) ((c1) n0.c(c1.class))).aa(pVar, str, null, z16, z17, pString);
        StringBuilder sb6 = new StringBuilder("[f10]getVoiceFullPath, businessType: ");
        sb6.append(pVar != null ? pVar.f378955f : null);
        sb6.append(", resType: ");
        sb6.append(pVar != null ? pVar.f378956g : null);
        sb6.append(", newVoicePath: ");
        sb6.append(strAa);
        sb6.append(", oldVoicePath: ");
        sb6.append(pString.value);
        sb6.append(", talker: ");
        sb6.append(pVar != null ? pVar.f378950a : null);
        sb6.append(", msgId: ");
        sb6.append(pVar != null ? Long.valueOf(pVar.f378951b) : null);
        sb6.append(", msgSvrId: ");
        sb6.append(pVar != null ? Long.valueOf(pVar.f378952c) : null);
        sb6.append(", forWrite: ");
        sb6.append(z16);
        aa(sb6.toString(), z17);
        o.d(strAa);
        da(this, null, null, null, pVar, strAa, pString.value, z16, 7, null);
        return strAa;
    }

    public String Fa(i8 i8Var, v55.w wVar, String str, String str2, boolean z16) {
        String strIa;
        if (str2 == null) {
            str2 = Ia(str);
        }
        if (wVar == v55.w.f378985m && !i0.l(str2, "hd", false)) {
            str2 = str2.concat("hd");
        } else if ((wVar == v55.w.f378986n || wVar == v55.w.f378987o) && !i0.l(str2, "_hevc", false)) {
            str2 = ((z) ((u) n0.c(u.class))).fa(str2);
            o.f(str2, "getHevcPath(...)");
        } else if ((wVar == v55.w.f378988p || wVar == v55.w.f378989q) && !i0.l(str2, "_lp", false)) {
            str2 = str2.concat("_lp");
        }
        String str3 = str2;
        if (wVar == null || (strIa = ((t30.b) ((s0) n0.c(s0.class))).Ia(wVar, i8Var, str3, z16, true)) == null) {
            strIa = str3;
        }
        StringBuilder sb6 = new StringBuilder("[f3]getFullPath, businessType: ");
        sb6.append(i8Var != null ? n.a(i8Var) : null);
        sb6.append(", resType: ");
        sb6.append(wVar);
        sb6.append(", oldPath: ");
        sb6.append(str3);
        sb6.append(", newPath: ");
        sb6.append(strIa);
        sb6.append(", talker: ");
        sb6.append(i8Var != null ? i8Var.V0() : null);
        sb6.append(", msgType: ");
        sb6.append(i8Var != null ? Integer.valueOf(i8Var.getType()) : null);
        sb6.append(", msgId: ");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append(", msgSvrId: ");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.P0()) : null);
        sb6.append(", resType: ");
        sb6.append(wVar);
        sb6.append(", name: ");
        sb6.append(str);
        sb6.append(", forWrite: ");
        sb6.append(z16);
        sb6.append(", mkDir: true");
        aa(sb6.toString(), z16);
        da(this, wVar, null, i8Var, null, strIa, str3, z16, 10, null);
        return strIa;
    }

    public final String Ia(String str) {
        String strSubstring = "";
        if (str == null || str.length() == 0) {
            return "";
        }
        String strB = py2.a.b();
        String str2 = "th_";
        if (i0.w(str, "SERVERID://", false)) {
            String strSubstring2 = str.substring(11);
            o.f(strSubstring2, "substring(...)");
            try {
                ((c30.i) ((c0) n0.c(c0.class))).getClass();
                String str3 = c2.ya().J2(Long.parseLong(strSubstring2)).f66880e;
                o.f(str3, "getBigImgPath(...)");
                strSubstring = str3;
            } catch (NumberFormatException e16) {
                m2.e("MicroMsg.C2CFileFeatureService", "read img buf failed: " + e16.getMessage(), null);
                return "";
            }
        } else if (i0.w(str, "THUMBNAIL_DIRPATH://", false)) {
            strSubstring = str.substring(23);
            o.f(strSubstring, "substring(...)");
        } else if (i0.w(str, "THUMBNAIL_APPMSG_DIR://", false)) {
            strSubstring = str.substring(29);
            o.f(strSubstring, "substring(...)");
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            strB = c2.ya().G1();
            str2 = "msgth_";
        }
        String strA = h1.a(py2.a.a(), strB, str2, x8.K0(strSubstring) ? str : strSubstring, "", 1, true);
        o.f(strA, "defGenPathWithOld(...)");
        return strA;
    }

    public final String Ka(String str, String str2, String str3, boolean z16) {
        String str4;
        String str5;
        String strG1;
        String strSubstring = str;
        if (strSubstring == null || str.length() == 0) {
            return "";
        }
        if (i0.w(strSubstring, "SERVERID://", false)) {
            String strSubstring2 = strSubstring.substring(11);
            o.f(strSubstring2, "substring(...)");
            try {
                ((c30.i) ((c0) n0.c(c0.class))).getClass();
                str4 = c2.ya().J2(Long.parseLong(strSubstring2)).f66880e;
                o.f(str4, "getBigImgPath(...)");
            } catch (NumberFormatException e16) {
                m2.e("MicroMsg.C2CFileFeatureService", "read img buf failed: " + e16.getMessage(), null);
                return "";
            }
        } else {
            str4 = "";
        }
        String strB = py2.a.b();
        if (i0.w(strSubstring, "THUMBNAIL_DIRPATH://", false)) {
            strSubstring = strSubstring.substring(23);
            o.f(strSubstring, "substring(...)");
            str5 = "th_";
        } else if (i0.w(strSubstring, "THUMBNAIL_APPMSG_DIR://", false)) {
            strSubstring = strSubstring.substring(29);
            o.f(strSubstring, "substring(...)");
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            strB = c2.ya().G1();
            str5 = "msgth_";
        } else {
            str5 = str2;
        }
        if (str5 == null || !o.b(str5, "msgth_")) {
            strG1 = strB;
        } else {
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            strG1 = c2.ya().G1();
        }
        String strA = h1.a(py2.a.a(), strG1, str5, x8.K0(str4) ? strSubstring : str4, str3, 1, z16);
        return strA == null ? "" : strA;
    }

    public String Ma(p pVar, String str, String str2, boolean z16, boolean z17) {
        p c2CFileDescriptor = pVar;
        o.g(c2CFileDescriptor, "c2CFileDescriptor");
        String str3 = c2CFileDescriptor.f378954e;
        if ((str3 == null || str3.length() == 0) && (!z17 || !g0.U0.f())) {
            v55.w wVar = v55.w.f378983h;
            long j16 = c2CFileDescriptor.f378951b;
            String str4 = c2CFileDescriptor.f378950a;
            v55.w wVar2 = c2CFileDescriptor.f378956g;
            if (wVar2 == wVar || wVar2 == v55.w.f378986n || wVar2 == v55.w.f378982g) {
                i8 i8VarK = g0.U0.k(str4, j16);
                ((c30.i) ((c0) n0.c(c0.class))).getClass();
                e0 e0VarV2 = c2.ya().v2(i8VarK);
                String str5 = e0VarV2 != null ? e0VarV2.f66880e : null;
                if (str5 == null) {
                    str5 = "";
                }
                if (wVar2 == v55.w.f378982g) {
                    if (e0VarV2 != null && e0VarV2.j()) {
                        ((c30.i) ((c0) n0.c(c0.class))).getClass();
                        e0 e0VarI2 = c2.ya().i2(Long.valueOf(e0VarV2.f66894s));
                        if (e0VarI2.f66876a == e0VarV2.f66894s) {
                            str5 = e0VarI2.f66880e;
                            o.f(str5, "getBigImgPath(...)");
                        }
                    }
                }
                c2CFileDescriptor = p.f378948i.e(c2CFileDescriptor.f378950a, c2CFileDescriptor.f378951b, c2CFileDescriptor.f378952c, c2CFileDescriptor.f378953d, str5, c2CFileDescriptor.f378955f, c2CFileDescriptor.f378956g);
            } else {
                i8 i8VarK2 = g0.U0.k(str4, j16);
                z7 z7VarA = z7.a(q.c(c2CFileDescriptor, i8VarK2 != null ? i8VarK2.I0() : null, false, 2, null));
                String str6 = z7VarA.f199965f;
                if (str6 != null) {
                    String strK = e8.k(str6, false, false);
                    if (!str6.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                String strSubstring = z7VarA.f199965f;
                int iLastIndexOf = strSubstring.lastIndexOf("/");
                if (iLastIndexOf >= 0) {
                    strSubstring = strSubstring.substring(iLastIndexOf + 1);
                }
                o.f(strSubstring, "getName(...)");
                c2CFileDescriptor = p.f378948i.e(c2CFileDescriptor.f378950a, c2CFileDescriptor.f378951b, c2CFileDescriptor.f378952c, c2CFileDescriptor.f378953d, strSubstring, c2CFileDescriptor.f378955f, c2CFileDescriptor.f378956g);
            }
        }
        p pVar2 = c2CFileDescriptor;
        String strKa = Ka(pVar2.f378954e, str, str2, z16);
        v55.w wVar3 = v55.w.f378985m;
        v55.w wVar4 = pVar2.f378956g;
        if (wVar4 == wVar3 && !i0.l(strKa, "hd", false)) {
            strKa = strKa.concat("hd");
        } else if ((wVar4 == v55.w.f378986n || wVar4 == v55.w.f378987o) && !i0.l(strKa, "_hevc", false)) {
            strKa = ((z) ((u) n0.c(u.class))).fa(strKa);
            o.f(strKa, "getHevcPath(...)");
        } else if ((wVar4 == v55.w.f378988p || wVar4 == v55.w.f378989q) && !i0.l(strKa, "_lp", false)) {
            strKa = strKa.concat("_lp");
        }
        String str7 = strKa;
        String strFa = ((t30.b) ((s0) n0.c(s0.class))).Fa(pVar2, str7, z17, z16);
        String str8 = strFa == null ? str7 : strFa;
        aa("[f14]getFullPath, businessType: " + pVar2.f378955f + ", resType: " + wVar4 + ", oldPath: " + str7 + ", newPath: " + str8 + ", talker: " + pVar2.f378950a + ", msgId: " + pVar2.f378951b + ", msgSvrId: " + pVar2.f378952c + ", name: " + pVar2.f378954e + ", prefix: " + str + ", ext: " + str2 + ", forWrite: " + z17 + ", mkDir: " + z16, z17);
        da(this, pVar2.f378956g, null, null, pVar2, str8, str7, z17, 6, null);
        return str8;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String Na(g73.f r17, v55.w r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y40.b.Na(g73.f, v55.w, java.lang.String, java.lang.String, java.lang.String, boolean, boolean):java.lang.String");
    }

    public String Pa(i8 i8Var, String str, boolean z16) {
        String str2;
        String strSa = Sa(str, z16);
        s0 s0Var = (s0) n0.c(s0.class);
        v55.w wVar = v55.w.f378984i;
        String strIa = ((t30.b) s0Var).Ia(wVar, i8Var, strSa, false, z16);
        if (strIa != null) {
            str2 = strIa;
        } else if (strSa == null) {
            strIa = "";
            str2 = strIa;
        } else {
            str2 = strSa;
        }
        StringBuilder sb6 = new StringBuilder("[f6]getFullThumbPath, businessType: ");
        sb6.append(i8Var != null ? n.a(i8Var) : null);
        sb6.append(", resType: ");
        sb6.append(wVar);
        sb6.append(", oldPath: ");
        sb6.append(strSa);
        sb6.append(", newPath: ");
        sb6.append(str2);
        sb6.append(", talker: ");
        sb6.append(i8Var != null ? i8Var.V0() : null);
        sb6.append(", msgType: ");
        sb6.append(i8Var != null ? Integer.valueOf(i8Var.getType()) : null);
        sb6.append(", msgId: ");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append(", msgSvrId: ");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.P0()) : null);
        sb6.append(", uri: ");
        sb6.append(str);
        sb6.append(", forWrite: false, mkDir: ");
        sb6.append(z16);
        da(this, null, null, i8Var, null, str2, strSa, false, 11, null);
        return str2;
    }

    public String Ra(g73.f fVar, String str, boolean z16, boolean z17) {
        String str2;
        String strSa = Sa(str, z16);
        s0 s0Var = (s0) n0.c(s0.class);
        v55.w wVar = v55.w.f378984i;
        t30.b bVar = (t30.b) s0Var;
        bVar.getClass();
        String strFa = bVar.Fa(p.f378948i.c(fVar, wVar), strSa, z17, z16);
        if (strFa != null) {
            str2 = strFa;
        } else if (strSa == null) {
            strFa = "";
            str2 = strFa;
        } else {
            str2 = strSa;
        }
        StringBuilder sb6 = new StringBuilder("[f7]getFullThumbPath, businessType: ");
        sb6.append(fVar != null ? n.b(fVar) : null);
        sb6.append(", resType: ");
        sb6.append(wVar);
        sb6.append(", oldPath: ");
        sb6.append(strSa);
        sb6.append(", newPath: ");
        sb6.append(str2);
        sb6.append(", talker: ");
        sb6.append(fVar != null ? fVar.getString(fVar.f236587d + 3) : null);
        sb6.append(", msgType: ");
        sb6.append(fVar != null ? Integer.valueOf(fVar.getInteger(fVar.f236587d + 4)) : null);
        sb6.append(", msgId: ");
        sb6.append(fVar != null ? Long.valueOf(fVar.getLong(fVar.f236587d + 0)) : null);
        sb6.append(", msgSvrId: ");
        sb6.append(fVar != null ? Long.valueOf(fVar.getLong(fVar.f236587d + 1)) : null);
        sb6.append(", uri: ");
        sb6.append(str);
        sb6.append(", forWrite: ");
        sb6.append(z17);
        sb6.append(", mkDir: ");
        sb6.append(z16);
        aa(sb6.toString(), z17);
        da(this, null, fVar, null, null, str2, strSa, z17, 13, null);
        return str2;
    }

    public final String Sa(String str, boolean z16) {
        if (str == null || str.length() == 0) {
            return null;
        }
        int length = str.length() - 1;
        int i16 = 0;
        boolean z17 = false;
        while (i16 <= length) {
            boolean z18 = o.i(str.charAt(!z17 ? i16 : length), 32) <= 0;
            if (z17) {
                if (!z18) {
                    break;
                }
                length--;
            } else if (z18) {
                i16++;
            } else {
                z17 = true;
            }
        }
        String string = str.subSequence(i16, length + 1).toString();
        if (i0.x(string, "THUMBNAIL://", false, 2, null)) {
            String strSubstring = string.substring(12);
            o.f(strSubstring, "substring(...)");
            try {
                ((c30.i) ((c0) n0.c(c0.class))).getClass();
                string = c2.ya().i2(Long.valueOf(Long.parseLong(strSubstring))).f66882g;
            } catch (NumberFormatException e16) {
                m2.e("MicroMsg.C2CFileFeatureService", "read img buf failed: " + e16.getMessage(), null);
                return null;
            }
        } else if (i0.w(string, "THUMBNAIL_DIRPATH://", false)) {
            string = string.substring(20);
            o.f(string, "substring(...)");
            if (i0.w(string, "th_", false)) {
                String strSubstring2 = string.substring(3);
                o.f(strSubstring2, "substring(...)");
                return Ka(strSubstring2, "th_", "", z16);
            }
        }
        return Ka(string, "", "", z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String Ta(v55.p r25, java.lang.String r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y40.b.Ta(v55.p, java.lang.String, java.lang.String):java.lang.String");
    }

    public final void aa(String str, boolean z16) {
        if (z16) {
            m2.j("MicroMsg.C2CFileFeatureService", str, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String cb(com.tencent.mm.storage.i8 r16, v55.w r17, java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y40.b.cb(com.tencent.mm.storage.i8, v55.w, java.lang.String, boolean):java.lang.String");
    }

    public void fa(i8 msgInfo) {
        String str;
        o.g(msgInfo, "msgInfo");
        ((t30.b) ((s0) n0.c(s0.class))).getClass();
        ((c30.i) ((c0) n0.c(c0.class))).getClass();
        e0 e0VarV2 = c2.ya().v2(msgInfo);
        boolean z16 = true;
        if (e0VarV2 == null || e0VarV2.f66876a <= 0) {
            str = "";
        } else {
            str = e0VarV2.f66880e;
            if (e0VarV2.j()) {
                ((c30.i) ((c0) n0.c(c0.class))).getClass();
                e0 e0VarI2 = c2.ya().i2(Long.valueOf(e0VarV2.f66894s));
                if (e0VarI2.f66876a == e0VarV2.f66894s) {
                    str = e0VarI2.f66881f;
                }
            }
        }
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        v55.o oVar = p.f378948i;
        v55.m mVar = v55.m.f378936f;
        v55.w wVar = v55.w.f378983h;
        String strE = q.e(oVar.e("", 0L, 0L, 0L, str, mVar, wVar), null, false, 3, null);
        String strE2 = q.e(oVar.b(msgInfo, wVar, str), null, false, 3, null);
        if (!o.b(strE, strE2) && w6.k(strE) && w6.k(strE2)) {
            m2.j("MicroMsg.C2CImgPathFeatureService", "found same with oldMidPath: " + strE + ", delete c2cMidPath: " + strE2, null);
            w6.h(strE2);
        }
    }

    public void ga(i8 msgInfo) {
        o.g(msgInfo, "msgInfo");
        gb0.c cVar = (gb0.c) ((dp4.m) n0.c(dp4.m.class));
        cVar.getClass();
        v55.w wVar = v55.w.f378984i;
        String strBa = cVar.Ba(wVar, msgInfo.I0());
        v55.o oVar = p.f378948i;
        String strE = q.e(oVar.b(msgInfo, wVar, msgInfo.I0()), null, false, 3, null);
        if (!o.b(strBa, strE) && w6.k(strBa) && w6.k(strE)) {
            m2.j("MicroMsg.C2CVideoPathFeatureService", "found same with oldThumbPath: " + strBa + ", delete c2cThumbPath: " + strE, null);
            w6.h(strE);
        }
        v55.w wVar2 = v55.w.f378991s;
        String strBa2 = cVar.Ba(wVar2, msgInfo.I0());
        String strE2 = q.e(oVar.b(msgInfo, wVar2, msgInfo.I0()), null, false, 3, null);
        if (!o.b(strBa2, strE2) && w6.k(strBa2) && w6.k(strE2)) {
            m2.j("MicroMsg.C2CVideoPathFeatureService", "found same with oldVideoPath: " + strBa2 + ", delete c2cVideoPath: " + strE2, null);
            w6.h(strE2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String hb(v55.p r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y40.b.hb(v55.p, boolean):java.lang.String");
    }

    public String lb(i8 i8Var, String str, boolean z16) {
        return hb(p.f378948i.b(i8Var, v55.w.f378992t, str), z16);
    }

    public String ma(p c2CFileDescriptor) {
        o.g(c2CFileDescriptor, "c2CFileDescriptor");
        z5 z5Var = (z5) n0.c(z5.class);
        ((b0) ((s5) n0.c(s5.class))).getClass();
        nt1.b0.a();
        String str = c2CFileDescriptor.f378954e;
        if (str == null) {
            str = "";
        }
        ((q0) z5Var).getClass();
        ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).getClass();
        String strP = EmojiLogic.p(ru1.m.g(), "", str);
        return strP == null ? "" : strP;
    }

    public String ob(i8 i8Var, String str, String str2, boolean z16) {
        PString pString = new PString();
        c1 c1Var = (c1) n0.c(c1.class);
        v55.o oVar = p.f378948i;
        v55.w wVar = v55.w.f378993u;
        String strAa = ((o0) c1Var).aa(oVar.a(i8Var, wVar), str, str2, true, z16, pString);
        StringBuilder sb6 = new StringBuilder("[f12]getVoiceFullPath, businessType: ");
        sb6.append(i8Var != null ? n.a(i8Var) : null);
        sb6.append(", resType: ");
        sb6.append(wVar);
        sb6.append(", newVoicePath: ");
        sb6.append(strAa);
        sb6.append(", oldVoicePath: ");
        sb6.append(pString.value);
        sb6.append(", talker: ");
        sb6.append(i8Var != null ? i8Var.V0() : null);
        sb6.append(", msgType: ");
        sb6.append(i8Var != null ? Integer.valueOf(i8Var.getType()) : null);
        sb6.append(", msgId: ");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append(", msgSvrId: ");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.P0()) : null);
        sb6.append(", forWrite: ");
        sb6.append(z16);
        aa(sb6.toString(), z16);
        o.d(strAa);
        da(this, null, null, i8Var, null, strAa, pString.value, z16, 11, null);
        return strAa;
    }

    public String sa(p pVar) {
        if (pVar == null) {
            return "";
        }
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) n0.c(ds.q0.class))).aa()).R0(pVar.f378951b, pVar.f378950a);
        String str = dVarR0 != null ? dVarR0.field_fileFullPath : null;
        return str == null ? "" : str;
    }

    public String sb(i8 i8Var, String str, boolean z16) {
        PString pString = new PString();
        c1 c1Var = (c1) n0.c(c1.class);
        v55.o oVar = p.f378948i;
        v55.w wVar = v55.w.f378993u;
        String strAa = ((o0) c1Var).aa(oVar.a(i8Var, wVar), str, null, z16, z16, pString);
        StringBuilder sb6 = new StringBuilder("[f11]getVoiceFullPath, businessType: ");
        sb6.append(i8Var != null ? n.a(i8Var) : null);
        sb6.append(", resType: ");
        sb6.append(wVar);
        sb6.append(", newVoicePath: ");
        sb6.append(strAa);
        sb6.append(", oldVoicePath: ");
        sb6.append(pString.value);
        sb6.append(", talker: ");
        sb6.append(i8Var != null ? i8Var.V0() : null);
        sb6.append(", msgType: ");
        sb6.append(i8Var != null ? Integer.valueOf(i8Var.getType()) : null);
        sb6.append(", msgId: ");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append(", msgSvrId: ");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.P0()) : null);
        sb6.append(", forWrite: ");
        sb6.append(z16);
        aa(sb6.toString(), z16);
        o.d(strAa);
        da(this, null, null, i8Var, null, strAa, pString.value, z16, 11, null);
        return strAa;
    }

    public String vb(p pVar, String str, boolean z16) {
        PString pString = new PString();
        String strAa = ((o0) ((c1) n0.c(c1.class))).aa(pVar, str, null, z16, z16, pString);
        StringBuilder sb6 = new StringBuilder("[f9]getVoiceFullPath, businessType: ");
        sb6.append(pVar != null ? pVar.f378955f : null);
        sb6.append(", resType: ");
        sb6.append(pVar != null ? pVar.f378956g : null);
        sb6.append(", newVoicePath: ");
        sb6.append(strAa);
        sb6.append(", oldVoicePath: ");
        sb6.append(pString.value);
        sb6.append(", talker: ");
        sb6.append(pVar != null ? pVar.f378950a : null);
        sb6.append(", msgId: ");
        sb6.append(pVar != null ? Long.valueOf(pVar.f378951b) : null);
        sb6.append(", msgSvrId: ");
        sb6.append(pVar != null ? Long.valueOf(pVar.f378952c) : null);
        sb6.append(", forWrite: ");
        sb6.append(z16);
        aa(sb6.toString(), z16);
        o.d(strAa);
        da(this, null, null, null, pVar, strAa, pString.value, z16, 7, null);
        return strAa;
    }

    public String ya(i8 i8Var, v55.w wVar, String str) {
        String strIa;
        String strIa2 = Ia(str);
        if (wVar == v55.w.f378985m && !i0.l(strIa2, "hd", false)) {
            strIa2 = strIa2.concat("hd");
        } else if ((wVar == v55.w.f378986n || wVar == v55.w.f378987o) && !i0.l(strIa2, "_hevc", false)) {
            strIa2 = ((z) ((u) n0.c(u.class))).fa(strIa2);
            o.f(strIa2, "getHevcPath(...)");
        } else if ((wVar == v55.w.f378988p || wVar == v55.w.f378989q) && !i0.l(strIa2, "_lp", false)) {
            strIa2 = strIa2.concat("_lp");
        }
        String str2 = strIa2;
        if (wVar == null || (strIa = ((t30.b) ((s0) n0.c(s0.class))).Ia(wVar, i8Var, str2, false, true)) == null) {
            strIa = str2;
        }
        Objects.toString(i8Var != null ? n.a(i8Var) : null);
        Objects.toString(wVar);
        Objects.toString(wVar);
        da(this, wVar, null, i8Var, null, strIa, str2, false, 10, null);
        return strIa;
    }
}
