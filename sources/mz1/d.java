package mz1;

import com.tencent.mm.plugin.facedetect.model.t0;
import com.tencent.mm.plugin.facedetect.service.FaceDetectProcessService;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t0 f307819d;

    /* renamed from: e */
    public final /* synthetic */ FaceDetectProcessService f307820e;

    public d(FaceDetectProcessService faceDetectProcessService, t0 t0Var) {
        this.f307820e = faceDetectProcessService;
        this.f307819d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.FaceDetectProcessService", "service do release out", null);
        x3.h(new c(this, this.f307820e.l()));
    }
}
