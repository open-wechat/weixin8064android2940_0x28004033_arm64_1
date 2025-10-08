package gf0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.text.SpannableString;
import android.util.Size;

/* loaded from: classes13.dex */
public final class b extends o {
    public final Size M;
    public boolean N;
    public final oh5.g P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, Matrix matrix, String str, Rect rect, Rect rect2, SpannableString spannableString, int i16, int i17, String str2, boolean z16, boolean z17, Size placeHolderBitmapSize) {
        super(context, matrix, str, rect, rect2, spannableString, i16, i17, str2, z16, z17);
        kotlin.jvm.internal.o.g(placeHolderBitmapSize, "placeHolderBitmapSize");
        this.M = placeHolderBitmapSize;
        this.N = placeHolderBitmapSize.getWidth() > 0 && placeHolderBitmapSize.getHeight() > 0;
        this.P = oh5.h.a(new a(this));
    }

    @Override // gf0.o, hf0.a
    public String H() {
        return "MicroMsg.AsyncStickerTextItem-" + hashCode();
    }

    @Override // gf0.o
    public void K(Bitmap bitmap, String text) {
        kotlin.jvm.internal.o.g(text, "text");
        super.K(bitmap, text);
        if (bitmap != null) {
            this.N = false;
            oh5.g gVar = this.P;
            Object value = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            if (((Bitmap) value).isRecycled()) {
                return;
            }
            Object value2 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            ((Bitmap) value2).recycle();
        }
    }

    @Override // gf0.o, gf0.f
    public Bitmap r() {
        if (this.N) {
            Object value = ((oh5.n) this.P).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            return (Bitmap) value;
        }
        Bitmap bitmap = this.f237917g;
        if (bitmap != null) {
            return bitmap;
        }
        Bitmap bitmapR = super.r();
        kotlin.jvm.internal.o.f(bitmapR, "getEmojiBitmap(...)");
        return bitmapR;
    }
}
