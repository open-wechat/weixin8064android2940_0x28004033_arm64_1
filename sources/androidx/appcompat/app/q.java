package androidx.appcompat.app;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.h3;
import com.tencent.mm.R;
import g4.o1;
import g4.v2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class q implements g4.n0 {

    /* renamed from: a */
    public final /* synthetic */ g0 f5056a;

    public q(g0 g0Var) {
        this.f5056a = g0Var;
    }

    @Override // g4.n0
    public v2 a(View view, v2 v2Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i16;
        boolean z16;
        View view2;
        v2 v2VarF;
        boolean z17;
        int iE = v2Var.e();
        g0 g0Var = this.f5056a;
        ActionBarContextView actionBarContextView = g0Var.f4974t;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            i16 = iE;
            z16 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) g0Var.f4974t.getLayoutParams();
            if (g0Var.f4974t.isShown()) {
                if (g0Var.V == null) {
                    g0Var.V = new Rect();
                    g0Var.W = new Rect();
                }
                Rect rect = g0Var.V;
                Rect rect2 = g0Var.W;
                rect.set(0, iE, 0, 0);
                ViewGroup viewGroup = g0Var.f4979y;
                Method method = h3.f5463a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception unused) {
                    }
                }
                if (marginLayoutParams.topMargin != (rect2.top == 0 ? iE : 0)) {
                    marginLayoutParams.topMargin = iE;
                    View view3 = g0Var.A;
                    if (view3 == null) {
                        Context context = g0Var.f4962e;
                        View view4 = new View(context);
                        g0Var.A = view4;
                        view4.setBackgroundColor(context.getResources().getColor(R.color.b0));
                        g0Var.f4979y.addView(g0Var.A, -1, new ViewGroup.LayoutParams(-1, iE));
                    } else {
                        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                        if (layoutParams.height != iE) {
                            layoutParams.height = iE;
                            g0Var.A.setLayoutParams(layoutParams);
                        }
                    }
                    z17 = true;
                } else {
                    z17 = false;
                }
                z = g0Var.A != null;
                i16 = (g0Var.F || !z) ? iE : 0;
                boolean z18 = z;
                z = z17;
                z16 = z18;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                i16 = iE;
                z16 = false;
            } else {
                i16 = iE;
                z16 = false;
                z = false;
            }
            if (z) {
                g0Var.f4974t.setLayoutParams(marginLayoutParams);
            }
        }
        View view5 = g0Var.A;
        if (view5 != null) {
            int i17 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(view5, arrayList.toArray(), "androidx/appcompat/app/AppCompatDelegateImpl", "updateStatusGuard", "(I)I", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view5, "androidx/appcompat/app/AppCompatDelegateImpl", "updateStatusGuard", "(I)I", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (iE != i16) {
            v2VarF = v2Var.f(v2Var.c(), i16, v2Var.d(), v2Var.b());
            view2 = view;
        } else {
            view2 = view;
            v2VarF = v2Var;
        }
        return o1.i(view2, v2VarF);
    }
}
