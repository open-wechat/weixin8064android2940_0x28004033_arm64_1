package gb0;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.modelvideo.APIVideoTransPara;
import com.tencent.mm.pluginsdk.model.t2;

@cv4.b
/* loaded from: classes10.dex */
public final class v0 extends bv4.w implements dp4.n {
    public int aa(String inputPath, String outputPath, APIVideoTransPara videoParam, boolean z16) {
        kotlin.jvm.internal.o.g(inputPath, "inputPath");
        kotlin.jvm.internal.o.g(outputPath, "outputPath");
        kotlin.jvm.internal.o.g(videoParam, "videoParam");
        VideoTransPara videoTransPara = new VideoTransPara();
        videoTransPara.f66753d = videoParam.f67501d;
        videoTransPara.f66754e = videoParam.f67502e;
        videoTransPara.f66755f = videoParam.f67503f;
        videoTransPara.f66756g = videoParam.f67504g;
        videoTransPara.f66757h = videoParam.f67505h;
        videoTransPara.f66759m = videoParam.f67507m;
        videoTransPara.f66760n = videoParam.f67508n;
        videoTransPara.f66761o = videoParam.f67509o;
        videoTransPara.f66763q = videoParam.f67511q;
        videoTransPara.f66764r = videoParam.f67512r;
        videoTransPara.f66765s = videoParam.f67513s;
        videoTransPara.f66766t = videoParam.f67514t;
        videoTransPara.f66767u = videoParam.f67515u;
        videoTransPara.f66768v = videoParam.f67516v;
        videoTransPara.f66769w = videoParam.f67517w;
        videoTransPara.f66770x = videoParam.f67518x;
        videoTransPara.f66771y = videoParam.f67519y;
        videoTransPara.f66772z = videoParam.f67520z;
        videoTransPara.A = videoParam.A;
        videoTransPara.B = videoParam.B;
        videoTransPara.C = videoParam.C;
        videoTransPara.D = videoParam.D;
        videoTransPara.E = videoParam.E;
        videoTransPara.F = videoParam.F;
        videoTransPara.G = videoParam.G;
        videoTransPara.H = videoParam.H;
        videoTransPara.I = videoParam.I;
        videoTransPara.f66762p = videoParam.f67510p;
        videoTransPara.f66752J = videoParam.f67500J;
        videoTransPara.K = videoParam.K;
        videoTransPara.f66758i = videoParam.f67506i;
        return t2.c(inputPath, outputPath, videoTransPara, z16, null);
    }
}
