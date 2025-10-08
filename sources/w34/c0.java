package w34;

import android.graphics.Canvas;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class c0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ d0 f388825d;

    public c0(d0 d0Var) {
        this.f388825d = d0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        Canvas canvasLockCanvas;
        float[] fArr;
        d0 d0Var = this.f388825d;
        float f16 = d0Var.f388841u;
        if (f16 >= d0Var.f388828e && f16 <= d0Var.f388829f && d0Var.f388832i != null && d0Var.f388831h != null && (canvasLockCanvas = d0Var.f388830g.lockCanvas()) != null && d0Var.f388835o != null) {
            canvasLockCanvas.setDrawFilter(d0Var.f388842v);
            float f17 = d0Var.f388841u;
            if (d0Var.f388845y == null) {
                float f18 = d0Var.f388829f;
                d0Var.f388845y = new float[]{f18, f18, f18, f18, f18};
            }
            int i16 = 0;
            while (true) {
                fArr = d0Var.f388845y;
                if (i16 >= fArr.length - 1) {
                    break;
                }
                int i17 = i16 + 1;
                fArr[i16] = fArr[i17];
                i16 = i17;
            }
            fArr[i16] = f17;
            float f19 = ((((fArr[0] + (fArr[1] * 4.0f)) + (fArr[2] * 6.0f)) + (fArr[3] * 4.0f)) + (fArr[4] * 1.0f)) / 16.0f;
            d0Var.f388840t = f19;
            int i18 = (int) f19;
            d0Var.f388835o.set(0, i18, d0Var.f388837q, d0Var.f388836p + i18);
            canvasLockCanvas.drawBitmap(d0Var.f388843w ? d0Var.f388832i : d0Var.f388831h, (Rect) null, d0Var.f388835o, d0Var.f388834n);
            d0Var.f388830g.unlockCanvasAndPost(canvasLockCanvas);
        }
        return d0Var.f388839s;
    }
}
