package t92;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final a f362743d;

    /* renamed from: e, reason: collision with root package name */
    public final Drawable f362744e;

    public c(a config) {
        o.g(config, "config");
        this.f362743d = config;
        this.f362744e = new ColorDrawable(config.f362736a);
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas c16, RecyclerView parent, e3 state) {
        int i16;
        int i17;
        int i18;
        o.g(c16, "c");
        o.g(parent, "parent");
        o.g(state, "state");
        int paddingLeft = parent.getPaddingLeft();
        a aVar = this.f362743d;
        int i19 = paddingLeft + aVar.f362737b.left;
        int width = (parent.getWidth() - parent.getPaddingRight()) - aVar.f362737b.right;
        int childCount = parent.getChildCount();
        for (int i26 = 0; i26 < childCount; i26++) {
            p pVar = aVar.f362739d;
            if (!(pVar != null && ((Boolean) pVar.invoke(Integer.valueOf(i26), Integer.valueOf(childCount))).booleanValue())) {
                View childAt = parent.getChildAt(i26);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                int iOrdinal = aVar.f362738c.ordinal();
                if (iOrdinal == 0) {
                    int top = childAt.getTop() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                    Rect rect = aVar.f362737b;
                    i16 = top + rect.top;
                    i17 = rect.bottom;
                } else if (iOrdinal != 1) {
                    i16 = 0;
                    i18 = 0;
                    Drawable drawable = this.f362744e;
                    drawable.setBounds(i19, i16, width, i18);
                    drawable.draw(c16);
                } else {
                    int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                    Rect rect2 = aVar.f362737b;
                    i16 = bottom + rect2.top;
                    i17 = rect2.bottom;
                }
                i18 = i17 + i16;
                Drawable drawable2 = this.f362744e;
                drawable2.setBounds(i19, i16, width, i18);
                drawable2.draw(c16);
            }
        }
    }
}
