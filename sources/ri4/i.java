package ri4;

import ah0.v;
import android.graphics.Bitmap;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecodeResult;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class i extends be0.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f346405a;

    public i(k kVar) {
        this.f346405a = kVar;
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoadError(ImageDecodeResult imageDecodeResult) {
        m2.j("MicroMsg.CircleToSearchPreviewUIC", "onImageLoadError", null);
        k kVar = this.f346405a;
        kVar.getClass();
        v.V(new h(kVar));
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoaded(Bitmap bitmap) {
        m2.j("MicroMsg.CircleToSearchPreviewUIC", "onImageLoaded", null);
        k kVar = this.f346405a;
        kVar.getClass();
        v.V(new h(kVar));
    }
}
