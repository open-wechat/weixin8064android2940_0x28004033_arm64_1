package t42;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import wq4.dp0;
import wq4.mv0;

/* loaded from: classes2.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f361354d;

    /* renamed from: e */
    public final /* synthetic */ f1 f361355e;

    /* renamed from: f */
    public final /* synthetic */ dp0 f361356f;

    /* renamed from: g */
    public final /* synthetic */ View f361357g;

    /* renamed from: h */
    public final /* synthetic */ View f361358h;

    /* renamed from: i */
    public final /* synthetic */ mv0 f361359i;

    public x(c75.s0 s0Var, f1 f1Var, dp0 dp0Var, View view, View view2, mv0 mv0Var) {
        this.f361354d = s0Var;
        this.f361355e = f1Var;
        this.f361356f = dp0Var;
        this.f361357g = view;
        this.f361358h = view2;
        this.f361359i = mv0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$onBindView$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f361354d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int i16 = jzVar != null ? jzVar.f126830m : 0;
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        f1 f1Var = this.f361355e;
        long j16 = f1Var.f12657f;
        dp0 dp0Var = this.f361356f;
        LinkedList list = dp0Var != null ? dp0Var.getList(5) : null;
        if (list == null) {
            list = new LinkedList();
        }
        LinkedList linkedList = list;
        if (dp0Var == null || (string = dp0Var.getString(2)) == null) {
            string = "";
        }
        if (dp0Var == null || (string2 = dp0Var.getString(3)) == null) {
            string2 = "";
        }
        f1Var.Y = new com.tencent.mm.plugin.finder.view.l2(context2, j16, linkedList, i16, string, string2, wq4.d3.AdFeedbackBusinessType_PreMovieAd);
        com.tencent.mm.plugin.finder.view.l2 l2Var = f1Var.Y;
        if (l2Var != null) {
            l2Var.f124549p = new v(s0Var, dp0Var, this.f361358h, f1Var);
        }
        if (l2Var != null) {
            l2Var.f124548o = new w(f1Var, s0Var, this.f361359i);
        }
        if (l2Var != null) {
            l2Var.setFocusable(true);
        }
        f1.F(f1Var);
        com.tencent.mm.plugin.finder.view.l2 l2Var2 = f1Var.Y;
        if (l2Var2 != null) {
            View anchor = this.f361357g;
            kotlin.jvm.internal.o.g(anchor, "anchor");
            if (!l2Var2.f124551r) {
                l2Var2.getContentView().measure(0, 0);
                l2Var2.f124551r = true;
            }
            int measuredWidth = l2Var2.getContentView().getMeasuredWidth();
            int measuredHeight = l2Var2.getContentView().getMeasuredHeight();
            l2Var2.setWidth(measuredWidth);
            l2Var2.setHeight(measuredHeight);
            anchor.getLocationInWindow(new int[2]);
            View viewFindViewById = l2Var2.getContentView().findViewById(R.id.a4x);
            View viewFindViewById2 = l2Var2.getContentView().findViewById(R.id.a4q);
            View contentView = l2Var2.getContentView();
            kotlin.jvm.internal.o.f(contentView, "getContentView(...)");
            contentView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight2 = contentView.getMeasuredHeight();
            int[] iArr = new int[2];
            anchor.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            int i17 = iArr[0];
            rect.left = i17;
            rect.top = iArr[1];
            rect.right = i17 + anchor.getMeasuredWidth();
            rect.bottom = rect.top + anchor.getMeasuredHeight();
            Rect rect2 = new Rect();
            anchor.getWindowVisibleDisplayFrame(rect2);
            int i18 = rect.bottom + measuredHeight2 > rect2.height() ? -(measuredHeight2 + rect.height()) : 0;
            int measuredWidth2 = (anchor.getMeasuredWidth() - viewFindViewById.getMeasuredWidth()) / 2;
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = measuredWidth2 - l2Var2.f124550q;
            } else {
                marginLayoutParams = null;
            }
            viewFindViewById.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.rightMargin = measuredWidth2 - l2Var2.f124550q;
            } else {
                marginLayoutParams2 = null;
            }
            viewFindViewById2.setLayoutParams(marginLayoutParams2);
            if (i18 < 0) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            l2Var2.setAnimationStyle(i18 < 0 ? R.style.np : R.style.nq);
            l2Var2.showAsDropDown(anchor, 0, i18, 8388613);
            float f16 = oj.C() ? 0.1f : 0.5f;
            try {
                View rootView = l2Var2.getContentView().getRootView();
                Object systemService = l2Var2.f124536c.getSystemService("window");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                WindowManager windowManager = (WindowManager) systemService;
                ViewGroup.LayoutParams layoutParams3 = rootView.getLayoutParams();
                WindowManager.LayoutParams layoutParams4 = layoutParams3 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.flags |= 2;
                    layoutParams4.dimAmount = f16;
                    windowManager.updateViewLayout(rootView, layoutParams4);
                }
            } catch (Throwable unused) {
            }
            kotlin.jvm.internal.o.f(String.format("pw:%s, ph:%s", Arrays.copyOf(new Object[]{Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight)}, 2)), "format(...)");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$onBindView$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
