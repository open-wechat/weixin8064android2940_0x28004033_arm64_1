package eo3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.scanner.api.ScanGoodsRequest;
import com.tencent.mm.plugin.scanner.model.s1;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;

/* loaded from: classes13.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsRequest f222495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222496e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(ScanGoodsRequest scanGoodsRequest, ScanGoodsMaskView scanGoodsMaskView) {
        super(1);
        this.f222495d = scanGoodsRequest;
        this.f222496e = scanGoodsMaskView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        Bitmap bitmapA = s1.f149694a.a(this.f222495d.f149333q);
        if (bitmapA == null || bitmapA.isRecycled()) {
            e65.u.b().a(h65.j.c(Boolean.FALSE, "successView getResouce failed"));
            z16 = false;
        } else {
            ImageView imageView = this.f222496e.G;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("customSuccessView");
                throw null;
            }
            imageView.setImageBitmap(bitmapA);
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
