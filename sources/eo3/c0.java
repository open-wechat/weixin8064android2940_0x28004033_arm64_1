package eo3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;

/* loaded from: classes10.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222494d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(ScanGoodsMaskView scanGoodsMaskView) {
        super(1);
        this.f222494d = scanGoodsMaskView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null || bitmap.isRecycled()) {
            e65.u.b().a(h65.j.c(Boolean.FALSE, "tipsImage roundBitmap is invalid"));
            z16 = false;
        } else {
            ImageView imageView = this.f222494d.f150291J;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("customTipsImage");
                throw null;
            }
            imageView.setImageBitmap(bitmap);
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
