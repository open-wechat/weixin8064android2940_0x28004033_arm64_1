package gf0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* loaded from: classes10.dex */
public final class n extends hf0.a {
    public final Rect G;
    public final String H;
    public final String I;

    /* renamed from: J, reason: collision with root package name */
    public volatile boolean f237962J;
    public final oh5.g K;
    public final oh5.g L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, Matrix matrix, String id6, Rect layerRect, Rect maxInteractRect, Rect safeInteractRect, String filePath, String str) {
        super(context, matrix, id6, layerRect, maxInteractRect, false, false);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(matrix, "matrix");
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(layerRect, "layerRect");
        kotlin.jvm.internal.o.g(maxInteractRect, "maxInteractRect");
        kotlin.jvm.internal.o.g(safeInteractRect, "safeInteractRect");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        this.G = safeInteractRect;
        this.H = filePath;
        this.I = str;
        this.K = oh5.h.a(new m(this, layerRect));
        this.L = oh5.h.a(new l(this));
        this.f237922o = 0.0f;
    }

    @Override // hf0.a
    public String H() {
        return "MicroMsg.PictureItem[" + hashCode() + ']';
    }

    public final Bitmap K() {
        Object value = ((oh5.n) this.L).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (Bitmap) value;
    }

    public final Size L() {
        return (Size) ((oh5.n) this.K).getValue();
    }

    @Override // hf0.a, gf0.f
    public void i(Canvas canvas) {
        Bitmap bitmap;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        super.i(canvas);
        if ((K().isRecycled() || (bitmap = this.f237917g) == null || kotlin.jvm.internal.o.b(bitmap, K()) || this.f237917g.isRecycled()) ? false : true) {
            K().recycle();
        }
    }

    @Override // gf0.f
    public Bitmap r() {
        if (this.f237917g == null) {
            this.f237917g = K();
        }
        H();
        this.f237917g.hashCode();
        K().hashCode();
        Bitmap mEmojiBoxBmp = this.f237917g;
        kotlin.jvm.internal.o.f(mEmojiBoxBmp, "mEmojiBoxBmp");
        return mEmojiBoxBmp;
    }

    @Override // gf0.f
    public String s() {
        return hashCode() + '_' + this.H;
    }
}
