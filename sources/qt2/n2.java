package qt2;

import android.graphics.Bitmap;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecodeResult;
import java.util.HashSet;

/* loaded from: classes10.dex */
public class n2 implements be0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r2 f339951a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f339952b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f339953c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f339954d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s2 f339955e;

    public n2(s2 s2Var, r2 r2Var, Bitmap bitmap, String str, int i16) {
        this.f339955e = s2Var;
        this.f339951a = r2Var;
        this.f339952b = bitmap;
        this.f339953c = str;
        this.f339954d = i16;
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoadError(ImageDecodeResult imageDecodeResult) {
        oa5.b.a(imageDecodeResult.errCode);
        if (imageDecodeResult.errCode == 4) {
            Bitmap bitmap = this.f339952b;
            s2 s2Var = this.f339955e;
            r2 r2Var = this.f339951a;
            s2Var.o(r2Var, bitmap);
            HashSet hashSet = s2Var.f340015n;
            String str = this.f339953c;
            if (hashSet.contains(str)) {
                return;
            }
            s2Var.f340015n.add(str);
            r2Var.f339999b.setTag(r2Var);
            s2Var.A.b(r2Var.f339999b, str, this.f339954d);
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoaded(Bitmap bitmap) {
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewLoadError(ImageDecodeResult imageDecodeResult) {
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewLoaded() {
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewReleased() {
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onReady() {
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onTileLoadError(ImageDecodeResult imageDecodeResult) {
    }
}
