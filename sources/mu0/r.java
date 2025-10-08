package mu0;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import aw0.s2;
import aw0.t2;
import bv4.n0;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.config.RCSnsVideoAbaPresetSwitch;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import com.tencent.tav.decoder.EncoderWriter;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.wxmm.v2helper;
import iw1.b0;
import iw1.c0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p53.t0;
import q90.l4;
import q90.t4;
import r90.h4;
import r90.p4;
import rg0.j1;
import tq4.lf;
import vn.v1;
import wm4.l2;

@cv4.b
/* loaded from: classes10.dex */
public class r extends bv4.w {

    /* renamed from: x */
    public static final int f306933x = ez0.c.d("dscp");

    /* renamed from: f */
    public ez0.b f306936f;

    /* renamed from: g */
    public u[] f306937g;

    /* renamed from: h */
    public u[] f306938h;

    /* renamed from: i */
    public u[] f306939i;

    /* renamed from: m */
    public u[] f306940m;

    /* renamed from: n */
    public u[] f306941n;

    /* renamed from: o */
    public u[] f306942o;

    /* renamed from: p */
    public u[] f306943p;

    /* renamed from: q */
    public u[] f306944q;

    /* renamed from: r */
    public u[] f306945r;

    /* renamed from: s */
    public u[] f306946s;

    /* renamed from: t */
    public u[] f306947t;

    /* renamed from: u */
    public u[] f306948u;

    /* renamed from: v */
    public u[] f306949v;

    /* renamed from: w */
    public u[] f306950w;

    /* renamed from: e */
    public byte[] f306935e = null;

    /* renamed from: d */
    public final a f306934d = new a();

    public static r Ka() {
        return (r) n0.c(r.class);
    }

