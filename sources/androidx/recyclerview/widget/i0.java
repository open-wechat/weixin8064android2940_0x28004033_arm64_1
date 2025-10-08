package androidx.recyclerview.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes10.dex */
public class i0 extends m2 {

    /* renamed from: g */
    public static final int[] f7771g = {R.attr.listDivider};

    /* renamed from: d */
    public Drawable f7772d;

    /* renamed from: e */
    public int f7773e;

    /* renamed from: f */
    public final Rect f7774f = new Rect();

    public i0(Context context, int i16) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f7771g);
        this.f7772d = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        if (i16 != 0 && i16 != 1) {
            throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
        }
        this.f7773e = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, e3 e3Var) {
        Drawable drawable = this.f7772d;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f7773e == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas canvas, RecyclerView recyclerView, e3 e3Var) {
        int height;
        int paddingTop;
        int width;
        int paddingLeft;
        if (recyclerView.getLayoutManager() == null || this.f7772d == null) {
            return;
        }
        int i16 = this.f7773e;
        Rect rect = this.f7774f;
        int i17 = 0;
        if (i16 == 1) {
            canvas.save();
            if (recyclerView.getClipToPadding()) {
                paddingLeft = recyclerView.getPaddingLeft();
                width = recyclerView.getWidth() - recyclerView.getPaddingRight();
                canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
            } else {
                width = recyclerView.getWidth();
                paddingLeft = 0;
            }
            int childCount = recyclerView.getChildCount();
            while (i17 < childCount) {
                View childAt = recyclerView.getChildAt(i17);
                RecyclerView.y0(childAt, rect);
                int iRound = rect.bottom + Math.round(childAt.getTranslationY());
                this.f7772d.setBounds(paddingLeft, iRound - this.f7772d.getIntrinsicHeight(), width, iRound);
                this.f7772d.draw(canvas);
                i17++;
            }
            canvas.restore();
            return;
        }
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int childCount2 = recyclerView.getChildCount();
        while (i17 < childCount2) {
            View childAt2 = recyclerView.getChildAt(i17);
            recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt2, rect);
            int iRound2 = rect.right + Math.round(childAt2.getTranslationX());
            this.f7772d.setBounds(iRound2 - this.f7772d.getIntrinsicWidth(), paddingTop, iRound2, height);
            this.f7772d.draw(canvas);
            i17++;
        }
        canvas.restore();
    }

    public void h(Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("Drawable cannot be null.");
        }
        this.f7772d = drawable;
    }
}
