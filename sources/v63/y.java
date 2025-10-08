package v63;

import android.os.SystemClock;
import aw0.u2;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.sight.base.ABAPrams;
import com.tencent.mm.plugin.sight.base.AdaptiveAdjustBitrate;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.pluginsdk.model.t2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import rg0.j1;
import vn.v1;
import wq4.e74;

/* loaded from: classes10.dex */
public abstract class y {
    public static boolean a(String str, VideoTransPara videoTransPara, e74 e74Var, i iVar) throws IOException {
        e74 e74Var2;
        try {
            if (!x8.K0(str) && videoTransPara != null) {
                e74Var2 = e74Var == null ? new e74() : e74Var;
                try {
                    m2.j("MicroMsg.SightSendVideoLogic", "check localCaptureVideo %s videoPath %s videoParams %s, finishPreSendProcess: %s", Boolean.valueOf(e74Var2.f397992e), str, videoTransPara, Boolean.valueOf(e74Var2.f397996i));
                    if (e74Var2.f397996i) {
                        m2.j("MicroMsg.SightSendVideoLogic", "checkShouldRemuxing, already finish preSendProcess, videoPath: %s", str);
                        return false;
                    }
                    if (e74Var2.f397992e && !x8.K0(str)) {
                        SightVideoJNI.tagMP4Dscp(str, mu0.r.Ka().lb());
                        if (!x8.K0(e74Var2.f397995h)) {
                            SightVideoJNI.tagMp4RecordInfo(str, e74Var2.f397995h);
                        }
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        SightVideoJNI.optimizeMP4VFS(str);
                        m2.j("MicroMsg.SightSendVideoLogic", "optimizeMP4 used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                        iVar.a();
                        String strI = w6.i(str, false);
                        fo.d dVar = new fo.d();
                        dVar.setDataSource(strI);
                        int iO = x8.O(dVar.extractMetadata(18), 0);
                        int iO2 = x8.O(dVar.extractMetadata(19), 0);
                        int iO3 = x8.O(dVar.extractMetadata(20), 0);
                        dVar.release();
                        m2.j("MicroMsg.SightSendVideoLogic", "videopath %d %d %s", Integer.valueOf(iO), Integer.valueOf(iO2), Integer.valueOf(iO3));
                        m2.j("MicroMsg.SightSendVideoLogic", "videoParams %s %s %s %s", Integer.valueOf(videoTransPara.f66753d), Integer.valueOf(videoTransPara.f66754e), Integer.valueOf(videoTransPara.f66756g), Integer.valueOf(videoTransPara.f66768v));
                        int iMin = Math.min(iO, iO2);
                        boolean z16 = v1.f384941i.f384809k == 1;
                        boolean z17 = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("MMSightCheckSendVideoBitrate"), 0) == 1;
                        float fK = x8.K(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("MMSightCheckSendVideoBitrateLimit"), 1.3f);
                        String mP4CprtH = SightVideoJNI.getMP4CprtH(strI);
                        if (mP4CprtH != null && mP4CprtH.length() >= 17 && mP4CprtH.substring(0, 17).equals("AdaptiveBitrateUP")) {
                            m2.j("MicroMsg.SightSendVideoLogic", "ABA: checkShouldRemuxing use aba: %s ", mP4CprtH);
                            fK = 2.0f;
                        }
                        float f16 = (videoTransPara.f66768v & 2) != 0 ? 2.0f : fK;
                        float fO = videoTransPara.f66756g * f16;
                        if (e74Var2.f397998n) {
                            m2.j("MicroMsg.SightSendVideoLogic", "from skip compress, set to bitrate upper bound to 12000000", null);
                            fO = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("MMSightCheckSendVideoBitrateLimitFromSkipCompress"), 12000000);
                        }
                        m2.j("MicroMsg.SightSendVideoLogic", "deviceConfigCheckBitrate: %s, serverConfigCheckBitrate: %s, bitrateLimitRatio: %s", Boolean.valueOf(z16), Boolean.valueOf(z17), Float.valueOf(f16));
                        boolean z18 = z16 || z17;
                        if (z18 && iO3 >= fO) {
                            return true;
                        }
                        if (e74Var2.f397998n) {
                            return false;
                        }
                        int i16 = videoTransPara.f66753d;
                        if (iMin > i16 && ((iMin <= i16 || iMin % 16 != 0 || Math.abs(iMin - i16) >= 16) && (!z18 || iO3 < fO))) {
                            return true;
                        }
                        if (e74Var2.f397991d) {
                            return true;
                        }
                        if (z18 && iO3 >= videoTransPara.f66756g * f16) {
                            m2.j("MicroMsg.SightSendVideoLogic", "exceed video bitrate, need remux video", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(440L, 205L, 1L, false);
                            return true;
                        }
                        e74Var2.f397996i = true;
                    }
                    return false;
                } catch (Exception e16) {
                    e = e16;
                    m2.e("MicroMsg.SightSendVideoLogic", "checkShouldRemuxing error: %s %s", e.getMessage(), str);
                    if (e74Var2 != null) {
                        e74Var2.f397996i = true;
                    }
                    return false;
                }
            }
            return false;
        } catch (Exception e17) {
            e = e17;
            e74Var2 = e74Var;
        }
    }

