package pz1;

import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.plugin.facedetect.views.FaceDetectView;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f331907d;

    /* renamed from: e */
    public final /* synthetic */ FaceDetectView f331908e;

    public p(FaceDetectView faceDetectView, String str) {
        this.f331908e = faceDetectView;
        this.f331907d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        x3.h(new o(this, s0.i(this.f331907d)));
    }
}
