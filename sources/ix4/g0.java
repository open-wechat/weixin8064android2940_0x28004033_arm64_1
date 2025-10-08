package ix4;

import bv4.n0;
import c70.x2;
import com.tencent.mm.feature.performance.q1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;

/* loaded from: classes11.dex */
public abstract class g0 implements qi.e {
    @Override // qi.e
    public final void a(String sceneName, long[] jArr, int[] iArr, int[] iArr2, float f16, float f17, float f18) {
        Number numberValueOf;
        kotlin.jvm.internal.o.g(sceneName, "sceneName");
        if (iArr == null) {
            return;
        }
        int i16 = iArr[0];
        int i17 = iArr[1];
        int i18 = iArr[2];
        int i19 = iArr[3];
        int i26 = i17 + i18 + i19 + iArr[4];
        if (i26 == 0) {
            numberValueOf = Float.valueOf(0.0f);
        } else {
            float f19 = i26;
            numberValueOf = Double.valueOf(((i17 * 1.0f) / f19) + ((i18 * 14.0f) / f19) + ((i19 * 25.0f) / f19) + ((r4 * 60.0f) / f19));
        }
        if (m2.k()) {
            Objects.toString(numberValueOf);
        }
        e(sceneName, jArr, iArr, iArr2, f16, f17, f18, numberValueOf.floatValue());
    }

    @Override // qi.e
    public boolean b() {
        return false;
    }

    @Override // qi.e
    public int c() {
        return Integer.MAX_VALUE;
    }

    @Override // qi.e
    public int d() {
        return 0;
    }

    public abstract void e(String str, long[] jArr, int[] iArr, int[] iArr2, float f16, float f17, float f18, float f19);

    public final void f() {
        q1 q1Var = (q1) ((x2) n0.c(x2.class));
        ri.m mVar = q1Var.f63688d;
        if (mVar != null && mVar.f346037d) {
            q1Var.f63688d.l(this, true);
            return;
        }
        Object[] objArr = new Object[1];
        ri.m mVar2 = q1Var.f63688d;
        objArr[0] = mVar2 == null ? "null" : Boolean.valueOf(mVar2.f346037d);
        m2.s("FrameTraceService", "unregister failed, frameTrace=%s", objArr);
    }

    @Override // qi.e
    public String getName() {
        return "";
    }
}