    public static int aa(int i16, t2 t2Var) {
        int i17 = 1;
        if ((i16 == 0 || i16 == 1 || i16 == 2) && ga(1)) {
            String strCb = ((y40.b) ((t0) n0.c(t0.class))).cb(null, v55.w.f378991s, t2Var.d(), false);
            if (!w6.k(strCb) || s2.b(strCb)) {
                i17 = 2;
            }
        }
        m2.j("MicroMsg.SubCoreVideoControl", "check c2c video format[%d]", Integer.valueOf(i17));
        if (i17 == 2) {
            g0.INSTANCE.idkeyStat(354L, 130L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(354L, 131L, 1L, false);
        }
        return i17;
    }

    public static boolean da() {
        if (!Build.BRAND.equalsIgnoreCase("meizu")) {
            return true;
        }
        j1.u().d().x(y2.USERINFO_VIDEO_NEED_RESET_EXTRACTOR_BOOLEAN, Boolean.TRUE);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x005b  */
    /* JADX WARN: Type inference failed for: r0v24, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean ga(int r11) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mu0.r.ga(int):boolean");
    }

    public final VideoTransPara Ba() {
        VideoTransPara videoTransPara = new VideoTransPara();
        videoTransPara.f66765s = true;
        videoTransPara.f66753d = TAVExporter.VIDEO_EXPORT_WIDTH;
        videoTransPara.f66754e = 1280;
        videoTransPara.f66755f = 30;
        videoTransPara.f66756g = 2000000;
        videoTransPara.f66759m = 10;
        videoTransPara.f66760n = 64000;
        videoTransPara.f66763q = 2;
        videoTransPara.f66764r = 1;
        videoTransPara.f66762p = 1;
        return videoTransPara;
    }

    public final VideoTransPara Ca(VideoTransPara videoTransPara, int i16) {
        int iSa;
        int iC;
        int iSa2;
        boolean z16;
        boolean z17 = true;
        if (i16 == 2 || i16 == 4 || i16 == 1) {
            videoTransPara.B = 0;
            if (i16 == 1) {
                videoTransPara.f66767u = 1;
                videoTransPara.f66771y = 10;
                videoTransPara.f66772z = 10;
                int iR = j1.u().d().r(y2.USERINFO_C2C_HEVC_INT_SYNC, 0);
                if (iR == 1) {
                    iSa = 0;
                } else if (iR != 2) {
                    iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_media_c2c_adaptive_config, 0);
                } else {
                    iSa = 13;
                }
                m2.j("MicroMsg.MediaSoftH265Config", "getC2cAdaptiveConfig:" + iSa, null);
                videoTransPara.P = iSa;
                videoTransPara.Q = 0;
            } else if (i16 == 2) {
                videoTransPara.f66767u = 1;
                videoTransPara.f66771y = 10;
                videoTransPara.f66772z = 10;
                ((l4) ((h4) n0.c(h4.class))).getClass();
                SnsMethodCalculate.markStartTimeMs("snsVideoAbaPresetSwitch", "com.tencent.mm.feature.sns.SnsConfigService");
                fz3.f fVar = fz3.f.f234401a;
                SnsMethodCalculate.markStartTimeMs("getSnsVideoAbaPresetSwitch", "com.tencent.mm.plugin.sns.ui.improve.config.SnsVideoConfig");
                if (fVar.a()) {
                    iC = qy1.d.g().c(new RCSnsVideoAbaPresetSwitch());
                    m2.j("MicroMsg.SnsVideoConfig", "getSnsVideoAbaPresetSwitch >> " + iC, null);
                    SnsMethodCalculate.markEndTimeMs("getSnsVideoAbaPresetSwitch", "com.tencent.mm.plugin.sns.ui.improve.config.SnsVideoConfig");
                } else {
                    SnsMethodCalculate.markEndTimeMs("getSnsVideoAbaPresetSwitch", "com.tencent.mm.plugin.sns.ui.improve.config.SnsVideoConfig");
                    iC = 0;
                }
                SnsMethodCalculate.markEndTimeMs("snsVideoAbaPresetSwitch", "com.tencent.mm.feature.sns.SnsConfigService");
                videoTransPara.B = iC;
                int iR2 = j1.u().d().r(y2.USERINFO_SNS_HEVC_INT_SYNC, 0);
                if (iR2 == 1) {
                    iSa2 = 0;
                } else if (iR2 != 2) {
                    iSa2 = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_media_sns_adaptive_config, 0);
                } else {
                    iSa2 = 12;
                }
                m2.j("MicroMsg.MediaSoftH265Config", "getSnsAdaptiveConfig:" + iSa2, null);
                videoTransPara.P = iSa2;
                int iSa3 = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_wxtrans_swroi_switch_android, 0);
                int iSa4 = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_wxtrans_swroi_switch_android_gpuscore_thresh, 100);
                int iF = um0.n.f374270d.f();
                m2.j("MicroMsg.MediaSoftH265Config", "WaveVideoModel getSnsROIConfig mainConfig=" + iSa3 + " gpuScoreThresh=" + iSa4 + " gpuScore=" + iF, null);
                if (iSa3 <= 0 || iF >= iSa4) {
                    ((l2) ((lb0.o) n0.c(lb0.o.class))).da(((l2) ((lb0.o) n0.c(lb0.o.class))).aa("roi_saliencymap"), iSa3);
                } else {
                    iSa3 = -1;
                }
                videoTransPara.Q = iSa3;
            } else if (i16 != 4) {
                videoTransPara.f66767u = 0;
                videoTransPara.Q = 0;
            } else {
                videoTransPara.f66767u = 1;
                videoTransPara.f66771y = 25;
                videoTransPara.f66772z = 10;
                videoTransPara.Q = 0;
            }
            videoTransPara.C = 36;
            videoTransPara.f66769w = 0.52f;
            videoTransPara.f66770x = 1.0f;
            videoTransPara.f66768v = 0;
            videoTransPara.A = 0;
            videoTransPara.D = 0;
            videoTransPara.E = 51;
            videoTransPara.F = videoTransPara.f66756g;
            videoTransPara.G = i16;
            int iA = vn.r.a() & 255;
            if (iA < 30 || Build.VERSION.SDK_INT <= 25) {
                videoTransPara.f66767u = 0;
            }
            m2.j("MicroMsg.SubCoreVideoControl", "ABA: Prams abaSwitch: [%d]  qpSwitch: [%d] swHevcRatio: [%f] hwHevcRatio: [%f] ceilingVideoBR: [%d] flooringVideoBR:[%d] minQP: [%d] maxQP: [%d] CPUlevel: [%d] AndroidVersionSDK: [%d] remuxSecene: [%d] isEnable1080p: [%d] maxVideoSize: [%d]", Integer.valueOf(videoTransPara.f66767u), Integer.valueOf(videoTransPara.f66768v), Float.valueOf(videoTransPara.f66769w), Float.valueOf(videoTransPara.f66770x), Integer.valueOf(videoTransPara.f66771y), Integer.valueOf(videoTransPara.f66772z), Integer.valueOf(videoTransPara.D), Integer.valueOf(videoTransPara.E), Integer.valueOf(iA), Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(videoTransPara.G), Integer.valueOf(videoTransPara.B), Integer.valueOf(videoTransPara.C));
        } else {
            videoTransPara.f66767u = 0;
            videoTransPara.f66768v = 0;
            videoTransPara.F = videoTransPara.f66756g;
            videoTransPara.D = 0;
            videoTransPara.E = 51;
            m2.j("MicroMsg.SubCoreVideoControl", "ABA: it does not use the ABA or MinMax QP Limitation", null);
            videoTransPara.Q = 0;
        }
        r4 r4VarH = r4.H("HardcoderQP");
        if (r4VarH != null) {
            String strT = r4VarH.t("HCMinQPKey", null);
            String strT2 = r4VarH.t("HCMaxQPKey", null);
            if (strT != null && strT2 != null) {
                int i17 = v1.f384941i.A;
                if (i17 == 0) {
                    z16 = true;
                    z17 = false;
                } else if (i16 <= 0 || i16 > 3 || i17 <= 0 || ((1 << (i16 - 1)) & i17) == 0) {
                    z17 = false;
                    z16 = false;
                } else {
                    z16 = false;
                }
                m2.j("MicroMsg.SubCoreVideoControl", "steve:[hardcoder] get hardcoder QP key: min:%s, max:%s, forceHWQP:%s, qpSwitch:%s, deviceQPCfg:%s, forceHWQPOff:%s", strT, strT2, Boolean.valueOf(z17), 0, Integer.valueOf(i17), Boolean.valueOf(z16));
                if (!z16 && z17) {
                    int iMax = Math.max(0, Math.min(51, 21));
                    int iMax2 = Math.max(0, Math.min(51, 39));
                    if (iMax != 0 && iMax2 != 51) {
                        videoTransPara.D = iMax;
                        videoTransPara.E = iMax2;
                        m2.j("MicroMsg.SubCoreVideoControl", "steve:[hardcoder] get hardcoder QP key: min:%s, max:%s, value: minQP:%d, maxQP:%d, Scence:%d", strT, strT2, Integer.valueOf(iMax), Integer.valueOf(iMax2), Integer.valueOf(i16));
                    }
                }
            }
        }
        return videoTransPara;
    }

    public final boolean Db(String str, String str2, String str3, String str4, PInt pInt, PInt pInt2, PInt pInt3, PInt pInt4, PInt pInt5, PInt pInt6) {
        int iO;
        int iO2;
        if (x8.K0(str2) || x8.K0(str3) || x8.K0(str4)) {
            return false;
        }
        try {
            try {
                if (x8.K0(str)) {
                    pInt2.value = 0;
                    pInt.value = 0;
                } else {
                    String[] strArrSplit = str.split("~");
                    pInt.value = x8.O(strArrSplit[0], -1);
                    int iO3 = x8.O(strArrSplit[1], -1);
                    pInt2.value = iO3;
                    if (pInt.value <= -1 || iO3 <= -1) {
                        return false;
                    }
                }
                try {
                    String[] strArrSplit2 = str2.split("x");
                    pInt3.value = x8.O(strArrSplit2[0], -1);
                    iO = x8.O(strArrSplit2[1], -1);
                    pInt4.value = iO;
                } catch (Exception e16) {
                    e = e16;
                    m2.e("MicroMsg.SubCoreVideoControl", "parse video para error." + e.toString(), null);
                    m2.j("MicroMsg.SubCoreVideoControl", "config[%s, %s, %s, %s], args[%d, %d, %d, %d, %d, %d]", str, str2, str3, str4, Integer.valueOf(pInt.value), Integer.valueOf(pInt2.value), Integer.valueOf(pInt3.value), Integer.valueOf(pInt4.value), Integer.valueOf(pInt5.value), Integer.valueOf(pInt6.value));
                    return true;
                }
            } catch (Exception e17) {
                e = e17;
                m2.e("MicroMsg.SubCoreVideoControl", "parse video para error." + e.toString(), null);
                m2.j("MicroMsg.SubCoreVideoControl", "config[%s, %s, %s, %s], args[%d, %d, %d, %d, %d, %d]", str, str2, str3, str4, Integer.valueOf(pInt.value), Integer.valueOf(pInt2.value), Integer.valueOf(pInt3.value), Integer.valueOf(pInt4.value), Integer.valueOf(pInt5.value), Integer.valueOf(pInt6.value));
                return true;
            }
        } catch (Exception e18) {
            e = e18;
        }
        if (pInt3.value <= -1 || iO <= -1) {
            return false;
        }
        try {
            pInt5.value = x8.O(str3, -1);
            try {
                iO2 = x8.O(str4, -1);
                pInt6.value = iO2;
            } catch (Exception e19) {
                e = e19;
                m2.e("MicroMsg.SubCoreVideoControl", "parse video para error." + e.toString(), null);
                m2.j("MicroMsg.SubCoreVideoControl", "config[%s, %s, %s, %s], args[%d, %d, %d, %d, %d, %d]", str, str2, str3, str4, Integer.valueOf(pInt.value), Integer.valueOf(pInt2.value), Integer.valueOf(pInt3.value), Integer.valueOf(pInt4.value), Integer.valueOf(pInt5.value), Integer.valueOf(pInt6.value));
                return true;
            }
        } catch (Exception e26) {
            e = e26;
            m2.e("MicroMsg.SubCoreVideoControl", "parse video para error." + e.toString(), null);
            m2.j("MicroMsg.SubCoreVideoControl", "config[%s, %s, %s, %s], args[%d, %d, %d, %d, %d, %d]", str, str2, str3, str4, Integer.valueOf(pInt.value), Integer.valueOf(pInt2.value), Integer.valueOf(pInt3.value), Integer.valueOf(pInt4.value), Integer.valueOf(pInt5.value), Integer.valueOf(pInt6.value));
            return true;
        }
        if (pInt5.value > -1 && iO2 > -1) {
            pInt6.value = iO2 * 1000;
            m2.j("MicroMsg.SubCoreVideoControl", "config[%s, %s, %s, %s], args[%d, %d, %d, %d, %d, %d]", str, str2, str3, str4, Integer.valueOf(pInt.value), Integer.valueOf(pInt2.value), Integer.valueOf(pInt3.value), Integer.valueOf(pInt4.value), Integer.valueOf(pInt5.value), Integer.valueOf(pInt6.value));
            return true;
        }
        return false;
    }

    public VideoTransPara Fa(VideoTransPara videoTransPara, String str) {
        u[] uVarArrSb;
        int iB;
        boolean z16;
        if (videoTransPara == null) {
            m2.e("MicroMsg.SubCoreVideoControl", "get c2c album video para but original video para is null.", null);
            return null;
        }
        if (videoTransPara.f66757h >= ho.a.f263459a.a()) {
            m2.s("MicroMsg.SubCoreVideoControl", "this video duration is large than %s s", 300);
            return null;
        }
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        VideoTransPara videoTransParaSa = sa(videoTransPara.f66757h);
        if (x8.K0(str)) {
            if (this.f306949v == null) {
                this.f306949v = ob("C2CAlbumVideoStepConfig");
            }
            uVarArrSb = this.f306949v;
        } else {
            uVarArrSb = sb(str);
        }
        a aVar = this.f306934d;
        if (uVarArrSb != null) {
            int i16 = 0;
            while (true) {
                if (i16 >= uVarArrSb.length) {
                    z16 = true;
                    iB = 0;
                    break;
                }
                u uVar = uVarArrSb[i16];
                if (uVar != null && uVar.c()) {
                    m2.j("MicroMsg.SubCoreVideoControl", "it busy time, try to calc c2c album config.", null);
                    iB = aVar.b(uVar.f306961g, videoTransPara, videoTransParaSa);
                    z16 = uVar.f306960f;
                    break;
                }
                i16++;
            }
        } else {
            m2.j("MicroMsg.SubCoreVideoControl", "it not busy time, try to calc c2c album default config.", null);
            iB = aVar.b(null, videoTransPara, videoTransParaSa);
            z16 = true;
        }
        if (iB <= 0) {
            videoTransParaSa = sa(videoTransPara.f66757h);
        } else {
            videoTransParaSa.f66765s = false;
        }
        Ca(videoTransParaSa, 1);
        if (z16) {
            g0.INSTANCE.idkeyStat(422L, 2L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(422L, 1L, 1L, false);
        }
        int iQ1 = x8.q1((Integer) ql3.f.u(videoTransParaSa.f66756g / 1000, new int[]{TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE, 544, 800, 1200, 1600}, 3, 8));
        g0.INSTANCE.idkeyStat(422L, iQ1, 1L, false);
        m2.j("MicroMsg.SubCoreVideoControl", "get c2c album para cost %d rpt %d. bitrate %d new para %s, original para %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(iQ1), Integer.valueOf(iB), videoTransParaSa, videoTransPara);
        return videoTransParaSa;
    }

    public VideoTransPara Ia() {
        boolean z16;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f306937g == null) {
            this.f306937g = ob("C2CRecordVideoConfig");
        }
        VideoTransPara videoTransPara = null;
        if (this.f306937g != null) {
            int i16 = 0;
            while (true) {
                u[] uVarArr = this.f306937g;
                if (i16 >= uVarArr.length) {
                    break;
                }
                u uVar = uVarArr[i16];
                if (uVar != null && uVar.c()) {
                    m2.j("MicroMsg.SubCoreVideoControl", "it busy time, try to get c2c Record config.", null);
                    videoTransPara = uVar.b(0);
                    z16 = uVar.f306960f;
                    break;
                }
                i16++;
            }
        } else {
            z16 = true;
        }
        if (videoTransPara == null) {
            videoTransPara = new VideoTransPara();
            videoTransPara.f66765s = true;
            videoTransPara.f66753d = TAVPlayer.VIDEO_PLAYER_WIDTH;
            videoTransPara.f66754e = TAVPlayer.VIDEO_PLAYER_HEIGHT;
            videoTransPara.f66755f = 30;
            videoTransPara.f66756g = 1200000;
            videoTransPara.f66759m = 10;
            videoTransPara.f66760n = 64000;
            videoTransPara.f66763q = 2;
            videoTransPara.f66764r = 1;
            videoTransPara.f66762p = 1;
        }
        videoTransPara.f66761o = 44100;
        videoTransPara.f66759m = 10;
        Ca(videoTransPara, 1);
        videoTransPara.f66757h = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.mmc2c_record_sight_max_timelength_new, 15);
        if (z16) {
            g0.INSTANCE.idkeyStat(422L, 12L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(422L, 11L, 1L, false);
        }
        int iQ1 = x8.q1((Integer) ql3.f.u(videoTransPara.f66756g / 1000, new int[]{TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE, 544, 800, 1200, 1600}, 13, 18));
        g0.INSTANCE.idkeyStat(422L, iQ1, 1L, false);
        m2.j("MicroMsg.SubCoreVideoControl", "get c2c record para cost %d. %s rpt %d", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), videoTransPara, Integer.valueOf(iQ1));
        return videoTransPara;
    }

    public VideoTransPara Ma() {
        int i16;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f306946s == null) {
            this.f306946s = ob("FinderPublishVideoConfig");
        }
        VideoTransPara videoTransParaYa = null;
        if (this.f306946s != null) {
            int i17 = 0;
            while (true) {
                u[] uVarArr = this.f306946s;
                if (i17 < uVarArr.length) {
                    u uVar = uVarArr[i17];
                    if (uVar != null && uVar.c()) {
                        m2.j("MicroMsg.SubCoreVideoControl", "it busy time, try to get story Record config.", null);
                        videoTransParaYa = uVar.a(0);
                        break;
                    }
                    i17++;
                } else {
                    break;
                }
            }
        }
        if (videoTransParaYa == null) {
            videoTransParaYa = ya();
        }
        if (m2.g() <= 1 && (i16 = a3.f181960a.getSharedPreferences("finder_config_sp_key", 0).getInt("SWITCH_POST_VIDEO_RATE", -1)) > 0) {
            videoTransParaYa.f66756g = i16;
        }
        videoTransParaYa.f66761o = 44100;
        videoTransParaYa.f66766t = TAVPlayer.VIDEO_PLAYER_WIDTH;
        Ca(videoTransParaYa, 4);
        videoTransParaYa.f66757h = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ultron_album_video_max_duration_android, 60);
        videoTransParaYa.f66758i = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ultron_album_video_min_duration_android, 1);
        m2.j("MicroMsg.SubCoreVideoControl", "get finder record para cost %d. %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), videoTransParaYa);
        return videoTransParaYa;
    }

    public VideoTransPara Na() {
        int i16;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f306945r == null) {
            this.f306945r = ob("FinderRecordVideoConfig");
        }
        VideoTransPara videoTransParaYa = null;
        if (this.f306945r != null) {
            int i17 = 0;
            while (true) {
                u[] uVarArr = this.f306945r;
                if (i17 < uVarArr.length) {
                    u uVar = uVarArr[i17];
                    if (uVar != null && uVar.c()) {
                        m2.j("MicroMsg.SubCoreVideoControl", "it busy time, try to get story Record config.", null);
                        videoTransParaYa = uVar.a(0);
                        break;
                    }
                    i17++;
                } else {
                    break;
                }
            }
        }
        if (videoTransParaYa == null) {
            videoTransParaYa = ya();
        }
        if (m2.g() <= 1 && (i16 = a3.f181960a.getSharedPreferences("finder_config_sp_key", 0).getInt("SWITCH_POST_VIDEO_RATE", -1)) > 0) {
            videoTransParaYa.f66756g = i16;
        }
        videoTransParaYa.f66761o = 44100;
        videoTransParaYa.f66766t = TAVPlayer.VIDEO_PLAYER_WIDTH;
        Ca(videoTransParaYa, 4);
        videoTransParaYa.f66757h = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ultron_record_video_max_duration_android, 60);
        videoTransParaYa.f66758i = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ultron_record_video_min_duration_android, 1);
        m2.j("MicroMsg.SubCoreVideoControl", "get finder record para cost %d. %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), videoTransParaYa);
        return videoTransParaYa;
    }

    public VideoTransPara Pa(int i16) {
        VideoTransPara videoTransPara;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f306948u == null) {
            if (i16 == 1) {
                this.f306948u = ob("GameRecordBigVideoConfig");
            } else {
                this.f306948u = ob("GameRecordVideoConfig");
            }
        }
        VideoTransPara videoTransParaB = null;
        if (this.f306948u != null) {
            int i17 = 0;
            while (true) {
                u[] uVarArr = this.f306948u;
                if (i17 < uVarArr.length) {
                    u uVar = uVarArr[i17];
                    if (uVar != null && uVar.c()) {
                        m2.j("MicroMsg.SubCoreVideoControl", "it busy time, try to get game Record config.", null);
                        videoTransParaB = uVar.b(0);
                        break;
                    }
                    i17++;
                } else {
                    break;
                }
            }
        }
        if (videoTransParaB == null) {
            if (i16 == 1) {
                videoTransPara = new VideoTransPara();
                videoTransPara.f66765s = true;
                videoTransPara.f66753d = 1080;
                videoTransPara.f66754e = 1920;
                videoTransPara.f66755f = 30;
                videoTransPara.f66756g = 3500000;
                videoTransPara.f66759m = 10;
                videoTransPara.f66760n = 48000;
                videoTransPara.f66763q = 2;
                videoTransPara.f66764r = 1;
                videoTransPara.f66757h = 60;
                videoTransPara.f66762p = 1;
            } else {
                videoTransPara = new VideoTransPara();
                videoTransPara.f66765s = true;
                videoTransPara.f66753d = 1080;
                videoTransPara.f66754e = 1920;
                videoTransPara.f66755f = 30;
                videoTransPara.f66756g = 3500000;
                videoTransPara.f66759m = 10;
                videoTransPara.f66760n = 48000;
                videoTransPara.f66763q = 2;
                videoTransPara.f66764r = 1;
                videoTransPara.f66757h = 60;
                videoTransPara.f66762p = 1;
            }
            videoTransParaB = videoTransPara;
        }
        videoTransParaB.f66761o = 44100;
        videoTransParaB.f66759m = 10;
        videoTransParaB.f66766t = 288;
        Ca(videoTransParaB, 1);
        m2.j("MicroMsg.SubCoreVideoControl", "get game record para cost %d. %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), videoTransParaB);
        return videoTransParaB;
    }

    public VideoTransPara Ra() {
        VideoTransPara videoTransParaBa;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z17 = true;
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_video_control_immediate_effect, true);
        if (this.f306942o == null || zNa) {
            ((l4) ((h4) n0.c(h4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("enableSnsVideoImproveQuality", "com.tencent.mm.feature.sns.SnsConfigService");
            boolean zA = fz3.f.f234401a.a();
            SnsMethodCalculate.markEndTimeMs("enableSnsVideoImproveQuality", "com.tencent.mm.feature.sns.SnsConfigService");
            if (zA) {
                ((l4) ((h4) n0.c(h4.class))).getClass();
                SnsMethodCalculate.markStartTimeMs("snsAlbumVideoImproveParams", "com.tencent.mm.feature.sns.SnsConfigService");
                SnsMethodCalculate.markStartTimeMs("getSnsAlbumImproveVideoEditParams", "com.tencent.mm.plugin.sns.ui.improve.config.SnsVideoConfig");
                String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_sns_video_improve_album_param, "", true);
                kotlin.jvm.internal.o.f(strFa, "getExpt(...)");
                SnsMethodCalculate.markEndTimeMs("getSnsAlbumImproveVideoEditParams", "com.tencent.mm.plugin.sns.ui.improve.config.SnsVideoConfig");
                SnsMethodCalculate.markEndTimeMs("snsAlbumVideoImproveParams", "com.tencent.mm.feature.sns.SnsConfigService");
                m2.j("MicroMsg.SubCoreVideoControl", "getSnsAlbumVideoPara go to get improveExptParams: %s", strFa);
                this.f306942o = sb(strFa);
            } else {
                this.f306942o = ob("SnsAlbumVideoConfig");
            }
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(this.f306942o == null);
            objArr[1] = Boolean.valueOf(zNa);
            m2.j("MicroMsg.SubCoreVideoControl", "snsAlbumControl is null:[%b] enable:[%b]", objArr);
        }
        if (this.f306942o != null) {
            int i16 = 0;
            while (true) {
                u[] uVarArr = this.f306942o;
                if (i16 >= uVarArr.length) {
                    break;
                }
                u uVar = uVarArr[i16];
                if (uVar != null) {
                    m2.j("MicroMsg.SubCoreVideoControl", "index:%d content:%s", Integer.valueOf(i16), uVar.toString());
                }
                if (uVar != null && uVar.c()) {
                    m2.j("MicroMsg.SubCoreVideoControl", "index:%d,it busy time, try to get sns album config.", Integer.valueOf(i16));
                    videoTransParaBa = uVar.b(0);
                    z17 = uVar.f306960f;
                    break;
                }
                i16++;
            }
            videoTransParaBa = null;
        } else {
            videoTransParaBa = null;
        }
        if (videoTransParaBa == null) {
            videoTransParaBa = Ba();
        }
        videoTransParaBa.f66761o = 44100;
        videoTransParaBa.f66759m = 10;
        videoTransParaBa.f66766t = 288;
        videoTransParaBa.f66757h = Sa(d0.clicfg_sns_album_sight_max_timelength, 30);
        Ca(videoTransParaBa, 2);
        if (z17) {
            g0.INSTANCE.idkeyStat(422L, 22L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(422L, 21L, 1L, false);
        }
        int iQ1 = x8.q1((Integer) ql3.f.u(videoTransParaBa.f66756g / 1000, new int[]{TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE, 544, 800, 1200, 1600}, 23, 28));
        g0.INSTANCE.idkeyStat(422L, iQ1, 1L, false);
        m2.j("MicroMsg.SubCoreVideoControl", "get sns album para cost %d. %s rpt %d ", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), videoTransParaBa, Integer.valueOf(iQ1));
        return videoTransParaBa;
    }

    public final int Sa(b0 b0Var, int i16) {
        ((t4) ((p4) n0.c(p4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("is5minVideoOpen", "com.tencent.mm.feature.sns.SnsFeatureService");
        boolean zQ = fz3.d.f234378a.q(true);
        SnsMethodCalculate.markEndTimeMs("is5minVideoOpen", "com.tencent.mm.feature.sns.SnsFeatureService");
        if (zQ) {
            return 300;
        }
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(b0Var, i16);
    }

    public VideoTransPara Ta() {
        boolean z16;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f306938h == null) {
            this.f306938h = ob("SnsRecordVideoConfig");
        }
        VideoTransPara videoTransParaBa = null;
        if (this.f306938h != null) {
            int i16 = 0;
            while (true) {
                u[] uVarArr = this.f306938h;
                if (i16 >= uVarArr.length) {
                    break;
                }
                u uVar = uVarArr[i16];
                if (uVar != null && uVar.c()) {
                    m2.j("MicroMsg.SubCoreVideoControl", "it busy time, try to get sns Record config.", null);
                    videoTransParaBa = uVar.b(0);
                    z16 = uVar.f306960f;
                    break;
                }
                i16++;
            }
        } else {
            z16 = true;
        }
        if (videoTransParaBa == null) {
            videoTransParaBa = Ba();
        }
        videoTransParaBa.f66761o = 44100;
        videoTransParaBa.f66759m = 10;
        videoTransParaBa.f66766t = 288;
        videoTransParaBa.f66757h = Sa(d0.clicfg_sns_record_sight_max_timelength, 30);
        Ca(videoTransParaBa, 2);
        if (z16) {
            g0.INSTANCE.idkeyStat(422L, 32L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(422L, 31L, 1L, false);
        }
        int iQ1 = x8.q1((Integer) ql3.f.u(videoTransParaBa.f66756g / 1000, new int[]{TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE, 544, 800, 1200, 1600}, 33, 38));
        g0.INSTANCE.idkeyStat(422L, iQ1, 1L, false);
        m2.j("MicroMsg.SubCoreVideoControl", "get sns record para cost %d. %s rpt %d", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), videoTransParaBa, Integer.valueOf(iQ1));
        return videoTransParaBa;
    }

    public VideoTransPara cb() {
        VideoTransPara videoTransParaBa = null;
        m2.j("MicroMsg.SubCoreVideoControl", "getSnsTemplateVideoPara", null);
        boolean z16 = true;
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_video_control_immediate_effect, true);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f306939i == null || zNa) {
            this.f306939i = ob("SnsVideoTemplateVideoConfig");
        }
        if (this.f306939i != null) {
            int i16 = 0;
            while (true) {
                u[] uVarArr = this.f306939i;
                if (i16 < uVarArr.length) {
                    u uVar = uVarArr[i16];
                    if (uVar != null && uVar.c()) {
                        m2.j("MicroMsg.SubCoreVideoControl", "it busy time, try to get sns Record config.", null);
                        videoTransParaBa = uVar.b(0);
                        z16 = uVar.f306960f;
                        break;
                    }
                    i16++;
                } else {
                    break;
                }
            }
        }
        if (videoTransParaBa == null) {
            videoTransParaBa = Ba();
        }
        videoTransParaBa.f66761o = 44100;
        videoTransParaBa.f66759m = 10;
        videoTransParaBa.f66766t = 288;
        videoTransParaBa.f66757h = Sa(d0.clicfg_sns_maas_export_max_duration, 60);
        Ca(videoTransParaBa, 2);
        if (z16) {
            g0.INSTANCE.idkeyStat(422L, 32L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(422L, 31L, 1L, false);
        }
        int iQ1 = x8.q1((Integer) ql3.f.u(videoTransParaBa.f66756g / 1000, new int[]{TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE, 544, 800, 1200, 1600}, 33, 38));
        g0.INSTANCE.idkeyStat(422L, iQ1, 1L, false);
        m2.j("MicroMsg.SubCoreVideoControl", "get sns template para cost %d. %s rpt %d", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), videoTransParaBa, Integer.valueOf(iQ1));
        return videoTransParaBa;
    }

    public int fa(VideoTransPara videoTransPara) {
        if (videoTransPara == null) {
            return 0;
        }
        int i16 = videoTransPara.f66757h;
        if (i16 != 10) {
            return i16;
        }
        return 1;
    }

    public VideoTransPara hb() {
        boolean z16;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f306944q == null) {
            this.f306944q = ob("StoryRecordVideoConfig");
        }
        VideoTransPara videoTransPara = null;
        if (this.f306944q != null) {
            int i16 = 0;
            while (true) {
                u[] uVarArr = this.f306944q;
                if (i16 >= uVarArr.length) {
                    break;
                }
                u uVar = uVarArr[i16];
                if (uVar != null && uVar.c()) {
                    m2.j("MicroMsg.SubCoreVideoControl", "it busy time, try to get story Record config.", null);
                    videoTransPara = uVar.b(0);
                    z16 = uVar.f306960f;
                    break;
                }
                i16++;
            }
        } else {
            z16 = true;
        }
        if (videoTransPara == null) {
            videoTransPara = new VideoTransPara();
            videoTransPara.f66765s = true;
            videoTransPara.f66753d = TAVExporter.VIDEO_EXPORT_WIDTH;
            videoTransPara.f66754e = 1280;
            videoTransPara.f66755f = 30;
            videoTransPara.f66756g = 3500000;
            videoTransPara.f66759m = 10;
            videoTransPara.f66760n = 48000;
            videoTransPara.f66763q = 2;
            videoTransPara.f66764r = 1;
            videoTransPara.f66762p = 1;
        }
        videoTransPara.f66761o = 44100;
        videoTransPara.f66759m = 10;
        videoTransPara.f66766t = -1;
        Ca(videoTransPara, 3);
        if (videoTransPara.f66757h <= 0) {
            videoTransPara.f66757h = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_story_capture_duration, 15);
        }
        if (z16) {
            g0.INSTANCE.idkeyStat(422L, 32L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(422L, 31L, 1L, false);
        }
        int iQ1 = x8.q1((Integer) ql3.f.u(videoTransPara.f66756g / 1000, new int[]{TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE, 544, 800, 1200, 1600}, 33, 38));
        g0.INSTANCE.idkeyStat(422L, iQ1, 1L, false);
        m2.j("MicroMsg.SubCoreVideoControl", "get story record para cost %d. %s rpt %d", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), videoTransPara, Integer.valueOf(iQ1));
        return videoTransPara;
    }

    public byte[] lb() {
        if (x8.M0(this.f306935e)) {
            try {
                String str = "{\"WXVer\":" + lf.f366626g + "}";
                this.f306935e = str.getBytes(rv.f32703b);
                m2.j("MicroMsg.SubCoreVideoControl", "get weixin video meta %s", str);
            } catch (Exception e16) {
                m2.e("MicroMsg.SubCoreVideoControl", "get weixin meta error %s ", e16.toString());
            }
        }
        return this.f306935e;
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0085: MOVE (r4 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:75:0x0085 */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00c4 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean ma(java.lang.String r19) throws java.lang.Throwable {
        /*
            r18 = this;
            r1 = r18
            r2 = r19
            java.lang.String r3 = "MicroMsg.SubCoreVideoControl"
            ez0.b r0 = r1.f306936f
            if (r0 != 0) goto L11
            ez0.b r0 = new ez0.b
            r0.<init>()
            r1.f306936f = r0
        L11:
            ez0.b r0 = r1.f306936f
            r4 = -1
            r0.f224634b = r4
            r4 = 0
            r0.f224635c = r4
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r5 = android.os.SystemClock.elapsedRealtime()
            ez0.b r0 = r1.f306936f
            long r7 = r0.a(r2)
            r9 = 0
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r9 = 0
            if (r0 > 0) goto L2e
            return r9
        L2e:
            com.tencent.mm.vfs.z7 r0 = com.tencent.mm.vfs.z7.a(r19)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            java.io.RandomAccessFile r10 = com.tencent.mm.vfs.w6.B(r0, r9)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            r10.seek(r7)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            r0 = 8
            byte[] r11 = new byte[r0]     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            int r12 = ez0.a.f224628v     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            ez0.a r12 = ez0.c.b(r10, r11, r12)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            r13 = r4
        L44:
            if (r12 == 0) goto L63
            int r13 = mu0.r.f306933x     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            ez0.a r13 = ez0.c.b(r10, r11, r13)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            if (r13 == 0) goto L4f
            goto L63
        L4f:
            long r14 = r12.f224632d     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            long r16 = r12.a()     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            long r14 = r14 + r16
            r10.seek(r14)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            int r12 = ez0.a.f224628v     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            ez0.a r12 = ez0.c.b(r10, r11, r12)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            goto L44
        L61:
            r0 = move-exception
            goto L8b
        L63:
            if (r13 == 0) goto L9e
            long r11 = r13.a()     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            int r11 = (int) r11     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            int r11 = r11 - r0
            byte[] r0 = new byte[r11]     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            long r11 = r13.f224632d     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            r13 = 8
            long r11 = r11 + r13
            r10.seek(r11)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            int r11 = r10.read(r0)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            if (r11 <= 0) goto L9e
            java.lang.String r11 = new java.lang.String     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            java.lang.String r12 = "UTF-8"
            r11.<init>(r0, r12)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L84
            r4 = r11
            goto L9e
        L84:
            r0 = move-exception
            r4 = r10
            goto Lc5
        L87:
            r0 = move-exception
            goto Lc5
        L89:
            r0 = move-exception
            r10 = r4
        L8b:
            java.lang.String r11 = "check is wx meta error %s %s"
            r12 = 2
            java.lang.Object[] r12 = new java.lang.Object[r12]     // Catch: java.lang.Throwable -> L84
            r12[r9] = r2     // Catch: java.lang.Throwable -> L84
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L84
            r13 = 1
            r12[r13] = r0     // Catch: java.lang.Throwable -> L84
            com.tencent.mm.sdk.platformtools.m2.e(r3, r11, r12)     // Catch: java.lang.Throwable -> L84
            if (r10 == 0) goto La1
        L9e:
            r10.close()     // Catch: java.io.IOException -> La1
        La1:
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            long r7 = android.os.SystemClock.elapsedRealtime()
            long r7 = r7 - r5
            java.lang.Long r5 = java.lang.Long.valueOf(r7)
            java.lang.Object[] r0 = new java.lang.Object[]{r4, r0, r5, r2}
            java.lang.String r2 = "check is wx meta dscp %s moov %d cost %d %s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r0)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r0 != 0) goto Lc4
            java.lang.String r0 = "WXVer"
            boolean r0 = r4.contains(r0)
            return r0
        Lc4:
            return r9
        Lc5:
            if (r4 == 0) goto Lca
            r4.close()     // Catch: java.io.IOException -> Lca
        Lca:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: mu0.r.ma(java.lang.String):boolean");
    }

    public final u[] ob(String str) {
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d(str);
        if (x8.K0(strD)) {
            m2.j("MicroMsg.SubCoreVideoControl", "key %s config is null", str);
            return null;
        }
        m2.j("MicroMsg.SubCoreVideoControl", "%s=%s ", str, strD);
        return sb(strD);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        this.f306937g = null;
        this.f306949v = null;
        this.f306938h = null;
        this.f306942o = null;
    }

    public final VideoTransPara sa(int i16) {
        VideoTransPara videoTransPara = new VideoTransPara();
        videoTransPara.f66765s = true;
        videoTransPara.f66759m = 1;
        videoTransPara.f66760n = 48000;
        videoTransPara.f66763q = 2;
        videoTransPara.f66764r = 1;
        videoTransPara.f66762p = 1;
        if (i16 <= 120) {
            videoTransPara.f66755f = 30;
            videoTransPara.f66753d = TAVPlayer.VIDEO_PLAYER_WIDTH;
            videoTransPara.f66754e = TAVPlayer.VIDEO_PLAYER_HEIGHT;
            videoTransPara.f66756g = 1200000;
        } else {
            videoTransPara.f66755f = 24;
            videoTransPara.f66753d = v2helper.VOIP_ENC_HEIGHT_LV1;
            videoTransPara.f66754e = 640;
            videoTransPara.f66756g = 544000;
        }
        return videoTransPara;
    }

    public final u[] sb(String str) {
        if (!str.startsWith("[")) {
            str = "[".concat(str);
        }
        if (!str.endsWith("]")) {
            str = str.concat("]");
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            u[] uVarArr = new u[length];
            for (int i16 = 0; i16 < length; i16++) {
                uVarArr[i16] = vb(jSONArray.getJSONObject(i16));
            }
            return uVarArr;
        } catch (Exception e16) {
            m2.e("MicroMsg.SubCoreVideoControl", "parse Configs error : " + e16.toString(), null);
            return null;
        }
    }

    public final u vb(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray;
        String str;
        PInt pInt;
        PInt pInt2;
        String str2;
        String str3 = "dura";
        u uVar = new u();
        try {
            String str4 = "";
            String string = jSONObject.isNull("time") ? "" : jSONObject.getString("time");
            String string2 = jSONObject.getString("abr");
            String string3 = jSONObject.getString("intval");
            String string4 = jSONObject.getString("prof");
            String string5 = jSONObject.getString("preset");
            String string6 = jSONObject.isNull("stepbr") ? "0" : jSONObject.getString("stepbr");
            int i16 = jSONObject.has("codec") ? jSONObject.getInt("codec") : -1;
            m2.j("MicroMsg.SubCoreVideoControl", "busy time %s audio bitrate %s iframe %s profile %s preset %s stepbr %s codec %d", string, string2, string3, string4, string5, string6, Integer.valueOf(i16));
            uVar.f306955a = string;
            int iO = x8.O(string2, 0);
            uVar.f306956b = iO;
            uVar.f306956b = iO == 0 ? 64000 : iO * 1000;
            uVar.f306957c = x8.O(string3, 10);
            uVar.f306958d = x8.O(string4, 2);
            uVar.f306959e = x8.O(string5, 1);
            uVar.f306960f = x8.O(string6, 0) >= 1;
            uVar.f306962h = i16;
            JSONArray jSONArray2 = jSONObject.getJSONArray("conf");
            ArrayList arrayList = new ArrayList();
            PInt pInt3 = new PInt();
            PInt pInt4 = new PInt();
            PInt pInt5 = new PInt();
            PInt pInt6 = new PInt();
            PInt pInt7 = new PInt();
            PInt pInt8 = new PInt();
            int length = jSONArray2.length();
            int i17 = 0;
            while (i17 < length) {
                JSONObject jSONObject2 = jSONArray2.getJSONObject(i17);
                if (Db(!jSONObject2.isNull(str3) ? jSONObject2.getString(str3) : str4, jSONObject2.getString("wh"), jSONObject2.getString(V2TXJSAdapterConstants.PUSHER_KEY_FPS), jSONObject2.getString("vbr"), pInt3, pInt4, pInt5, pInt6, pInt7, pInt8)) {
                    int i18 = pInt3.value;
                    jSONArray = jSONArray2;
                    int i19 = pInt4.value;
                    str = str3;
                    int i26 = pInt5.value;
                    pInt = pInt3;
                    int i27 = pInt6.value;
                    pInt2 = pInt4;
                    int i28 = pInt7.value;
                    str2 = str4;
                    int i29 = pInt8.value;
                    arrayList.add(new v(i18, i19, i26, i27, i28, i29, i29));
                } else {
                    jSONArray = jSONArray2;
                    str = str3;
                    pInt = pInt3;
                    pInt2 = pInt4;
                    str2 = str4;
                }
                i17++;
                jSONArray2 = jSONArray;
                str3 = str;
                pInt3 = pInt;
                pInt4 = pInt2;
                str4 = str2;
            }
            Collections.sort(arrayList);
            if (arrayList.size() >= 2 && !uVar.f306960f) {
                int i36 = ((v) arrayList.get(0)).f306969m;
                for (int i37 = 1; i37 < arrayList.size(); i37++) {
                    v vVar = (v) arrayList.get(i37);
                    vVar.f306968i = i36;
                    i36 = vVar.f306969m;
                }
            }
            v[] vVarArr = new v[arrayList.size()];
            uVar.f306961g = vVarArr;
            arrayList.toArray(vVarArr);
            return uVar;
        } catch (Exception e16) {
            m2.e("MicroMsg.SubCoreVideoControl", "parseJsonObject error : " + e16.toString(), null);
            return null;
        }
    }

    public final VideoTransPara ya() {
        VideoTransPara videoTransPara = new VideoTransPara();
        videoTransPara.f66765s = true;
        videoTransPara.f66753d = 1072;
        videoTransPara.f66754e = (int) ((1072 * 3.5f) / 3.0d);
        videoTransPara.f66755f = 30;
        videoTransPara.f66756g = 2000000;
        videoTransPara.f66759m = 1;
        videoTransPara.f66760n = EncoderWriter.OUTPUT_AUDIO_BIT_RATE;
        videoTransPara.f66763q = 2;
        videoTransPara.f66764r = 1;
        videoTransPara.f66762p = 1;
        return videoTransPara;
    }
}
