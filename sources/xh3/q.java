package xh3;

import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes13.dex */
public final class q extends pj0.d {

    /* renamed from: f */
    public g f423891f;

    /* renamed from: g */
    public CaptureDataManager$CaptureVideoNormalModel f423892g;

    /* renamed from: h */
    public int f423893h;

    public q(g editorData, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) {
        kotlin.jvm.internal.o.g(editorData, "editorData");
        this.f423891f = editorData;
        this.f423892g = captureDataManager$CaptureVideoNormalModel;
    }

    @Override // pj0.d
    public void a() {
        if (v.f423899c) {
            m2.j("MicroMsg.mix_background.VideoMixHandler", "running forground task", null);
            b(pj0.u.f327776h);
        } else {
            ((t0) t0.f344539d).h(new o(this), "VideoMixHandler");
        }
    }

    @Override // pj0.d
    public String d() {
        return "mixTask_" + this.f423891f.field_taskId;
    }
}
