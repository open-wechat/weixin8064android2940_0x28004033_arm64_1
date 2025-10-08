package gb0;

import android.os.SystemClock;
import aw0.s2;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.TPOptionalID;

@cv4.b
/* loaded from: classes10.dex */
public class z0 extends bv4.w implements hb0.m0 {
    /* JADX WARN: Removed duplicated region for block: B:113:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean aa(int r18) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gb0.z0.aa(int):boolean");
    }

    public int da(int i16, String str) {
        int i17 = mu0.r.f306933x;
        int i18 = 1;
        if (i16 != 0 && ((i16 == 1 || i16 == 2) && mu0.r.ga(3) && (!w6.k(str) || s2.b(str)))) {
            i18 = 2;
        }
        m2.j("MicroMsg.SubCoreVideoControl", "check story video format[%d]", Integer.valueOf(i18));
        return i18;
    }

    public VideoTransPara fa() {
        return mu0.r.Ka().Na();
    }

    public VideoTransPara ga() {
        boolean z16;
        mu0.r rVarKa = mu0.r.Ka();
        rVarKa.getClass();
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (rVarKa.f306950w == null) {
            rVarKa.f306950w = rVarKa.ob("NearbyRecordVideoConfig");
        }
        VideoTransPara videoTransParaBa = null;
        if (rVarKa.f306950w != null) {
            int i16 = 0;
            while (true) {
                mu0.u[] uVarArr = rVarKa.f306950w;
                if (i16 >= uVarArr.length) {
                    break;
                }
                mu0.u uVar = uVarArr[i16];
                if (uVar != null && uVar.c()) {
                    m2.j("MicroMsg.SubCoreVideoControl", "is busy time, try to get nearby record config.", null);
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
            videoTransParaBa = rVarKa.Ba();
        }
        videoTransParaBa.f66761o = 44100;
        videoTransParaBa.f66759m = 10;
        videoTransParaBa.f66766t = 288;
        rVarKa.Ca(videoTransParaBa, 2);
        if (videoTransParaBa.f66757h <= 0) {
            videoTransParaBa.f66757h = 10;
        }
        if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(422L, 32L, 1L, false);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(422L, 31L, 1L, false);
        }
        int iQ1 = x8.q1((Integer) ql3.f.u(videoTransParaBa.f66756g / 1000, new int[]{TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE, 544, 800, 1200, 1600}, 33, 38));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(422L, iQ1, 1L, false);
        m2.j("MicroMsg.SubCoreVideoControl", "get nearby record para cost %d. %s rpt %d", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), videoTransParaBa, Integer.valueOf(iQ1));
        return videoTransParaBa;
    }

    public VideoTransPara ma() {
        VideoTransPara videoTransParaBa;
        mu0.r rVarKa = mu0.r.Ka();
        rVarKa.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z17 = true;
        if (rVarKa.f306943p == null) {
            rVarKa.f306943p = rVarKa.ob("SnsAlbumLivePhotoConfig");
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(rVarKa.f306942o == null);
            m2.j("MicroMsg.SubCoreVideoControl", "getSnsAlbumLivePhotoPara is null:[%b]", objArr);
        }
        if (rVarKa.f306943p != null) {
            int i16 = 0;
            while (true) {
                mu0.u[] uVarArr = rVarKa.f306943p;
                if (i16 >= uVarArr.length) {
                    break;
                }
                mu0.u uVar = uVarArr[i16];
                if (uVar != null) {
                    m2.j("MicroMsg.SubCoreVideoControl", "getSnsAlbumLivePhotoPara >> index:%d content:%s", Integer.valueOf(i16), uVar.toString());
                }
                if (uVar != null && uVar.c()) {
                    m2.j("MicroMsg.SubCoreVideoControl", "getSnsAlbumLivePhotoPara >> index:%d,it busy time, try to get sns album config.", Integer.valueOf(i16));
                    videoTransParaBa = uVar.b(0);
                    z17 = uVar.f306960f;
                    break;
                }
                i16++;
            }
        } else {
            videoTransParaBa = null;
        }
        if (videoTransParaBa == null) {
            videoTransParaBa = rVarKa.Ba();
        }
        videoTransParaBa.f66761o = 44100;
        videoTransParaBa.f66759m = 10;
        videoTransParaBa.f66766t = 288;
        videoTransParaBa.f66757h = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_album_sight_max_timelength, 30);
        rVarKa.Ca(videoTransParaBa, 2);
        if (z17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(422L, 22L, 1L, false);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(422L, 21L, 1L, false);
        }
        int iQ1 = x8.q1((Integer) ql3.f.u(videoTransParaBa.f66756g / 1000, new int[]{TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE, 544, 800, 1200, 1600}, 23, 28));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(422L, iQ1, 1L, false);
        m2.j("MicroMsg.SubCoreVideoControl", "getSnsAlbumLivePhotoPara cost %d. %s rpt %d ", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), videoTransParaBa, Integer.valueOf(iQ1));
        return videoTransParaBa;
    }
}
