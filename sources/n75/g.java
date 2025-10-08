package n75;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import com.tencent.mm.R;
import g4.h0;
import g4.r0;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public class g implements i75.h {

    /* renamed from: a, reason: collision with root package name */
    public PointF f309352a;

    /* renamed from: b, reason: collision with root package name */
    public i75.h f309353b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f309354c = true;

    @Override // i75.h
    public boolean a(View view) {
        i75.h hVar = this.f309353b;
        return hVar != null ? hVar.a(view) : c(view, this.f309352a, this.f309354c);
    }

    @Override // i75.h
    public boolean b(View view) {
        i75.h hVar = this.f309353b;
        return hVar != null ? hVar.b(view) : d(view, this.f309352a);
    }

    public final boolean c(View view, PointF pointF, boolean z16) {
        if (view == null) {
            return false;
        }
        if (view.canScrollVertically(1) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null) {
            if (!(!(view instanceof i75.g) && ((view instanceof AbsListView) || (view instanceof ScrollView) || (view instanceof r0) || (view instanceof WebView) || (view instanceof h0)))) {
                ViewGroup viewGroup = (ViewGroup) view;
                PointF pointF2 = new PointF();
                for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount - 1);
                    o.d(childAt);
                    if (e(view, childAt, pointF.x, pointF.y, pointF2)) {
                        Object tag = childAt.getTag(R.id.prl);
                        if (o.b("fixed", tag) || o.b("fixed-top", tag)) {
                            return false;
                        }
                        pointF.offset(pointF2.x, pointF2.y);
                        boolean zC = c(childAt, pointF, z16);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return zC;
                    }
                }
            }
        }
        return z16 || view.canScrollVertically(-1);
    }

    public final boolean d(View view, PointF pointF) {
        if (view == null) {
            return false;
        }
        if (view.canScrollVertically(-1) && view.getVisibility() == 0) {
            return false;
        }
        if (!(view instanceof ViewGroup) || pointF == null) {
            return true;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        PointF pointF2 = new PointF();
        for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount - 1);
            o.d(childAt);
            if (e(view, childAt, pointF.x, pointF.y, pointF2)) {
                Object tag = childAt.getTag(R.id.prl);
                if (o.b("fixed", tag) || o.b("fixed-bottom", tag)) {
                    return false;
                }
                pointF.offset(pointF2.x, pointF2.y);
                boolean zD = d(childAt, pointF);
                pointF.offset(-pointF2.x, -pointF2.y);
                return zD;
            }
        }
        return true;
    }

    public final boolean e(View group, View child, float f16, float f17, PointF pointF) {
        o.g(group, "group");
        o.g(child, "child");
        if (child.getVisibility() != 0) {
            return false;
        }
        float[] fArr = {f16, f17};
        fArr[0] = (group.getScrollX() + f16) - child.getLeft();
        float scrollY = (fArr[1] + group.getScrollY()) - child.getTop();
        fArr[1] = scrollY;
        float f18 = fArr[0];
        boolean z16 = f18 >= 0.0f && scrollY >= 0.0f && f18 < ((float) child.getWidth()) && fArr[1] < ((float) child.getHeight());
        if (z16 && pointF != null) {
            pointF.set(fArr[0] - f16, fArr[1] - f17);
        }
        return z16;
    }
}
