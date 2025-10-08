package pz1;

import android.hardware.Camera;
import com.tencent.mm.plugin.facedetect.model.n0;
import com.tencent.mm.plugin.facedetect.views.FaceDetectCameraView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class m implements d {

    /* renamed from: a, reason: collision with root package name */
    public n0 f331900a;

    /* renamed from: b, reason: collision with root package name */
    public final Camera.PreviewCallback f331901b = new j(this);

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.facedetect.model.u f331902c = new l(this);

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceDetectCameraView f331903d;

    public m(FaceDetectCameraView faceDetectCameraView, a aVar) {
        this.f331903d = faceDetectCameraView;
        this.f331900a = null;
        this.f331900a = new n0(faceDetectCameraView.getContext());
        faceDetectCameraView.f94564n = -1L;
        faceDetectCameraView.B = false;
    }

    public int a() {
        int i16;
        synchronized (this.f331903d.f94571u) {
            i16 = this.f331900a.f94483d.y;
        }
        return i16;
    }

    public int b() {
        int i16;
        synchronized (this.f331903d.f94571u) {
            i16 = this.f331900a.f94483d.x;
        }
        return i16;
    }

    public void c(long j16) {
        synchronized (this.f331903d.f94571u) {
            if (this.f331900a == null) {
                m2.s("MicroMsg.FaceDetectCameraView", "hy: camera is null. return", null);
                return;
            }
            m2.j("MicroMsg.FaceDetectCameraView", "hy: start capturing. tween: %d", Long.valueOf(j16));
            FaceDetectCameraView faceDetectCameraView = this.f331903d;
            faceDetectCameraView.f94563m = j16;
            if (faceDetectCameraView.f94569s) {
                m2.s("MicroMsg.FaceDetectCameraView", "hy: already scanning", null);
            } else {
                n0 n0Var = this.f331900a;
                if (n0Var == null || !n0Var.f94482c) {
                    m2.j("MicroMsg.FaceDetectCameraView", "hy: not previewed yet. wait", null);
                    this.f331903d.f94567q = true;
                } else {
                    m2.j("MicroMsg.FaceDetectCameraView", "hy: is previewing. directly start capture", null);
                    this.f331903d.f94567q = false;
                    com.tencent.mm.plugin.facedetect.model.v.b().a(this.f331902c);
                    this.f331903d.f94569s = true;
                }
            }
        }
    }
}
