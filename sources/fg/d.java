package fg;

import android.graphics.Bitmap;
import android.view.TextureView;
import com.tencent.magicbrush.ui.MagicBrushView;

/* loaded from: classes8.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MagicBrushView f228792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f228793e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f228794f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f228795g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MagicBrushView magicBrushView, int i16, int i17, Bitmap bitmap) {
        super(0);
        this.f228792d = magicBrushView;
        this.f228793e = i16;
        this.f228794f = i17;
        this.f228795g = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = this.f228792d.f30090e;
        boolean z16 = obj instanceof TextureView;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type android.view.TextureView");
        TextureView textureView = (TextureView) obj;
        int i16 = this.f228793e;
        int i17 = this.f228794f;
        Bitmap bitmap = this.f228795g;
        if (bitmap == null) {
            bitmap = null;
        } else if (bitmap.getWidth() != i16 || bitmap.getHeight() != i17) {
            try {
                bitmap.reconfigure(i16, i17, Bitmap.Config.ARGB_8888);
            } catch (Exception unused) {
            }
        }
        return bitmap != null ? textureView.getBitmap(bitmap) : textureView.getBitmap(i16, i17);
    }
}
