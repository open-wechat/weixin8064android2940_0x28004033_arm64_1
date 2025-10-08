package fo3;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes13.dex */
public final class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f232397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f232398e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f232399f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f232400g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ImageView f232401h;

    public g1(int i16, byte[] bArr, i1 i1Var, int i17, ImageView imageView) {
        this.f232397d = i16;
        this.f232398e = bArr;
        this.f232399f = i1Var;
        this.f232400g = i17;
        this.f232401h = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        System.currentTimeMillis();
        int i16 = this.f232397d;
        Bitmap bitmapE = null;
        if (i16 == 1 || i16 == 3) {
            byte[] bArr = this.f232398e;
            int i17 = this.f232399f.f232413h;
            bitmapE = com.tencent.mm.sdk.platformtools.x.E(bArr, i17 * 2, i17 * 2, null);
        } else if (i16 == 2) {
            byte[] bArr2 = this.f232398e;
            int i18 = this.f232399f.f232413h;
            bitmapE = com.tencent.mm.sdk.platformtools.x.E(bArr2, i18, i18, null);
        }
        System.currentTimeMillis();
        if (bitmapE != null) {
            bitmapE.getAllocationByteCount();
        }
        ((rd5.t0) rd5.t0.f344539d).B(new f1(bitmapE, this.f232400g, this.f232401h));
    }
}
