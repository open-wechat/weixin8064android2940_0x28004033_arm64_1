package uz1;

import android.graphics.SurfaceTexture;
import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f377024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f377025e;

    public g(q qVar, SurfaceTexture surfaceTexture) {
        this.f377025e = qVar;
        this.f377024d = surfaceTexture;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            q.a(this.f377025e, this.f377024d);
            q qVar = this.f377025e;
            qVar.e(qVar.P);
            lq2.c.j("openCamera");
        } catch (Exception unused) {
            lq2.c.k("openCamera", -1);
            if (this.f377025e.G == 1) {
                return;
            }
            m2.j("MicroMsg.FaceReflectCam", "preview error", null);
            FaceActionUI faceActionUI = this.f377025e.f377056x;
            faceActionUI.getClass();
            ((t0) t0.f344539d).B(new sz1.b(faceActionUI));
        }
    }
}
