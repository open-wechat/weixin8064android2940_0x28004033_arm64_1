package vt1;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorPreviewLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.io.InputStream;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes10.dex */
public final class c extends d {

    /* renamed from: g */
    public final AppCompatImageView f386015g;

    /* renamed from: h */
    public Bitmap f386016h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Activity activity, EmojiEditorPreviewLayout previewLayout) {
        super(activity, previewLayout);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(previewLayout, "previewLayout");
        this.f386015g = new AppCompatImageView(activity, null);
    }

    @Override // vt1.d
    public View a() {
        return this.f386015g;
    }

    @Override // vt1.d
    public void b() {
    }

    @Override // vt1.d
    public Object c(Continuation continuation) {
        String stringExtra = this.f386017a.getIntent().getStringExtra("media_path");
        if (stringExtra == null) {
            m2.e("MicroMsg.PhotoRenderViewController", "media path is null", null);
            return null;
        }
        try {
            this.f386022f = new File(stringExtra);
            InputStream inputStreamF = w6.F(stringExtra);
            kotlin.jvm.internal.o.f(inputStreamF, "openRead(...)");
            try {
                int attributeInt = new ExifInterface(inputStreamF).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
                float f16 = attributeInt != 3 ? attributeInt != 6 ? attributeInt != 8 ? 0.0f : 270.0f : 90.0f : 180.0f;
                ai5.b.a(inputStreamF, null);
                Bitmap bitmapI = x.I(stringExtra, 1000, 1000, true, null);
                if (!(f16 == 0.0f)) {
                    Matrix matrix = new Matrix();
                    matrix.setRotate(f16);
                    int width = bitmapI.getWidth();
                    int height = bitmapI.getHeight();
                    je0.a aVar = new je0.a();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    aVar.c(Boolean.FALSE);
                    aVar.c(matrix);
                    aVar.c(Integer.valueOf(height));
                    aVar.c(Integer.valueOf(width));
                    aVar.c(0);
                    aVar.c(0);
                    aVar.c(bitmapI);
                    Object obj = new Object();
                    ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/emoji/editor/widgets/render/PhotoRenderViewController", "setup", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
                    ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/emoji/editor/widgets/render/PhotoRenderViewController", "setup", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                    bitmapI = bitmapCreateBitmap;
                }
                this.f386016h = bitmapI;
                ((g3) this.f386020d).i(new Size(bitmapI.getWidth(), bitmapI.getHeight()));
                AppCompatImageView appCompatImageView = this.f386015g;
                appCompatImageView.setImageBitmap(bitmapI);
                appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                this.f386018b.addView(appCompatImageView, new ViewGroup.LayoutParams(-2, -2));
                return rt1.a.f349410f;
            } finally {
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.PhotoRenderViewController", "failed to setup photo render. " + th6, null);
            return null;
        }
    }
}
