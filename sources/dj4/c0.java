package dj4;

import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsoluteLayout;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public class c0 {

    /* renamed from: a */
    public final MMWebView f211980a;

    /* renamed from: f */
    public float[] f211985f;

    /* renamed from: g */
    public final View f211986g;

    /* renamed from: h */
    public ej4.a f211987h;

    /* renamed from: i */
    public final ej4.f f211988i;

    /* renamed from: d */
    public int f211983d = -1;

    /* renamed from: e */
    public int f211984e = -1;

    /* renamed from: b */
    public final q3 f211981b = new q3(Looper.getMainLooper());

    /* renamed from: c */
    public final List f211982c = new LinkedList();

    public c0(MMWebView mMWebView, ej4.f fVar) {
        this.f211980a = mMWebView;
        this.f211986g = new View(mMWebView.getContext());
        this.f211988i = fVar;
    }

    public final boolean a(View view, int i16, int i17, float[] fArr, int i18) {
        ViewGroup viewGroupC;
        List list;
        ViewGroup.LayoutParams layoutParams;
        int i19;
        float f16;
        if (view == null || fArr == null || fArr.length < 5 || (viewGroupC = c(i17)) == null || d(i16) != null) {
            return false;
        }
        float f17 = fArr[0];
        float f18 = fArr[1];
        float f19 = fArr[2];
        float f26 = fArr[3];
        int i26 = (int) fArr[4];
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams((int) f19, (int) f26);
        List<b0> list2 = this.f211982c;
        int childCount = 0;
        for (b0 b0Var : list2) {
            if (i17 == b0Var.f211973c && i26 >= b0Var.f211974d) {
                childCount++;
            }
        }
        if (childCount < 0) {
            childCount = 0;
        }
        if (childCount > viewGroupC.getChildCount()) {
            childCount = viewGroupC.getChildCount();
        }
        int i27 = childCount;
        if (i18 == Integer.MAX_VALUE || i18 < 0) {
            list = list2;
            layoutParams = layoutParams2;
            i19 = i26;
            f16 = f18;
        } else {
            int i28 = i18 == 0 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i28));
            Collections.reverse(arrayList);
            list = list2;
            layoutParams = layoutParams2;
            i19 = i26;
            f16 = f18;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/fts/ui/FtsWebViewCustomViewContainer", "addViewImpl", "(Landroid/view/View;II[FI)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/fts/ui/FtsWebViewCustomViewContainer", "addViewImpl", "(Landroid/view/View;II[FI)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        viewGroupC.addView(view, i27, layoutParams);
        view.setX(f17);
        view.setY(f16);
        ((LinkedList) list).add(new b0(view, i16, i17, i19));
        return true;
    }

    public final List b(b0 b0Var) {
        LinkedList linkedList = new LinkedList();
        for (b0 b0Var2 : this.f211982c) {
            if (b0Var2.f211973c == b0Var.f211972b) {
                linkedList.addAll(b(b0Var2));
            }
        }
        linkedList.add(b0Var);
        return linkedList;
    }

    public final ViewGroup c(int i16) {
        if (i16 == 0) {
            ViewGroup topView = this.f211980a.getTopView();
            if (topView instanceof AbsoluteLayout) {
                return topView;
            }
            return null;
        }
        b0 b0VarE = e(i16);
        if (b0VarE == null) {
            return null;
        }
        View view = (View) b0VarE.f211971a.get();
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    public View d(int i16) {
        b0 b0VarE = e(i16);
        if (b0VarE == null) {
            return null;
        }
        return (View) b0VarE.f211971a.get();
    }

    public final b0 e(int i16) {
        for (b0 b0Var : this.f211982c) {
            if (b0Var.f211972b == i16) {
                return b0Var;
            }
        }
        return null;
    }

    public final boolean f(int i16, float[] fArr, int i17) {
        if (this.f211984e == i16 || this.f211983d == i16) {
            return true;
        }
        b0 b0VarE = e(i16);
        if (b0VarE == null) {
            return false;
        }
        View view = (View) b0VarE.f211971a.get();
        int i18 = b0VarE.f211973c;
        ViewGroup viewGroupC = c(i18);
        if (viewGroupC == null) {
            return false;
        }
        if (i17 >= 0 && i17 != Integer.MAX_VALUE) {
            int i19 = i17 == 0 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i19));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/fts/ui/FtsWebViewCustomViewContainer", "updateViewImpl", "(I[FI)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/fts/ui/FtsWebViewCustomViewContainer", "updateViewImpl", "(I[FI)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (fArr == null || fArr.length < 5) {
            return true;
        }
        float f16 = fArr[0];
        float f17 = fArr[1];
        float f18 = fArr[2];
        float f19 = fArr[3];
        int i26 = (int) fArr[4];
        List list = this.f211982c;
        ((LinkedList) list).remove(b0VarE);
        if (b0VarE.f211974d != i26) {
            viewGroupC.removeView(view);
            if (a(view, i16, b0VarE.f211973c, fArr, i17)) {
                return true;
            }
            list.removeAll(b(b0VarE));
            return false;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (f18 != Float.MAX_VALUE) {
            layoutParams.width = (int) f18;
        }
        if (f19 != Float.MAX_VALUE) {
            layoutParams.height = (int) f19;
        }
        if (f16 != Float.MAX_VALUE) {
            view.setX(f16);
        }
        if (f17 != Float.MAX_VALUE) {
            view.setY(f17);
        }
        view.requestLayout();
        ((LinkedList) list).add(new b0(view, i16, i18, i26));
        View view2 = this.f211986g;
        int iIndexOfChild = viewGroupC.indexOfChild(view2);
        if (viewGroupC.indexOfChild(view) != -1 || iIndexOfChild == -1) {
            return true;
        }
        viewGroupC.addView(view, iIndexOfChild);
        viewGroupC.removeView(view2);
        return true;
    }
}
