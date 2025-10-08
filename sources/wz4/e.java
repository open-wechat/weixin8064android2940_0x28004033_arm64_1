package wz4;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class e implements xu0.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f418577a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f418578b;

    public e(ImageView imageView, ImageView imageView2) {
        this.f418577a = imageView;
        this.f418578b = imageView2;
    }

    @Override // xu0.k
    public final void a(String str, View view, Bitmap bitmap, Object[] objArr) {
        ImageView imageView = this.f418578b;
        ImageView imageView2 = this.f418577a;
        if (bitmap != null && !bitmap.isRecycled()) {
            imageView2.setVisibility(0);
            imageView.setVisibility(8);
        } else {
            m2.e("MicroMsg.ChattingAskShareMvvmView", "[loadThumbFromUrl] load from network, bitmap is null", null);
            imageView2.setVisibility(8);
            imageView.setVisibility(0);
        }
    }
}
