package fo3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanProductMaskDecorView;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f232392d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f232393e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f232394f;

    public f1(Bitmap bitmap, int i16, ImageView imageView) {
        this.f232392d = bitmap;
        this.f232393e = i16;
        this.f232394f = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = this.f232392d;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        HashMap map = ScanProductMaskDecorView.f150407n;
        int i16 = this.f232393e;
        String strValueOf = String.valueOf(i16);
        if (bitmap != null && !bitmap.isRecycled()) {
            ScanProductMaskDecorView.f150407n.put(strValueOf, bitmap);
        }
        ImageView imageView = this.f232394f;
        if (kotlin.jvm.internal.o.b(imageView.getTag(), Integer.valueOf(i16))) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
