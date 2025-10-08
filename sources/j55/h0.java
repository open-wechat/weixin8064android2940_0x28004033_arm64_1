package j55;

import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.cropview.RoundCropLayout;

/* loaded from: classes3.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoundCropLayout f277372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f277373e;

    public h0(RoundCropLayout roundCropLayout, Bitmap bitmap) {
        this.f277372d = roundCropLayout;
        this.f277373e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f277372d.setBitmap(this.f277373e);
    }
}
