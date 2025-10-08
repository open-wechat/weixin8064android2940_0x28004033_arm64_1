package j24;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes4.dex */
public final class e extends m2 {

    /* renamed from: d */
    public final int f276285d;

    /* renamed from: e */
    public final Drawable f276286e = new ColorDrawable(-16777216);

    /* renamed from: f */
    public final Rect f276287f = new Rect();

    /* renamed from: g */
    public final int f276288g = is4.a.b(a3.f181960a, 16);

    public e(int i16) {
        this.f276285d = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0038  */
    @Override // androidx.recyclerview.widget.m2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(android.graphics.Rect r2, android.view.View r3, androidx.recyclerview.widget.RecyclerView r4, androidx.recyclerview.widget.e3 r5) {
        /*
            r1 = this;
            java.lang.String r0 = "outRect"
            kotlin.jvm.internal.o.g(r2, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.o.g(r3, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.o.g(r5, r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r5 = r4.getLayoutManager()
            if (r5 == 0) goto L23
            int r3 = r5.getPosition(r3)
            goto L24
        L23:
            r3 = -1
        L24:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r4 = r4.getLayoutManager()
            r5 = 0
            if (r4 == 0) goto L30
            int r4 = r4.getItemCount()
            goto L31
        L30:
            r4 = r5
        L31:
            if (r3 < 0) goto L38
            r0 = 1
            int r4 = r4 - r0
            if (r3 >= r4) goto L38
            goto L39
        L38:
            r0 = r5
        L39:
            if (r0 == 0) goto L48
            int r3 = r1.f276285d
            int r4 = r1.f276288g
            if (r3 != 0) goto L45
            r2.set(r5, r5, r4, r5)
            goto L48
        L45:
            r2.set(r5, r5, r5, r4)
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j24.e.e(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.e3):void");
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        int height;
        int paddingTop;
        int width;
        int paddingLeft;
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        if (parent.getLayoutManager() == null) {
            return;
        }
        int i16 = this.f276285d;
        Drawable drawable = this.f276286e;
        int i17 = this.f276288g;
        Rect rect = this.f276287f;
        int i18 = 0;
        if (i16 == 1) {
            c16.save();
            if (parent.getClipToPadding()) {
                paddingLeft = parent.getPaddingLeft();
                width = parent.getWidth() - parent.getPaddingRight();
                c16.clipRect(paddingLeft, parent.getPaddingTop(), width, parent.getHeight() - parent.getPaddingBottom());
            } else {
                width = parent.getWidth();
                paddingLeft = 0;
            }
            int childCount = parent.getChildCount();
            while (i18 < childCount) {
                View childAt = parent.getChildAt(i18);
                parent.x0(childAt, rect);
                int iRound = rect.bottom + Math.round(childAt.getTranslationY());
                drawable.setBounds(paddingLeft, iRound - i17, width, iRound);
                drawable.draw(c16);
                i18++;
            }
            c16.restore();
            return;
        }
        c16.save();
        if (parent.getClipToPadding()) {
            paddingTop = parent.getPaddingTop();
            height = parent.getHeight() - parent.getPaddingBottom();
            c16.clipRect(parent.getPaddingLeft(), paddingTop, parent.getWidth() - parent.getPaddingRight(), height);
        } else {
            height = parent.getHeight();
            paddingTop = 0;
        }
        int childCount2 = parent.getChildCount();
        while (i18 < childCount2) {
            View childAt2 = parent.getChildAt(i18);
            RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.getDecoratedBoundsWithMargins(childAt2, rect);
            }
            int iRound2 = rect.right + Math.round(childAt2.getTranslationX());
            drawable.setBounds(iRound2 - i17, paddingTop, iRound2, height);
            drawable.draw(c16);
            i18++;
        }
        c16.restore();
    }
}
