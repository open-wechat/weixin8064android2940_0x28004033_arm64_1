package xi1;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.xeffect.effect.EffectManager;

/* loaded from: classes12.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f423988d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f423989e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f423990f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f423991g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f423992h;

    public f(ImageView imageView, Bitmap bitmap, String str, int i16, int i17) {
        this.f423988d = imageView;
        this.f423989e = bitmap;
        this.f423990f = str;
        this.f423991g = i16;
        this.f423992h = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = h.f423997a;
        ImageView bgIv = this.f423988d;
        kotlin.jvm.internal.o.g(bgIv, "bgIv");
        Bitmap bitmap = this.f423989e;
        if (bitmap != null) {
            String str = this.f423990f;
            if (!x8.K0(str)) {
                bgIv.setScaleType(ImageView.ScaleType.MATRIX);
                Matrix matrix = new Matrix();
                float width = this.f423991g / bitmap.getWidth();
                float height = this.f423992h / bitmap.getHeight();
                if (width <= height) {
                    width = height;
                }
                matrix.setScale(width, width, 0.0f, 0.0f);
                bgIv.setImageMatrix(matrix);
                StringBuilder sb6 = new StringBuilder();
                kotlin.jvm.internal.o.d(str);
                byte[] bytes = str.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                sb6.append(rj.k.g(bytes));
                sb6.append("_biz_chat_blur");
                String string = sb6.toString();
                Bitmap bitmapE = vu0.a.b().e(string);
                if (bitmapE != null) {
                    bgIv.setImageBitmap(bitmapE);
                    return;
                }
                ra5.y yVarG = new EffectManager().g(ra5.k.BlurEffect);
                kotlin.jvm.internal.o.e(yVarG, "null cannot be cast to non-null type com.tencent.mm.xeffect.effect.BlurEffect");
                ra5.b bVar = (ra5.b) yVarG;
                bVar.d(20.0f);
                bVar.e(1.0f);
                o65.d dVar = new o65.d();
                dVar.b(bitmap);
                int width2 = (int) (bitmap.getWidth() * 1.2d);
                dVar.f316905b = width2;
                dVar.f316906c = (int) (bitmap.getHeight() * 1.2d);
                dVar.f316908e.f316957b.c(bVar);
                dVar.a(new b(str, bgIv, string));
                return;
            }
        }
        m2.j("BizChatUtil", "imageData.bitmap == null || coverUrl == null", null);
    }
}
