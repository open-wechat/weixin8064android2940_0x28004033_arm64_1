package xm2;

import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;

/* loaded from: classes13.dex */
public final class x extends ei3.e {

    /* renamed from: o, reason: collision with root package name */
    public final String f425265o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(RecordConfigProvider configProvider, CameraPreviewGLSurfaceView previewPlugin) {
        super(configProvider, previewPlugin);
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        kotlin.jvm.internal.o.g(previewPlugin, "previewPlugin");
        this.f425265o = "Finder.FinderCameraContainerProcess";
        if (((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).Na()) {
            VideoTransPara videoTransPara = super.getVideoTransPara();
            ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
            a20 a20Var = a20.f118939a;
            videoTransPara.f66756g = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_high_record_bitrate, 10000000);
        }
    }

    @Override // ei3.e, jn0.a
    public boolean g() {
        boolean zC = c();
        String str = this.f425265o;
        boolean z16 = false;
        if (zC) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "useDaemonRecorder useCpuCrop false", null);
            kk3.f.f290926b = false;
            return false;
        }
        if (((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).Na() && this.f221619g.a()) {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "useDaemonRecorder useDaemonRecorder:" + z16 + ", FinderConfig.USE_DAEMON_RECORD:" + ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).Na(), null);
        kk3.f.f290926b = z16;
        return z16;
    }

    @Override // ei3.e, jn0.a
    public fn0.a getEncodeConfig() {
        return new v(this);
    }

    @Override // ei3.e, jn0.a
    public pm0.c getPreviewRenderer() {
        XEffectConfig xEffectConfig = this.f221616d.Q;
        if ((xEffectConfig.f178381e || xEffectConfig.f178382f) && this.f221622m == null) {
            this.f221622m = new xi3.b(6);
            this.f221623n = new xi3.a();
            xi3.b bVar = this.f221622m;
            if (bVar != null) {
                bVar.f424029y = new w(this);
            }
        }
        return super.getPreviewRenderer();
    }

    @Override // ei3.e, jn0.d
    public int getResolutionLimit() {
        return 2500;
    }

    @Override // ei3.e, jn0.a
    public VideoTransPara getVideoTransPara() {
        VideoTransPara videoTransPara = super.getVideoTransPara();
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_record_max_size, 1920);
        if (videoTransPara.f66753d > iSa || videoTransPara.f66754e > iSa) {
            String str = "getVideoTransPara, size to large, originWidth:" + videoTransPara.f66753d + ", originHeight:" + videoTransPara.f66754e + ", maxSize:" + iSa;
            String str2 = this.f425265o;
            com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
            int i16 = videoTransPara.f66754e;
            int i17 = videoTransPara.f66753d;
            float f16 = i16 / i17;
            if (i17 > i16) {
                videoTransPara.f66754e = (int) (iSa * f16);
                videoTransPara.f66753d = iSa;
            } else {
                videoTransPara.f66753d = (int) (iSa / f16);
                videoTransPara.f66754e = iSa;
            }
            videoTransPara.f66753d = s63.d.a(videoTransPara.f66753d);
            videoTransPara.f66754e = s63.d.a(videoTransPara.f66754e);
            com.tencent.mm.sdk.platformtools.m2.j(str2, "getVideoTransPara, do size crop, width:" + videoTransPara.f66753d + ", height:" + videoTransPara.f66754e + ", maxSize:" + iSa, null);
        }
        return videoTransPara;
    }
}
