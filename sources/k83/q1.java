package k83;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import com.tencent.mm.plugin.multitalk.mt_render.mt_render_impl.render.VideoView;
import com.tencent.mm.plugin.voip.video.OpenGlRender;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class q1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u1 f287576d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f287577e;

    /* renamed from: f */
    public final /* synthetic */ int f287578f;

    /* renamed from: g */
    public final /* synthetic */ int f287579g;

    /* renamed from: h */
    public final /* synthetic */ String f287580h;

    public q1(u1 u1Var, Bitmap bitmap, int i16, int i17, String str) {
        this.f287576d = u1Var;
        this.f287577e = bitmap;
        this.f287578f = i16;
        this.f287579g = i17;
        this.f287580h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        u1 u1Var = this.f287576d;
        ImageView imageView = u1Var.f287631f;
        if (imageView != null) {
            imageView.setAlpha(1.0f);
        }
        Bitmap bitmap = u1Var.f287643r;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            Bitmap bitmap2 = u1Var.f287643r;
            kotlin.jvm.internal.o.d(bitmap2);
            int height = bitmap2.getHeight();
            VideoView videoView = u1Var.f287629d;
            kotlin.jvm.internal.o.d(videoView);
            int measuredWidth = videoView.getMeasuredWidth();
            int measuredHeight = videoView.getMeasuredHeight();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(measuredHeight));
            arrayList.add(Integer.valueOf(measuredWidth));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVideoView", "drawPrevBitmap", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVideoView", "drawPrevBitmap", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Matrix matrix = new Matrix();
            int i16 = u1Var.f287644s;
            int i17 = OpenGlRender.B;
            if (i16 == 12) {
                matrix.setRotate(270.0f, width / 2.0f, height / 2.0f);
            } else if (i16 == 4) {
                matrix.setRotate(90.0f, width / 2.0f, height / 2.0f);
            }
            if (u1Var.f287645t == 16) {
                matrix.postScale(-1.0f, 1.0f);
                matrix.postTranslate(width, 0.0f);
            }
            matrix.postScale(canvas.getWidth() / height, canvas.getHeight() / width);
            Bitmap bitmap3 = u1Var.f287643r;
            kotlin.jvm.internal.o.d(bitmap3);
            canvas.drawBitmap(bitmap3, matrix, u1Var.f287639n);
            ImageView imageView2 = u1Var.f287631f;
            if (imageView2 != null) {
                imageView2.setImageBitmap(bitmapCreateBitmap);
            }
        }
        ImageView imageView3 = u1Var.f287631f;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        ImageView imageView4 = u1Var.f287631f;
        if (imageView4 != null) {
            imageView4.clearAnimation();
        }
        ImageView imageView5 = u1Var.f287631f;
        if (imageView5 == null || (viewPropertyAnimatorAnimate = imageView5.animate()) == null || (duration = viewPropertyAnimatorAnimate.setDuration(300L)) == null || (viewPropertyAnimatorAlpha = duration.alpha(0.0f)) == null) {
            return;
        }
        viewPropertyAnimatorAlpha.setListener(new p1(this.f287576d, this.f287577e, this.f287578f, this.f287579g, this.f287580h));
    }
}
