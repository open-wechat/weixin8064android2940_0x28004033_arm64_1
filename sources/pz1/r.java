package pz1;

import com.tencent.mm.plugin.facedetect.views.FaceDetectView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class r implements z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f331910a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FaceDetectView f331911b;

    public r(FaceDetectView faceDetectView, z zVar) {
        this.f331911b = faceDetectView;
        this.f331910a = zVar;
    }

    @Override // pz1.z
    public void a(int i16) {
        m2.j("MicroMsg.FaceDetectView", "hy: camera preview init done : %d", Integer.valueOf(i16));
        if (i16 == 0) {
            int i17 = FaceDetectView.f94582w;
            FaceDetectView faceDetectView = this.f331911b;
            faceDetectView.getClass();
            faceDetectView.c();
        }
        z zVar = this.f331910a;
        if (zVar != null) {
            zVar.a(i16);
        }
    }
}
