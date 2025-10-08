package fo3;

import android.graphics.Bitmap;
import android.view.TextureView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView;
import com.tencent.mm.sdk.platformtools.m2;
import go3.y2;

/* loaded from: classes13.dex */
public final class a2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ScanSharedMaskView f232363d;

    public a2(ScanSharedMaskView scanSharedMaskView) {
        this.f232363d = scanSharedMaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = ScanSharedMaskView.F;
        ScanSharedMaskView scanSharedMaskView = this.f232363d;
        scanSharedMaskView.f();
        TextureView textureView = scanSharedMaskView.f150425q;
        Bitmap bitmap = textureView != null ? textureView.getBitmap() : null;
        if (bitmap == null) {
            m2.e("MicroMsg.ScanSharedMaskView", "updateBackgroundBlurView get bitmap failed", null);
        } else {
            new y2(new kotlin.jvm.internal.h0(), bitmap, new z1(scanSharedMaskView)).invoke();
        }
    }
}
