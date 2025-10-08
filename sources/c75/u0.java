package c75;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes3.dex */
public final class u0 extends m2 {

    /* renamed from: d */
    public final q f20445d;

    /* renamed from: e */
    public final int[] f20446e;

    /* renamed from: f */
    public final Paint f20447f;

    /* renamed from: g */
    public final int f20448g;

    /* renamed from: h */
    public final int f20449h;

    /* renamed from: i */
    public final int f20450i;

    public u0(q dividerType, int[] dividerColors, Paint backgroundPaint, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(dividerType, "dividerType");
        kotlin.jvm.internal.o.g(dividerColors, "dividerColors");
        kotlin.jvm.internal.o.g(backgroundPaint, "backgroundPaint");
        this.f20445d = dividerType;
        this.f20446e = dividerColors;
        this.f20447f = backgroundPaint;
        this.f20448g = i16;
        this.f20449h = i17;
        this.f20450i = i18;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        outRect.bottom = this.f20448g;
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int childCount = parent.getChildCount();
        int paddingLeft = parent.getPaddingLeft();
        int i16 = paddingLeft + this.f20450i;
        int width = (parent.getWidth() - parent.getPaddingRight()) - this.f20449h;
        for (int i17 = 0; i17 < childCount; i17++) {
            float bottom = parent.getChildAt(i17).getBottom();
            float bottom2 = r1.getBottom() + this.f20448g;
            if (i17 == childCount - 1) {
                c16.drawRect(paddingLeft, bottom, width, bottom2, this.f20447f);
            } else {
                int iOrdinal = this.f20445d.ordinal();
                if (iOrdinal == 0) {
                    Paint paint = new Paint();
                    paint.setColor(this.f20446e[0]);
                    c16.drawRect(i16, bottom, width, bottom2, paint);
                } else if (iOrdinal == 1) {
                    Paint paint2 = new Paint();
                    float f16 = i16;
                    float f17 = width;
                    paint2.setShader(new LinearGradient(f16, 0.0f, f17, 0.0f, this.f20446e, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                    paint2.setAlpha(255);
                    c16.drawRect(new RectF(f16, bottom, f17, bottom2), paint2);
                }
            }
        }
    }
}
