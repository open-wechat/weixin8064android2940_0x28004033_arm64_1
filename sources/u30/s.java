package u30;

import android.graphics.Bitmap;
import bv4.w;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.mmdata.rpt.SendImgErrorReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.t2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import yo.u0;

@cv4.b
/* loaded from: classes7.dex */
public final class s extends w implements h30.e {

    /* renamed from: n, reason: collision with root package name */
    public static final boolean f369251n;

    /* renamed from: o, reason: collision with root package name */
    public static final oh5.g f369252o;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f369253d = oh5.h.a(r.f369250d);

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f369254e = oh5.h.a(i.f369227d);

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f369255f = oh5.h.a(h.f369226d);

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f369256g = oh5.h.a(m.f369238d);

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f369257h = oh5.h.a(n.f369239d);

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f369258i = oh5.h.a(j.f369228d);

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f369259m = oh5.h.a(f.f369224d);

    static {
        boolean z16 = false;
        if (kotlin.jvm.internal.o.b("1", qy1.d.g().j("clicfg_c2c_wxam_send", "0", false, true)) || vs4.c.a()) {
            z16 = true;
        } else {
            String str = z.f182616a;
        }
        if (z16) {
            r4.G().putBoolean("sendC2CImageUseWxam", true);
        }
        m2.j("MicroMsg.ImgUpload.SendImgPreFeatureService", "sendC2CImageUseWxam, use = " + z16, null);
        f369251n = z16;
        f369252o = oh5.h.a(e.f369223d);
    }

    public final boolean Ba(h30.h params, String targetPath) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(targetPath, "targetPath");
        boolean zDa = da(params, "orig.jpg", targetPath);
        if (zDa) {
            ql3.f.INSTANCE.idkeyStat(1949L, 22L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(1949L, 23L, 1L, false);
        }
        return zDa;
    }

    public final boolean Ca(h30.h params, String targetPath) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(targetPath, "targetPath");
        boolean zDa = da(params, "thumb.jpg", targetPath);
        if (zDa) {
            ql3.f.INSTANCE.idkeyStat(1949L, 7L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(1949L, 8L, 1L, false);
        }
        return zDa;
    }

