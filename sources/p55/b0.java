package p55;

import android.view.View;
import android.widget.AbsListView;
import android.widget.ScrollView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.widget.b4;
import com.tencent.mm.plugin.webview.ui.tools.widget.n4;

/* loaded from: classes12.dex */
public abstract class b0 {
    public static final boolean a(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        Object tag = view.getTag(R.id.plp);
        if (tag instanceof b) {
            return ((b) tag).a();
        }
        boolean z16 = true;
        if (view instanceof ScrollView) {
            return !((ScrollView) view).canScrollVertically(1);
        }
        if (view instanceof AbsListView) {
            AbsListView absListView = (AbsListView) view;
            if (absListView.getChildCount() <= 0) {
                return false;
            }
            int childCount = absListView.getChildCount();
            int count = absListView.getCount();
            int firstVisiblePosition = absListView.getFirstVisiblePosition() + childCount;
            int bottom = absListView.getChildAt(childCount - 1).getBottom();
            if (firstVisiblePosition < count || bottom > absListView.getHeight() - absListView.getListPaddingBottom()) {
                z16 = false;
            }
        }
        return z16;
    }

    public static final boolean b(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        Object tag = view.getTag(R.id.plq);
        if (tag instanceof c) {
            n4 n4Var = ((b4) ((c) tag)).f176946a;
            if (!n4Var.D || !n4Var.B) {
                return false;
            }
        } else {
            if (view instanceof ScrollView) {
                return !((ScrollView) view).canScrollVertically(-1);
            }
            if (view instanceof AbsListView) {
                AbsListView absListView = (AbsListView) view;
                if (absListView.getChildCount() > 0) {
                    int top = absListView.getChildAt(0).getTop();
                    if (absListView.getFirstVisiblePosition() > 0 || top < absListView.getListPaddingTop()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
