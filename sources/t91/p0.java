package t91;

import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class p0 implements ne.v {
    @Override // ne.v
    public boolean a(int i16, int i17, int i18, int i19) {
        return false;
    }

    @Override // ne.v
    public boolean b(int i16, int i17) {
        m2.j("MicroMsg.MagicSclMBFrameBiz", "onDestroyTexture engineId:" + i16 + " id:" + i17, null);
        x0.f362720J.remove(Integer.valueOf(i17));
        return true;
    }

    @Override // ne.v
    public boolean c(int i16, int i17, MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(motionEvent, "motionEvent");
        int[] iArr = new int[motionEvent.getPointerCount()];
        float[] fArr = new float[motionEvent.getPointerCount()];
        float[] fArr2 = new float[motionEvent.getPointerCount()];
        int pointerCount = motionEvent.getPointerCount();
        for (int i18 = 0; i18 < pointerCount; i18++) {
            iArr[i18] = motionEvent.getPointerId(i18);
            fArr[i18] = motionEvent.getX(i18);
            fArr2[i18] = motionEvent.getY(i18);
        }
        o0 o0Var = (o0) x0.f362720J.get(Integer.valueOf(i17));
        if (o0Var != null) {
            int action = motionEvent.getAction();
            int actionIndex = motionEvent.getActionIndex();
            long eventTime = motionEvent.getEventTime();
            j23.k kVar = o0Var.f362673c;
            if (kVar != null) {
                ((p23.r0) kVar).t(o0Var.f362672b, action, actionIndex, eventTime, iArr, fArr, fArr2);
            }
        }
        motionEvent.recycle();
        return true;
    }

    @Override // ne.v
    public SurfaceTexture d(int i16, int i17) {
        m2.j("MicroMsg.MagicSclMBFrameBiz", "onCreateTexture id:" + i17, null);
        Integer numValueOf = Integer.valueOf(i17);
        HashMap map = x0.f362720J;
        map.put(numValueOf, new o0());
        Object obj = map.get(Integer.valueOf(i17));
        kotlin.jvm.internal.o.d(obj);
        return ((o0) obj).f362671a;
    }
}