    public final on4.c Fa(h30.h params) throws Throwable {
        u0 u0Var;
        kotlin.jvm.internal.o.g(params, "params");
        if (params.f258647l == null || (u0Var = (u0) ((ConcurrentHashMap) ((oh5.n) this.f369254e).getValue()).get(Long.valueOf(params.f258641f))) == null) {
            return null;
        }
        r6 r6Var = new r6(params.f258636a, Na(params.f258640e, params.f258639d));
        String strO = new r6(r6Var, "live_photo_video").o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        String strO2 = new r6(r6Var, "live_photo_hd_video").o();
        kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
        on4.c cVar = new on4.c();
        cVar.u(u0Var.f438083f);
        cVar.C(u0Var.f438084g);
        cVar.B(w6.l(strO));
        String strQ = w6.q(strO);
        if (strQ == null) {
            strQ = "";
        }
        cVar.A(strQ);
        if (params.f258643h != 1 || com.tencent.mm.modelimage.f.a(params.f258640e)) {
            return cVar;
        }
        cVar.z(w6.l(strO2));
        String strQ2 = w6.q(strO2);
        cVar.A(strQ2 != null ? strQ2 : "");
        return cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0315  */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Ia(h30.h r32, java.lang.String r33, java.lang.String r34) {
        /*
            Method dump skipped, instructions count: 1030
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u30.s.Ia(h30.h, java.lang.String, java.lang.String):void");
    }

    public void Ka(h30.h params, String targetPath, String str) {
        Bitmap bitmapR;
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(targetPath, "targetPath");
        String midPath = str;
        kotlin.jvm.internal.o.g(midPath, "midPath");
        int iD = t2.d(params.f258640e);
        int iA = com.tencent.mm.sdk.platformtools.l.a(params.f258640e) + (params.f258639d * 90);
        if (!w6.k(str) || w6.l(params.f258640e) <= 26214400) {
            midPath = params.f258640e;
        }
        if (iD > 0) {
            bitmapR = x.M(t2.a(midPath, iD, iA), midPath, params.f258645j);
        } else {
            bitmapR = x.r(midPath, 120, 120, true, false, params.f258645j);
        }
        if (bitmapR == null) {
            ql3.f.INSTANCE.idkeyStat(1949L, 15L, 1L, false);
        }
        boolean zBooleanValue = false;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(Boolean.valueOf(x.z0(bitmapR, 90, Bitmap.CompressFormat.JPEG, targetPath, false)));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        Boolean bool = (Boolean) objM311constructorimpl;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Ra(params, CdnLogic.kMediaTypeFavoriteBigFile);
        }
        if (!zBooleanValue) {
            ql3.f.INSTANCE.idkeyStat(1949L, 16L, 1L, false);
        } else if (Pa()) {
            String strT = x.T(midPath);
            if (!x8.K0(strT)) {
                x.H0(strT, targetPath);
            }
        }
        m2.j("MicroMsg.ImgUpload.SendImgPreFeatureService", "[" + params.f258637b + "] genThumb imgPath:" + midPath + " targetPath:" + targetPath + " fileLength:" + w6.l(targetPath) + " type:" + iD, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0172 A[PHI: r23
  0x0172: PHI (r23v1 java.lang.Integer) = (r23v0 java.lang.Integer), (r23v4 java.lang.Integer) binds: [B:40:0x0170, B:37:0x0166] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0174 A[PHI: r23
  0x0174: PHI (r23v3 java.lang.Integer) = (r23v0 java.lang.Integer), (r23v4 java.lang.Integer) binds: [B:40:0x0170, B:37:0x0166] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0352  */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v19, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Ma(h30.h r38, java.lang.String r39, java.lang.String r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1034
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u30.s.Ma(h30.h, java.lang.String, java.lang.String):void");
    }

    public final String Na(String imgPath, int i16) {
        kotlin.jvm.internal.o.g(imgPath, "imgPath");
        String strA = z2.a(imgPath + '_' + i16);
        kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
        return strA;
    }

    public final boolean Pa() {
        return ((Boolean) ((oh5.n) this.f369258i).getValue()).booleanValue();
    }

    public final void Ra(h30.h hVar, int i16) {
        SendImgErrorReportStruct sendImgErrorReportStruct = new SendImgErrorReportStruct();
        sendImgErrorReportStruct.f57290f = hVar.f258638c;
        sendImgErrorReportStruct.f57288d = i16;
        sendImgErrorReportStruct.f57289e = hVar.f258643h;
        z7 z7VarA = z7.a(hVar.f258640e);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        sendImgErrorReportStruct.f57291g = sendImgErrorReportStruct.b("FileName", strSubstring, true);
        sendImgErrorReportStruct.f57292h = hVar.f258639d;
        sendImgErrorReportStruct.f57294j = sendImgErrorReportStruct.b("Rev", z.f182620e, true);
        sendImgErrorReportStruct.k();
        sendImgErrorReportStruct.o();
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0936  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0982  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0b2a  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0ba3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0274 A[LOOP:1: B:74:0x026e->B:76:0x0274, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0408  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList Sa(h30.k r58) {
        /*
            Method dump skipped, instructions count: 3464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u30.s.Sa(h30.k):java.util.ArrayList");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0383  */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ta(h30.h r48) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u30.s.Ta(h30.h):void");
    }

    public final boolean aa(h30.h params, String targetPath) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(targetPath, "targetPath");
        boolean zDa = da(params, "hd_thumb.jpg", targetPath);
        if (zDa) {
            ql3.f.INSTANCE.idkeyStat(1949L, 9L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(1949L, 10L, 1L, false);
        }
        return zDa;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object cb(h30.h r33, boolean r34, kotlin.coroutines.Continuation r35) {
        /*
            Method dump skipped, instructions count: 545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u30.s.cb(h30.h, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean da(h30.h hVar, String str, String str2) {
        r6 r6Var = new r6(new r6(hVar.f258636a, Na(hVar.f258640e, hVar.f258639d)), str);
        if (r6Var.m()) {
            return w6.y(r6Var.o(), str2, true);
        }
        return false;
    }

    public final boolean fa(h30.h hVar, String str) {
        String strK = e8.k(Na(hVar.f258640e, hVar.f258639d), false, true);
        r6 r6Var = hVar.f258636a;
        z7 z7Var = r6Var == null ? z7.f199962i : r6Var.f199852d;
        if (strK != null && !strK.isEmpty()) {
            String str2 = z7Var.f199965f;
            z7Var = new z7(z7Var.f199963d, z7Var.f199964e, str2 + '/' + strK, z7Var.f199966g, z7Var.f199967h);
        }
        String strK2 = e8.k(str, false, true);
        if (strK2 != null && !strK2.isEmpty()) {
            String str3 = z7Var.f199965f;
            z7Var = new z7(z7Var.f199963d, z7Var.f199964e, str3 + '/' + strK2, z7Var.f199966g, z7Var.f199967h);
        }
        com.tencent.mm.vfs.z2 z2VarO = a3.f199467a.o(z7Var, null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return false;
    }

    public final boolean ga(h30.h params, String targetPath) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(targetPath, "targetPath");
        boolean zDa = da(params, "live_photo_hd_video", targetPath);
        if (zDa) {
            ql3.f.INSTANCE.idkeyStat(1949L, 34L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(1949L, 35L, 1L, false);
        }
        return zDa;
    }

    public final boolean ma(h30.h params, String targetPath) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(targetPath, "targetPath");
        boolean zDa = da(params, "live_photo_video", targetPath);
        if (zDa) {
            ql3.f.INSTANCE.idkeyStat(1949L, 32L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(1949L, 33L, 1L, false);
        }
        return zDa;
    }

    public final boolean sa(h30.h params, String targetPath) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(targetPath, "targetPath");
        boolean zDa = da(params, "mid.jpg", targetPath);
        if (zDa) {
            ql3.f.INSTANCE.idkeyStat(1949L, 11L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(1949L, 12L, 1L, false);
        }
        return zDa;
    }

    public final boolean ya(h30.h params, String targetPath) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(targetPath, "targetPath");
        boolean zDa = da(params, "mid.jpg_hevc", targetPath);
        if (zDa) {
            ql3.f.INSTANCE.idkeyStat(1949L, 13L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(1949L, 14L, 1L, false);
        }
        return zDa;
    }
}
