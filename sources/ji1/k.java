package ji1;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
public final class k implements wt0.u {

    /* renamed from: d */
    public final /* synthetic */ l f280189d;

    /* renamed from: e */
    public final /* synthetic */ String f280190e;

    public k(l lVar, String str) {
        this.f280189d = lVar;
        this.f280190e = str;
    }

    @Override // wt0.u
    public void b() {
        int iN;
        l lVar = this.f280189d;
        BallInfo ballInfo = lVar.f280193f;
        if (ballInfo == null || (iN = w.n(ballInfo)) == -1) {
            return;
        }
        ImageView imageView = lVar.f280192e;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = lVar.f280192e;
        if (imageView2 != null) {
            imageView2.setImageResource(iN);
        }
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return this.f280190e;
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            b();
            return;
        }
        l lVar = this.f280189d;
        ImageView imageView = lVar.f280192e;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = lVar.f280192e;
        if (imageView2 != null) {
            imageView2.setImageBitmap(bitmap);
        }
    }
}
