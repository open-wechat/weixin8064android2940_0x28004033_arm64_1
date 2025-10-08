package h75;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import g4.h0;
import g4.r0;
import kotlin.jvm.internal.o;
import n75.g;

/* loaded from: classes14.dex */
public final class a extends g {
    private final boolean c(View view, PointF pointF, boolean z16) {
        if (view == null) {
            return false;
        }
        if (view.canScrollHorizontally(1) && view.getVisibility() == 0) {
            return false;
        }
        if (view instanceof ViewGroup) {
            if (!(!(view instanceof i75.g) && ((view instanceof AbsListView) || (view instanceof ScrollView) || (view instanceof r0) || (view instanceof WebView) || (view instanceof h0))) && pointF != null) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                PointF pointF2 = new PointF();
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt = viewGroup.getChildAt(i16);
                    o.d(childAt);
                    if (e(view, childAt, pointF.x, pointF.y, pointF2)) {
                        pointF.offset(pointF2.x, pointF2.y);
                        boolean zC = c(childAt, pointF, z16);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return zC;
                    }
                }
            }
        }
        return z16 || view.canScrollHorizontally(-1);
    }

    private final boolean d(View view, PointF pointF) {
        if (view == null) {
            return false;
        }
        if (view.canScrollHorizontally(-1) && view.getVisibility() == 0) {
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
                pointF.offset(pointF2.x, pointF2.y);
                boolean zD = d(childAt, pointF);
                pointF.offset(-pointF2.x, -pointF2.y);
                return zD;
            }
        }
        return true;
    }

    @Override // n75.g, i75.h
    public boolean a(View view) {
        return c(view, this.f309352a, this.f309354c);
    }

    @Override // n75.g, i75.h
    public boolean b(View view) {
        return d(view, this.f309352a);
    }
}
