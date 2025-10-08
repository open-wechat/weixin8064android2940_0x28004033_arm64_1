package jw3;

import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.tavkit.component.TAVPlayer;
import iw1.d0;
import iw1.e0;
import lz.h;
import mu0.r;
import org.json.JSONObject;
import oy1.e;
import rg0.j1;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a */
    public static final a f284448a = new a();

    public final VideoTransPara a() {
        SnsMethodCalculate.markStartTimeMs("getCoverVideoParam", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
        VideoTransPara videoTransParaHb = r.Ka().hb();
        videoTransParaHb.f66766t = TAVPlayer.VIDEO_PLAYER_HEIGHT;
        videoTransParaHb.f66757h = 30;
        try {
            String strFa = ((e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_sns_cover_finder_video_config, "", true);
            m2.j("MicroMsg.SnsCoverConfig", "getCoverVideoParam:" + strFa, null);
            JSONObject jSONObject = new JSONObject(strFa);
            if (jSONObject.optInt("width", 0) > 0 && jSONObject.optInt("height", 0) > 0) {
                videoTransParaHb.f66753d = jSONObject.optInt("width", TAVExporter.VIDEO_EXPORT_WIDTH);
                videoTransParaHb.f66754e = jSONObject.optInt("height", 1280);
                if (jSONObject.optInt("thumbSize", 0) > 0) {
                    videoTransParaHb.f66766t = jSONObject.optInt("thumbSize", TAVPlayer.VIDEO_PLAYER_HEIGHT);
                }
                if (jSONObject.optInt("duration", 0) > 0) {
                    videoTransParaHb.f66757h = jSONObject.optInt("duration", 30);
                }
                SnsMethodCalculate.markEndTimeMs("getCoverVideoParam", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
                return videoTransParaHb;
            }
        } catch (Exception unused) {
            m2.e("MicroMsg.SnsCoverConfig", "getCoverImageParam get config error", null);
        }
        SnsMethodCalculate.markEndTimeMs("getCoverVideoParam", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
        return videoTransParaHb;
    }

    public final boolean b() {
        SnsMethodCalculate.markStartTimeMs("useNewVersion", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
        ((kz.a) ((h) n0.c(h.class))).da("xlab");
        boolean z16 = false;
        int iR = j1.u().d().r(y2.USERINFO_SNS_COVER_NEW_INT_SYNC, 0);
        if (iR == 1) {
            z16 = true;
        } else if (iR != 2) {
            boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_cover_enable, false);
            SnsMethodCalculate.markEndTimeMs("useNewVersion", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
            return zNa;
        }
        SnsMethodCalculate.markEndTimeMs("useNewVersion", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
        return z16;
    }
}
