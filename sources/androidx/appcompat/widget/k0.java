package androidx.appcompat.widget;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* loaded from: classes12.dex */
public class k0 {

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f5483c = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* renamed from: a, reason: collision with root package name */
    public final ProgressBar f5484a;

    /* renamed from: b, reason: collision with root package name */
    public Bitmap f5485b;

    public k0(ProgressBar progressBar) {
        this.f5484a = progressBar;
    }

    public void a(AttributeSet attributeSet, int i16) {
        ProgressBar progressBar = this.f5484a;
        q2 q2VarL = q2.l(progressBar.getContext(), attributeSet, f5483c, i16, 0);
        Drawable drawableF = q2VarL.f(0);
        if (drawableF != null) {
            if (drawableF instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawableF;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i17 = 0; i17 < numberOfFrames; i17++) {
                    Drawable drawableB = b(animationDrawable.getFrame(i17), true);
                    drawableB.setLevel(10000);
                    animationDrawable2.addFrame(drawableB, animationDrawable.getDuration(i17));
                }
                animationDrawable2.setLevel(10000);
                drawableF = animationDrawable2;
            }
            progressBar.setIndeterminateDrawable(drawableF);
        }
        Drawable drawableF2 = q2VarL.f(1);
        if (drawableF2 != null) {
            progressBar.setProgressDrawable(b(drawableF2, false));
        }
        q2VarL.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Drawable b(Drawable drawable, boolean z16) {
        if (drawable instanceof y3.k) {
            ((y3.l) ((y3.k) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i16 = 0; i16 < numberOfLayers; i16++) {
                    int id6 = layerDrawable.getId(i16);
                    drawableArr[i16] = b(layerDrawable.getDrawable(i16), id6 == 16908301 || id6 == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i17 = 0; i17 < numberOfLayers; i17++) {
                    layerDrawable2.setId(i17, layerDrawable.getId(i17));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.f5485b == null) {
                    this.f5485b = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z16 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }
}
