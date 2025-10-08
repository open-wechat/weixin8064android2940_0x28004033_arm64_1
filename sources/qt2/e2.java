package qt2;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class e2 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Drawable f339790d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f339791e;

    /* renamed from: f, reason: collision with root package name */
    public final int f339792f;

    /* renamed from: g, reason: collision with root package name */
    public final int f339793g;

    /* renamed from: h, reason: collision with root package name */
    public final List f339794h;

    /* renamed from: i, reason: collision with root package name */
    public final int f339795i;

    /* renamed from: m, reason: collision with root package name */
    public final int f339796m;

    public e2(int i16, int i17, int i18, boolean z16, List list, int i19, int i26, d2 d2Var) {
        this.f339792f = i16;
        this.f339791e = z16;
        this.f339793g = i17;
        this.f339790d = new ColorDrawable(i18);
        this.f339794h = new ArrayList(list);
        this.f339795i = i19;
        this.f339796m = i26;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        int iH = h(recyclerView);
        int itemCount = recyclerView.getAdapter().getItemCount();
        int iB = ((RecyclerView.LayoutParams) view.getLayoutParams()).b();
        if (iB >= 0 && !i(recyclerView, iB)) {
            int i16 = iB % iH;
            int i17 = this.f339793g;
            int i18 = (i16 * i17) / iH;
            int i19 = i17 - (((i16 + 1) * i17) / iH);
            boolean zJ = j(recyclerView, iB, iH, itemCount);
            int i26 = this.f339792f;
            if (zJ && !this.f339791e) {
                i26 = 0;
            }
            rect.set(i18, 0, i19, i26);
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        Drawable drawable;
        int i16;
        int childCount = recyclerView.getChildCount();
        int i17 = 0;
        while (true) {
            drawable = this.f339790d;
            i16 = this.f339792f;
            if (i17 >= childCount) {
                break;
            }
            if (!i(recyclerView, i17)) {
                View childAt = recyclerView.getChildAt(i17);
                if (!j(recyclerView, i17, h(recyclerView), childCount) || this.f339791e) {
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                    int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    drawable.setBounds(left, bottom, right, i16 + bottom);
                    drawable.draw(canvas);
                }
            }
            i17++;
        }
        int childCount2 = recyclerView.getChildCount();
        for (int i18 = 0; i18 < childCount2; i18++) {
            if (!i(recyclerView, i18)) {
                View childAt2 = recyclerView.getChildAt(i18);
                if (((recyclerView.v0(childAt2).getAdapterPosition() + 1) - this.f339795i) % h(recyclerView) != 0) {
                    RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) childAt2.getLayoutParams();
                    int top = childAt2.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                    int bottom2 = childAt2.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i16;
                    int right2 = childAt2.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                    int i19 = this.f339793g;
                    int i26 = right2 + i19;
                    if (i18 == childCount2 - 1) {
                        i26 -= i19;
                    }
                    drawable.setBounds(right2, top, i26, bottom2);
                    drawable.draw(canvas);
                }
            }
        }
    }

    public final int h(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).f7537w;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return ((StaggeredGridLayoutManager) layoutManager).f7602d;
        }
        return -1;
    }

    public final boolean i(RecyclerView recyclerView, int i16) {
        if (recyclerView.getAdapter() == null || i16 >= recyclerView.getAdapter().getItemCount()) {
            return false;
        }
        int itemViewType = recyclerView.getAdapter().getItemViewType(i16);
        return ((ArrayList) this.f339794h).contains(Integer.valueOf(itemViewType));
    }

    public final boolean j(RecyclerView recyclerView, int i16, int i17, int i18) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int i19 = this.f339795i;
        int i26 = i16 - i19;
        int i27 = (i18 - i19) - this.f339796m;
        if (layoutManager instanceof GridLayoutManager) {
            int i28 = i27 % i17;
            if (i28 == 0) {
                if (i26 < i27 - i17) {
                    return false;
                }
            } else if (i26 < i27 - i28) {
                return false;
            }
            return true;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            if (((StaggeredGridLayoutManager) layoutManager).f7606h == 1) {
                int i29 = i27 % i17;
                if (i29 == 0) {
                    if (i26 < i27 - i17) {
                        return false;
                    }
                } else if (i26 < i27 - i29) {
                    return false;
                }
                return true;
            }
            if ((i26 + 1) % i17 == 0) {
                return true;
            }
        }
        return false;
    }
}
