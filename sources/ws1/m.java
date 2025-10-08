package ws1;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public class m extends m2 {

    /* renamed from: d */
    public final Resources f416897d;

    /* renamed from: e */
    public final Drawable f416898e;

    /* renamed from: f */
    public final int f416899f;

    public m(Resources resources) {
        this.f416897d = resources;
        this.f416898e = new ColorDrawable(resources.getColor(R.color.k6));
        this.f416899f = resources.getDimensionPixelSize(R.dimen.a36);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, e3 e3Var) {
        rect.set(0, 0, 0, this.f416899f);
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas canvas, RecyclerView recyclerView, e3 e3Var) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i16 = 0; i16 < childCount - 1; i16++) {
            View childAt = recyclerView.getChildAt(i16);
            View viewFindViewById = childAt.findViewById(R.id.me4);
            View viewFindViewById2 = childAt.findViewById(R.id.me8);
            View viewFindViewById3 = childAt.findViewById(R.id.mfe);
            if (childAt.getVisibility() != 8) {
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
                int i17 = this.f416899f + bottom;
                int visibility = viewFindViewById.getVisibility();
                Drawable drawable = this.f416898e;
                if (visibility == 0) {
                    drawable.setBounds(paddingLeft, bottom, width, i17);
                    drawable.draw(canvas);
                } else {
                    int visibility2 = viewFindViewById2.getVisibility();
                    Resources resources = this.f416897d;
                    if (visibility2 == 0) {
                        drawable.setBounds(resources.getDimensionPixelSize(R.dimen.a9k) + paddingLeft, bottom, width, i17);
                        drawable.draw(canvas);
                    } else if (viewFindViewById3.getVisibility() == 0) {
                        drawable.setBounds(resources.getDimensionPixelSize(R.dimen.a9j) + paddingLeft, bottom, width, i17);
                        drawable.draw(canvas);
                    }
                }
            }
        }
    }
}
