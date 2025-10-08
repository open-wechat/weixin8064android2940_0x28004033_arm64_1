package nt1;

import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.plugin.gif.MMWXGFJNI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigImgMidWideColorGamut;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigImgUploadHevc;
import com.tencent.mm.repairer.config.msgsync.RepairerConfigImgDownloadHevc;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import iw1.d0;
import iw1.e0;
import rg0.j1;
import wm4.l2;

@cv4.b
/* loaded from: classes10.dex */
public class z extends bv4.w implements qt1.u {
    public int Ba(byte[] bArr, String str, String str2, int i16, int i17, int i18, int i19, int i26, int i27, byte[] bArr2) {
        int iGa;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        y1.a(str);
        int errorCode = MMWXGFJNI.getErrorCode();
        if (errorCode == 0) {
            int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_adaptive_resolution, 0);
            int iSa2 = (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_enc_report_closeexistc2c, 0) <= 0 || i26 != 9) ? ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_enc_report_a, 0) : 0;
            int iSa3 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_fasthb_a, 0);
            int iSa4 = i26 == 1 ? ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_c2c_roi_a, 0) : ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_other_roi_a, 0);
            int i28 = iSa3 != 0 ? 1 : 0;
            int i29 = iSa4 != 0 ? 1 : 0;
            ((l2) ((lb0.o) n0.c(lb0.o.class))).da(((l2) ((lb0.o) n0.c(lb0.o.class))).aa("roi_saliencymap"), i29);
            int i36 = (i28 << 8) + i29;
            String strI = w6.i(str2, true);
            int length = bArr.length;
            if (i26 == 2) {
                iGa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_sns_wxam_params, 25);
                if (iGa < 0) {
                    iGa = ga();
                }
            } else {
                iGa = ga();
            }
            errorCode = MMWXGFJNI.pic2WxamWithWH(strI, bArr, length, 7, iGa, i16, i17, i18, i19, iSa, iSa2, i26, i36, 0, i27, 0, bArr2);
            if (w6.l(str2) <= 0) {
                errorCode = -10;
            }
            if (errorCode != 0) {
                g0.INSTANCE.y(944, 0);
            } else {
                g0 g0Var = g0.INSTANCE;
                g0Var.y(944, 2);
                g0Var.B(944L, 3L, SystemClock.elapsedRealtime() - jElapsedRealtime);
            }
        }
        m2.j("MicroMsg.HevcHelperService", "pic2wxam %d, %d, %d, %d\uff0c%s", Integer.valueOf(errorCode), 7, Long.valueOf(w6.l(str2)), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), w6.i(str2, true));
        return errorCode;
    }

    public int Ca(String str, String str2, int i16) {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int errorCode = MMWXGFJNI.getErrorCode();
        if (errorCode == 0) {
            int iWxam2Pic = MMWXGFJNI.wxam2Pic(w6.i(str, false), w6.i(str2, true), ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_dec_report_a, 0), i16);
            if (w6.l(str2) <= 0) {
                iWxam2Pic = -10;
            }
            errorCode = iWxam2Pic;
            if (errorCode != 0) {
                g0.INSTANCE.y(944, 1);
            } else {
                g0 g0Var = g0.INSTANCE;
                g0Var.y(944, 5);
                g0Var.B(944L, 6L, SystemClock.elapsedRealtime() - jElapsedRealtime);
            }
        }
        m2.j("MicroMsg.HevcHelperService", "wxam2pic %d, %d, %d, %d", Integer.valueOf(errorCode), Long.valueOf(w6.l(str)), Long.valueOf(w6.l(str2)), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return errorCode;
    }

    public byte[] Fa(byte[] bArr, int i16) {
        byte[] bArrWxam2PicBuf;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int errorCode = MMWXGFJNI.getErrorCode();
        if (errorCode == 0) {
            bArrWxam2PicBuf = MMWXGFJNI.wxam2PicBuf(bArr, ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_dec_report_a, 0), i16);
            if (bArrWxam2PicBuf == null) {
                g0.INSTANCE.y(944, 1);
            } else {
                g0 g0Var = g0.INSTANCE;
                g0Var.y(944, 5);
                g0Var.B(944L, 6L, SystemClock.elapsedRealtime() - jElapsedRealtime);
            }
        } else {
            bArrWxam2PicBuf = null;
        }
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(errorCode);
        objArr[1] = Integer.valueOf(bArr.length);
        objArr[2] = Integer.valueOf(bArrWxam2PicBuf != null ? bArrWxam2PicBuf.length : 0);
        objArr[3] = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
        m2.j("MicroMsg.HevcHelperService", "wxam2pic %d, %d, %d, %d", objArr);
        return bArrWxam2PicBuf;
    }

    public int Ia(String str, String str2, int i16, int i17, int i18, boolean z16) {
        long j16;
        String str3;
        String str4;
        int i19;
        ColorSpace colorSpace;
        String str5;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strA = y1.a(str);
        int i26 = ".png".equals(strA) ? 1 : ".gif".equals(strA) ? 3 : 0;
        int errorCode = MMWXGFJNI.getErrorCode();
        if (errorCode == 0) {
            String strI = w6.i(str, false);
            String strI2 = w6.i(str2, true);
            if (strI != null) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                com.tencent.mm.graphics.e.d(strI, options);
                int i27 = options.outWidth;
                long j17 = i27 * options.outHeight * 4;
                if (j17 < 0 || j17 > DownloadHelper.SAVE_LENGTH) {
                    j16 = jElapsedRealtime;
                    str3 = "MicroMsg.HevcHelperService";
                    m2.e(str3, "pic2wxam image is too large that may cause crash. w: %s, h: %s", Integer.valueOf(i27), Integer.valueOf(options.outHeight));
                    errorCode = -11;
                } else {
                    int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_full_range, 0);
                    int iSa2 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_adaptive_resolution, 0);
                    int iSa3 = (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_enc_report_closeexistc2c, 0) <= 0 || i18 != 9) ? ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_enc_report_a, 0) : 0;
                    int iSa4 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_fasthb_a, 0);
                    int iSa5 = i18 == 1 ? ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_c2c_roi_a, 0) : ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_other_roi_a, 0);
                    int i28 = iSa4 != 0 ? 1 : 0;
                    int i29 = iSa5 != 0 ? 1 : 0;
                    ((l2) ((lb0.o) n0.c(lb0.o.class))).da(((l2) ((lb0.o) n0.c(lb0.o.class))).aa("roi_saliencymap"), i29);
                    int i36 = (i28 << 8) + i29;
                    if (i18 == 9) {
                        int i37 = qy1.d.g().i("clicfg_c2c_convert_to_wxam", 0, false, true);
                        if (vs4.c.a()) {
                            i37 = 25;
                        } else {
                            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                        }
                        m2.j("MicroMsg.HevcHelperService", "WXAM_SCENE_CONVERT_EXIST_C2C_IMAGE, qp = " + i37, null);
                        if (i37 <= 18 || i37 >= 28) {
                            str5 = "MicroMsg.HevcHelperService";
                            j16 = jElapsedRealtime;
                        } else {
                            str5 = "MicroMsg.HevcHelperService";
                            j16 = jElapsedRealtime;
                            errorCode = MMWXGFJNI.pic2Wxam(strI, strI2, i26, 24, i16, i17, iSa, iSa2, iSa3, i18, false, i36, 0, 0, 0);
                        }
                        str3 = str5;
                    } else {
                        j16 = jElapsedRealtime;
                        if (i18 == 1 && qy1.d.g().c(new RepairerConfigImgMidWideColorGamut()) == 1 && Build.VERSION.SDK_INT >= 26 && (colorSpace = options.outColorSpace) != null && colorSpace.getId() == ColorSpace.Named.DISPLAY_P3.ordinal()) {
                            str4 = "MicroMsg.HevcHelperService";
                            m2.j(str4, "c2c pic is p3 color space, use wide color gamut", null);
                            i19 = 2;
                        } else {
                            str4 = "MicroMsg.HevcHelperService";
                            i19 = 0;
                        }
                        str3 = str4;
                        errorCode = MMWXGFJNI.pic2Wxam(strI, strI2, i26, ga(), i16, i17, iSa, iSa2, iSa3, i18, z16, i36, i19, 0, 0);
                    }
                    if (w6.l(str2) <= 0) {
                        errorCode = -10;
                    }
                }
            } else {
                j16 = jElapsedRealtime;
                str3 = "MicroMsg.HevcHelperService";
                m2.e(str3, "pic2wxam image src path is null.", null);
                errorCode = -1;
            }
            if (errorCode != 0) {
                g0.INSTANCE.y(944, 0);
            } else {
                g0 g0Var = g0.INSTANCE;
                g0Var.y(944, 2);
                g0Var.B(944L, 3L, SystemClock.elapsedRealtime() - j16);
            }
        } else {
            j16 = jElapsedRealtime;
            str3 = "MicroMsg.HevcHelperService";
        }
        m2.j(str3, "pic2wxam %d, %d, %d, %d, %d", Integer.valueOf(errorCode), Integer.valueOf(i26), Long.valueOf(w6.l(str)), Long.valueOf(w6.l(str2)), Long.valueOf(SystemClock.elapsedRealtime() - j16));
        return errorCode;
    }

    public boolean aa() {
        int errorCode = MMWXGFJNI.getErrorCode();
        m2.j("MicroMsg.HevcHelperService", "checkHevcReady: %s", Integer.valueOf(errorCode));
        return errorCode == 0;
    }

    public String da(String str, int i16) {
        r7 r7Var = q7.f199827a;
        r6 r6VarN = vj0.b.i0("wxam_temp").n();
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
        if (r6Var.m()) {
            m2.j("MicroMsg.HevcHelperService", "WXAM export to JPG use cache = " + r6Var.o(), null);
            return r6Var.o();
        }
        if (Ca(str, r6Var.o(), i16) != 0) {
            return str;
        }
        m2.j("MicroMsg.HevcHelperService", "WXAM export to JPG jpgFile = " + r6Var.o(), null);
        return r6Var.o();
    }

    public String fa(String str) {
        if (x8.K0(str)) {
            return str;
        }
        return str + "_hevc";
    }

    public final int ga() {
        int iO = 60;
        try {
            iO = w4.y(a3.f181960a) ? x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("CompressPicLevelForWifi"), 60) : w4.o(a3.f181960a) ? x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("CompressPicLevelFor2G"), 40) : w4.p(a3.f181960a) ? x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("CompressPicLevelFor3G"), 40) : x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("CompressPicLevelFor4G"), 60);
        } catch (Exception unused) {
        }
        return Math.round(39.0f - (iO / 5.0f));
    }

    public boolean ma() {
        boolean z16 = qy1.d.g().c(new RepairerConfigImgDownloadHevc()) == 1;
        boolean zCa = ((wv.a) ((xv.w) n0.c(xv.w.class))).Ca();
        m2.j("MicroMsg.HevcHelperService", "hevc download %s, support %s", Boolean.valueOf(z16), Boolean.valueOf(zCa));
        return aa() && z16 && zCa;
    }

    public boolean sa() {
        boolean z16 = qy1.d.g().c(new RepairerConfigImgUploadHevc()) == 1;
        boolean zCa = ((wv.a) ((xv.w) n0.c(xv.w.class))).Ca();
        m2.j("MicroMsg.HevcHelperService", "hevc upload %s, support %s", Boolean.valueOf(z16), Boolean.valueOf(zCa));
        return aa() && z16 && zCa;
    }

    public int ya(String str, String str2, int i16) {
        return Ia(str, str2, 0, 0, i16, false);
    }
}
