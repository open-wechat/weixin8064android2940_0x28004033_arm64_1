package go3;

import android.graphics.Bitmap;
import android.os.Looper;

/* loaded from: classes7.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f255081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f255082e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f255083f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(kotlin.jvm.internal.h0 h0Var, Bitmap bitmap, di5.l lVar) {
        super(0);
        this.f255081d = h0Var;
        this.f255082e = bitmap;
        this.f255083f = lVar;
    }

    @Override // di5.a
    public final Object invoke() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f255081d.f292782d = com.tencent.mm.sdk.platformtools.x.R(this.f255082e, 0.1f, 10, true, 200L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanViewUtils", "blurBitmap cost: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanViewUtils", e16, "blurBitmap exception", new Object[0]);
        }
        Bitmap bitmap = (Bitmap) this.f255081d.f292782d;
        if (bitmap != null) {
            bitmap.getWidth();
        }
        Bitmap bitmap2 = (Bitmap) this.f255081d.f292782d;
        if (bitmap2 != null) {
            bitmap2.getHeight();
        }
        if (!kotlin.jvm.internal.o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            return ((rd5.t0) rd5.t0.f344539d).B(new x2(this.f255083f, this.f255081d));
        }
        this.f255083f.invoke(this.f255081d.f292782d);
        return oh5.f0.f319900a;
    }
}
