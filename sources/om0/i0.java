package om0;

import android.graphics.Bitmap;
import android.media.MediaCodec;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f320723d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(r0 r0Var) {
        super(4);
        this.f320723d = r0Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) throws InterruptedException {
        int i16;
        long j16;
        im0.g gVar;
        long jLongValue = ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        kotlin.jvm.internal.o.g((MediaCodec.BufferInfo) obj3, "<anonymous parameter 2>");
        r0 r0Var = this.f320723d;
        r0Var.X++;
        if (!zBooleanValue && (gVar = r0Var.B) != null) {
            gVar.d(true);
        }
        r0 r0Var2 = this.f320723d;
        long j17 = r0Var2.f320801z;
        long j18 = 0;
        if (j17 < 0) {
            j18 = jLongValue;
        } else if (r0Var2.X == 1) {
            r0Var2.f320801z = jLongValue / 1000;
        } else {
            j18 = jLongValue - (j17 * 1000);
        }
        if (!r0Var2.f320787l) {
            if (r0Var2.X == 1) {
                j16 = j18;
                r0Var2.H.f((-1) * Math.round(1000 / r0Var2.f320786k) * 1000);
                i16 = 1;
                this.f320723d.f320769b0++;
            } else {
                i16 = 1;
                j16 = j18;
            }
            j18 = j16;
            this.f320723d.H.f(j18);
            this.f320723d.f320769b0 += i16;
        }
        m2.j(this.f320723d.f320795t, "onDecode, drawPts:" + j18 + ", pts:" + jLongValue + ", remuxStartTime:" + this.f320723d.f320801z, null);
        r0 r0Var3 = this.f320723d;
        float f16 = (((float) j18) / ((float) 1000)) / ((float) (r0Var3.A - r0Var3.f320801z));
        if (f16 >= 0.9f) {
            f16 = 0.9f;
        }
        di5.l lVar = r0Var3.f320793r;
        if (lVar != null) {
            lVar.invoke(Float.valueOf(f16));
        }
        if (this.f320723d.f320779g0) {
            r0 r0Var4 = this.f320723d;
            Bitmap bitmap = r0Var4.P;
            if (bitmap != null) {
                k kVar = r0Var4.F;
                if (kVar != null) {
                    kVar.d(new e(kVar, true, j18 * 1000, bitmap, null));
                }
            } else {
                k kVar2 = r0Var4.F;
                if (kVar2 != null) {
                    long j19 = 1000 * j18;
                    di5.l lVar2 = r0Var4.O;
                    Bitmap bitmap2 = lVar2 != null ? (Bitmap) lVar2.invoke(Long.valueOf(j18)) : null;
                    di5.l lVar3 = this.f320723d.R;
                    kVar2.d(new e(kVar2, true, j19, bitmap2, lVar3 != null ? (Bitmap) lVar3.invoke(Long.valueOf(j18)) : null));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
