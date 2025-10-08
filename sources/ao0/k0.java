package ao0;

import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import dz0.a7;
import java.util.Map;
import kotlin.jvm.internal.m0;
import ph5.c1;

/* loaded from: classes6.dex */
public abstract class k0 {
    public static final Map a(VideoTransPara videoTransPara) {
        int i16;
        kotlin.jvm.internal.o.g(videoTransPara, "<this>");
        oh5.l[] lVarArr = new oh5.l[8];
        lVarArr[0] = new oh5.l("FPS", String.valueOf(videoTransPara.f66755f));
        lVarArr[1] = new oh5.l("Width", String.valueOf(videoTransPara.f66753d));
        lVarArr[2] = new oh5.l("Height", String.valueOf(videoTransPara.f66754e));
        lVarArr[3] = new oh5.l("VideoBitrate", String.valueOf(videoTransPara.f66756g));
        lVarArr[4] = new oh5.l("AudioBitrate", String.valueOf(videoTransPara.f66760n));
        int i17 = videoTransPara.f66759m;
        if (i17 <= 0) {
            i16 = 90;
        } else {
            int i18 = videoTransPara.f66755f;
            if (i18 <= 0) {
                i18 = 30;
            }
            i16 = i17 * i18;
        }
        lVarArr[5] = new oh5.l("GOP", String.valueOf(i16));
        lVarArr[6] = new oh5.l("CodecID", videoTransPara.A == 1 ? "HEVC" : "H264");
        lVarArr[7] = new oh5.l("Duration", String.valueOf(videoTransPara.f66757h));
        return m0.c(c1.j(lVarArr));
    }

    public static final VideoTransPara b(RecordConfigProvider recordConfigProvider, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(recordConfigProvider, "<this>");
        m00.k0 k0Var = (m00.k0) n0.c(m00.k0.class);
        VideoTransPara videoTransParaG1 = recordConfigProvider.f146462n;
        if (videoTransParaG1 == null) {
            if (z16) {
                ((a7) k0Var).getClass();
                videoTransParaG1 = a20.f118939a.f1();
            } else {
                ((a7) k0Var).getClass();
                videoTransParaG1 = a20.f118939a.g1();
            }
        }
        VideoTransPara videoTransPara = new VideoTransPara(videoTransParaG1);
        videoTransPara.f66757h = (int) (j16 / 1000);
        m00.k0 k0Var2 = (m00.k0) n0.c(m00.k0.class);
        float fMa = ((rj2.p) ((w00.e) n0.c(w00.e.class))).Ma();
        k0Var2.getClass();
        videoTransPara.C = (int) ((fMa / (1048576 * 1.0f)) * 0.38f);
        return videoTransPara;
    }
}
