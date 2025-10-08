package nz1;

import android.graphics.RectF;
import com.tencent.mm.plugin.facedetect.FaceProNative;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectUI;
import com.tencent.mm.plugin.facedetect.views.FaceDetectDecorView;
import com.tencent.mm.plugin.facedetect.views.FaceDetectView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceDetectUI f315574d;

    public u(FaceDetectUI faceDetectUI) {
        this.f315574d = faceDetectUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int[] iArrEngineGetAllMotions = null;
        m2.j("MicroMsg.FaceDetectUI", "dismiss cover and start capture", null);
        a0 a0Var = this.f315574d.f94538i;
        synchronized (a0Var) {
            a0Var.f315552a = true;
        }
        a0 a0Var2 = this.f315574d.f94538i;
        synchronized (a0Var2) {
            m2.j("MicroMsg.FaceDetectUI", "toString: %s", a0Var2.toString());
            if (a0Var2.f315552a) {
                a0Var2.f315553b.f94543q.setVisibility(0);
            }
        }
        FaceDetectUI faceDetectUI = this.f315574d;
        if (com.tencent.mm.plugin.facedetect.model.b0.f94457d == null) {
            faceDetectUI.getClass();
            com.tencent.mm.plugin.facedetect.model.b0.f94457d = new com.tencent.mm.plugin.facedetect.model.b0();
        }
        com.tencent.mm.plugin.facedetect.model.b0 b0Var = com.tencent.mm.plugin.facedetect.model.b0.f94457d;
        faceDetectUI.f94537h = b0Var;
        b0Var.f94458a = 0;
        b0Var.f94459b = null;
        b0Var.f94460c = -1;
        FaceProNative faceProNative = com.tencent.mm.plugin.facedetect.model.y.INSTANCE.f94508d.f94510i.f94509a;
        if (faceProNative == null) {
            m2.e("MicroMsg.FaceDetectNativeManager", "hy: get all motion not init", null);
        } else {
            iArrEngineGetAllMotions = faceProNative.engineGetAllMotions();
        }
        b0Var.f94459b = iArrEngineGetAllMotions;
        b0Var.f94460c = iArrEngineGetAllMotions == null ? 0 : iArrEngineGetAllMotions.length;
        faceDetectUI.f94540n = true;
        FaceDetectView faceDetectView = faceDetectUI.f94544r;
        RectF rectF = new RectF(faceDetectUI.f94545s.getLeft(), faceDetectUI.f94545s.getTop(), faceDetectUI.f94545s.getRight(), faceDetectUI.f94545s.getBottom());
        FaceDetectDecorView faceDetectDecorView = faceDetectView.f94584e;
        faceDetectDecorView.getClass();
        Object[] objArr = new Object[2];
        objArr[0] = rectF.toString();
        RectF rectF2 = faceDetectDecorView.f94580g;
        objArr[1] = rectF2 == null ? "null" : rectF2.toString();
        m2.j("MicroMsg.FaceDetectDecorView", "hy: trigger showCover cover: %s, old: %s", objArr);
        faceDetectDecorView.f94578e = true;
        RectF rectF3 = faceDetectDecorView.f94580g;
        if (rectF3 == null || !rectF3.equals(rectF)) {
            faceDetectDecorView.f94580g = rectF;
            m2.j("MicroMsg.FaceDetectDecorView", "invalidate %s", rectF.toString());
            faceDetectDecorView.invalidate();
        }
        faceDetectUI.N6();
    }
}
