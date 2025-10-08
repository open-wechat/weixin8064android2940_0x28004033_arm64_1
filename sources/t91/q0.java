package t91;

import android.util.SparseIntArray;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nk0.x f362686d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f362687e;

    public q0(nk0.x xVar, int i16) {
        this.f362686d = xVar;
        this.f362687e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        Integer num = (Integer) x0.K.get(this.f362686d.f312495b);
        o0 o0Var = (o0) x0.f362720J.get(num);
        m2.j("MicroMsg.MagicSclMBFrameBiz", "onCanvasIdAndFrameSetIdBind canvasId:" + this.f362687e + ", textureId:" + num + ", surfaceTexture:" + o0Var + ", canvasEventConsumer:" + x0.P, null);
        if (o0Var == null) {
            m2.e("MicroMsg.MagicSclMBFrameBiz", "mbFrameSurface is null, return", null);
            return;
        }
        int i16 = this.f362687e;
        j23.k kVar = x0.P;
        kotlin.jvm.internal.o.d(kVar);
        o0Var.f362672b = i16;
        o0Var.f362673c = kVar;
        j23.k kVar2 = x0.P;
        if (kVar2 != null) {
            ((p23.r0) kVar2).s(this.f362687e, (Surface) ((oh5.n) o0Var.f362674d).getValue(), 100, 100);
        }
        SparseIntArray sparseIntArray = x0.M;
        int i17 = this.f362687e;
        synchronized (sparseIntArray) {
            int iIndexOfKey = sparseIntArray.indexOfKey(i17);
            if (iIndexOfKey >= 0) {
                sparseIntArray.removeAt(iIndexOfKey);
                z16 = true;
            } else {
                z16 = false;
            }
        }
        if (z16) {
            m2.j("MicroMsg.MagicSclMBFrameBiz", "onCanvasIdAndFrameSetIdBind redraw for canvasId:" + this.f362687e, null);
            this.f362686d.f();
        }
    }
}
