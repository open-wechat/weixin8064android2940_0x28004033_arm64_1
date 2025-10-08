package ql2;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tavkit.component.TAVExporter;
import gb0.z0;
import hb0.m0;
import iw1.d0;
import iw1.e0;
import mu0.u;

/* loaded from: classes6.dex */
public final class s {

    /* renamed from: a */
    public static final s f338021a = new s();

    static {
        new o32.h("\u53d1\u8868\u76f8\u673a\u7ea2\u70b9\u91cd\u7f6e", p.f338018d);
        new o32.h("\u6e05\u9664\u5168\u5c4ftab\u7ea2\u70b9\u6807\u8bb0", g.f338009d).f316321p = "T5";
        new o32.h("\u6e05\u7406\u9996\u9875\u6587\u4ef6\u7f13\u5b58", k.f338013d);
        new o32.h("\u9644\u8fd1\u76f4\u64ad\u6e05\u7406\u9996\u9875\u6587\u4ef6\u7f13\u5b58", n.f338016d);
        new o32.h("\u6e05\u7406\u53d1\u8868\u961f\u5217", l.f338014d);
        new o32.h("\u67e5\u770bFinder\u7f13\u5b58\u5927\u5c0f", e.f338007d);
        new o32.h("\u63d2\u516510W\u6761\u5047session", m.f338015d);
        new o32.h("\u663e\u793a\u89c6\u9891\u7f16\u7801\u914d\u7f6e", r.f338020d);
        new o32.h("\u53cc\u51fb\u4e0e\u5c55\u5f00\u6559\u80b2/\u6536\u85cf\u7ea2\u70b9\u91cd\u7f6e", h.f338010d);
        new o32.h("\u6e05\u9664\u76f4\u64ad\u5e7f\u573a\u7684\u6ed1\u52a8\u5f15\u5bfc", o.f338017d).f316321p = "T5";
        new o32.h("\u8df3\u901a\u7528\u9009\u62e9\u5668\u9875\u9762", j.f338012d).f316321p = "T6";
        new o32.h("OPENSDK DEEPLINK\u5206\u4eab\u6d4b\u8bd5", q.f338019d);
        new o32.h("\u628a\u6240\u6709feed\u6539\u4e3a\u4ec5\u81ea\u5df1\u53ef\u89c1", i.f338011d);
        new o32.h("\u6e05\u7a7a\u901a\u77e5lastBuffer", f.f338008d);
    }

    public final VideoTransPara a() {
        int i16;
        int iCa = ((rj2.p) ((w00.e) n0.c(w00.e.class))).Ca();
        ((z0) ((m0) n0.c(m0.class))).getClass();
        mu0.r rVarKa = mu0.r.Ka();
        rVarKa.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (rVarKa.f306947t == null) {
            rVarKa.f306947t = rVarKa.ob("PublishMegaVideoConfig");
        }
        VideoTransPara videoTransParaYa = null;
        if (rVarKa.f306947t != null) {
            int i17 = 0;
            while (true) {
                u[] uVarArr = rVarKa.f306947t;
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
            videoTransParaYa = rVarKa.ya();
        }
        if (m2.g() <= 1 && (i16 = a3.f181960a.getSharedPreferences("finder_config_sp_key", 0).getInt("SWITCH_POST_VIDEO_RATE", -1)) > 0) {
            videoTransParaYa.f66756g = i16;
        }
        videoTransParaYa.f66761o = 44100;
        videoTransParaYa.f66766t = TAVExporter.VIDEO_EXPORT_WIDTH;
        rVarKa.Ca(videoTransParaYa, 4);
        videoTransParaYa.f66757h = iCa;
        videoTransParaYa.f66758i = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ultron_album_video_max_duration_android, 60);
        m2.j("MicroMsg.SubCoreVideoControl", "get finder record para cost %d. %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), videoTransParaYa);
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_finder_long_video_max_bitrate, 0);
        if (iSa > 0) {
            videoTransParaYa.f66756g = iSa;
        }
        return videoTransParaYa;
    }
}