    public static int b(String str, VideoTransPara videoTransPara, e74 e74Var, i iVar) {
        String str2;
        String str3;
        String str4;
        int i16;
        int i17;
        int i18;
        int i19;
        ABAPrams aBAPramsB;
        int i26;
        int i27;
        if (e74Var == null || !e74Var.f397992e || !w6.k(str)) {
            return -1;
        }
        if (e74Var.f397996i) {
            m2.j("MicroMsg.SightSendVideoLogic", "doRemuxingSendVideoMsg, already finish preSendProcess, videoPath: %s", str);
        }
        try {
            String strM = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_c2c_capture_hd_file_delete, 1) == 1 ? u2.m() : w6.s(str);
            if (!strM.endsWith("/")) {
                strM = strM.concat("/");
            }
            z7 z7VarA = z7.a(str);
            String str5 = z7VarA.f199965f;
            if (str5 != null) {
                String strK = e8.k(str5, false, false);
                if (!str5.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            String strSubstring = z7VarA.f199965f;
            int iLastIndexOf = strSubstring.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            int iLastIndexOf2 = strSubstring.lastIndexOf(46);
            if (iLastIndexOf2 > 0) {
                strSubstring = strSubstring.substring(0, iLastIndexOf2);
            }
            String str6 = strM + strSubstring + "_hd";
            if (str.endsWith(".mp4")) {
                str6 = str6 + ".mp4";
            }
            String str7 = strM + strSubstring + "tempRemuxing.mp4";
            w6.c(str, str6);
            m2.j("MicroMsg.SightSendVideoLogic", "doRemuxingSendVideoMsg, dir: %s, oldFileName: %s, hdFilePath: %s, remuxingOutputFile: %s extInfotrycount %d", strM, strSubstring, str6, str7, Integer.valueOf(e74Var.f397993f));
            String strI = w6.i(str6, true);
            String strI2 = w6.i(str7, true);
            fo.d dVar = new fo.d();
            dVar.setDataSource(strI);
            int iO = x8.O(dVar.extractMetadata(18), 0);
            int iO2 = x8.O(dVar.extractMetadata(19), 0);
            int iMin = Math.min(iO, iO2);
            int i28 = videoTransPara.f66753d;
            if (iMin <= i28 || (iMin > i28 && iMin % 16 == 0 && Math.abs(iMin - i28) < 16)) {
                str3 = strI;
                str2 = "MicroMsg.SightSendVideoLogic";
                str4 = strI2;
                i16 = iO2;
                i17 = iO;
            } else {
                if (iO < iO2) {
                    int i29 = videoTransPara.f66753d;
                    str2 = "MicroMsg.SightSendVideoLogic";
                    i16 = (int) (iO2 / ((iO * 1.0d) / i29));
                    str4 = strI2;
                    i17 = i29;
                    str3 = strI;
                } else {
                    str2 = "MicroMsg.SightSendVideoLogic";
                    try {
                        i16 = videoTransPara.f66753d;
                        str4 = strI2;
                        str3 = strI;
                        i17 = (int) (iO / ((iO2 * 1.0d) / i16));
                    } catch (Exception e16) {
                        e = e16;
                        m2.e(str2, "doRemuxingSendVideoMsg error: %s", e.getMessage());
                        return -1;
                    }
                }
                if (i16 % 2 != 0) {
                    i16++;
                }
                if (i17 % 2 != 0) {
                    i17++;
                }
            }
            m2.j(str2, "start remuxing %s,  rawwith %s, rawheight %s, outputWidth: %s, outputHeight: %s videoParams: %s", str, Integer.valueOf(iO), Integer.valueOf(iO2), Integer.valueOf(i17), Integer.valueOf(i16), videoTransPara);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (e74Var.f397998n) {
                m2.j(str2, "from skip compress, set remux target bitrate to 12000000", null);
                videoTransPara.f66756g = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("MMSightCheckSendVideoBitrateLimitFromSkipCompress"), 12000000);
            }
            int i36 = videoTransPara.f66767u;
            if (i36 == 1 || i36 == 2) {
                float f16 = videoTransPara.P * 1.0f;
                com.tencent.mm.plugin.sight.base.a aVar = new com.tencent.mm.plugin.sight.base.a();
                int i37 = videoTransPara.B;
                if (i37 != 0) {
                    aVar.f152629a = false;
                }
                i18 = iO2;
                i19 = iO;
                aBAPramsB = AdaptiveAdjustBitrate.b(str3, i16, i17, videoTransPara.f66755f, videoTransPara.f66756g, 0.0f, 0.0f, 2, videoTransPara.f66769w, f16, videoTransPara.f66771y, videoTransPara.f66772z, videoTransPara.A, i37, videoTransPara.C, false, aVar);
                if (aBAPramsB != null) {
                    videoTransPara.f66756g = aBAPramsB.outputKbps * 1000;
                    videoTransPara.M = aBAPramsB.crf / 100.0f;
                    videoTransPara.N = aBAPramsB.vbvBufferSize;
                }
                if (aBAPramsB != null && aBAPramsB.resolutionAdjust > 0) {
                    i17 = aBAPramsB.outputWidth;
                    i16 = aBAPramsB.outputHeight;
                }
                m2.j(str2, "ABA: MMsightSendVideoLogic Videobitrate: [%d] , Width: [%d], Height: [%d] crf[%f] vbv[%d]", Integer.valueOf(videoTransPara.f66756g), Integer.valueOf(i17), Integer.valueOf(i16), Float.valueOf(videoTransPara.M), Integer.valueOf(videoTransPara.N));
            } else {
                aBAPramsB = null;
                i18 = iO2;
                i19 = iO;
            }
            if (videoTransPara.f66768v == 1) {
                m2.j(str2, "ABA: Using Min Max QP Limitation: [%d], [%d] ", Integer.valueOf(videoTransPara.D), Integer.valueOf(videoTransPara.E));
                i27 = videoTransPara.D;
                i26 = videoTransPara.E;
            } else {
                i26 = 51;
                i27 = 0;
            }
            videoTransPara.D = i27;
            videoTransPara.E = i26;
            videoTransPara.f66753d = i17;
            videoTransPara.f66754e = i16;
            videoTransPara.f66755f = 30;
            int iC = t2.c(str3, str4, videoTransPara, false, null);
            if (iC <= 0) {
                m2.j(str2, "composition transcode failed, try use soft encoder", null);
                iC = t2.c(str3, str4, videoTransPara, true, null);
            }
            m2.j(str2, "doremuxing finish %s,  rawwith %s, rawheight %s, outputWidth: %s, outputHeight: %s duration: %s, used %sms", str, Integer.valueOf(i19), Integer.valueOf(i18), Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(iC), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            w6.x(str4, str);
            String strI3 = w6.i(str, true);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            int i38 = videoTransPara.f66767u;
            if (i38 > 0) {
                SightVideoJNI.addReportMetadata(strI3, aBAPramsB, i38, 0);
            } else {
                int i39 = videoTransPara.f66768v;
                if (i39 == 1) {
                    SightVideoJNI.addReportMetadata(strI3, aBAPramsB, 0, i39);
                }
            }
            if (e74Var.f397992e) {
                SightVideoJNI.tagMP4Dscp(strI3, mu0.r.Ka().lb());
                if (!x8.K0(e74Var.f397995h)) {
                    SightVideoJNI.tagMp4RecordInfo(strI3, e74Var.f397995h);
                }
                SightVideoJNI.optimizeMP4VFS(strI3);
            }
            iVar.a();
            m2.j(str2, "tagMP4Dscp used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
            return iC;
        } catch (Exception e17) {
            e = e17;
            str2 = "MicroMsg.SightSendVideoLogic";
        }
    }
}
