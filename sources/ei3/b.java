package ei3;

import android.content.Context;
import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView;
import com.tencent.mm.modelcontrol.VideoTransPara;

/* loaded from: classes13.dex */
public final class b implements jn0.a {

    /* renamed from: d */
    public VideoTransPara f221611d;

    /* renamed from: e */
    public final CameraPreviewGLSurfaceView f221612e;

    /* renamed from: f */
    public String f221613f;

    public b(VideoTransPara recordVideoTransPara, CameraPreviewGLSurfaceView previewPlugin, String videoPath) {
        kotlin.jvm.internal.o.g(recordVideoTransPara, "recordVideoTransPara");
        kotlin.jvm.internal.o.g(previewPlugin, "previewPlugin");
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        this.f221611d = recordVideoTransPara;
        this.f221612e = previewPlugin;
        this.f221613f = videoPath;
    }

    @Override // jn0.a
    public boolean c() {
        return false;
    }

    @Override // jn0.a
    public hn0.q getCameraPreviewView() {
        return this.f221612e;
    }

    @Override // jn0.a
    public Context getContext() {
        Context context = this.f221612e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }

    @Override // jn0.a
    public fn0.a getEncodeConfig() {
        return new a(this);
    }

    @Override // jn0.d
    public int getRecordScene() {
        return 9;
    }

    @Override // jn0.d
    public int getResolutionLimit() {
        return t.f221692e ? t.f221690c : this.f221611d.f66753d;
    }

    @Override // jn0.a
    public VideoTransPara getVideoTransPara() {
        VideoTransPara videoTransPara;
        if (t.f221692e && (videoTransPara = t.f221689b) != null) {
            int i16 = videoTransPara.f66753d;
            VideoTransPara videoTransPara2 = this.f221611d;
            if (i16 != videoTransPara2.f66753d || videoTransPara.f66754e != videoTransPara2.f66754e) {
                videoTransPara2.f66753d = i16;
                videoTransPara2.f66754e = videoTransPara.f66754e;
            }
        }
        return this.f221611d;
    }
}
