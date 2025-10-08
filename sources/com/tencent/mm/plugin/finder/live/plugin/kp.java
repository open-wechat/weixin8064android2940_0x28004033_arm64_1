package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class kp implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f107214d;

    public kp(nr nrVar) {
        this.f107214d = nrVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        nr nrVar = this.f107214d;
        View view = nrVar.E;
        kotlin.jvm.internal.o.f(view, "access$getRoleView$p(...)");
        nrVar.getClass();
        if (view.isShown()) {
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ROLE_CHANGE_TIPS_SHOWN_BOOLEAN_SYNC;
            if (r2VarD.o(y2Var, false)) {
                View view2 = nrVar.F;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin", "checkRoleTipsLocation", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin", "checkRoleTipsLocation", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            rg0.j1.u().d().x(y2Var, Boolean.TRUE);
            Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
            int i16 = pointB.y;
            int i17 = pointB.x;
            if (nrVar.v0()) {
                i16 = i17;
            }
            int[] iArrS = ah0.v.s(view);
            int i18 = iArrS[0];
            int i19 = iArrS[1];
            Context context = nrVar.T;
            float dimension = (i16 - i19) - context.getResources().getDimension(R.dimen.f36459bj);
            View view3 = nrVar.F;
            view3.setPadding(view3.getPaddingLeft(), view3.getPaddingTop(), view3.getPaddingRight(), (int) dimension);
            float width = i18 + ((view.getWidth() / 2) - (context.getResources().getDimension(R.dimen.f36506cn) / 2));
            View view4 = nrVar.G;
            ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = (int) width;
                view4.setLayoutParams(layoutParams2);
            }
            View view5 = nrVar.F;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view5, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin", "checkRoleTipsLocation", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin", "checkRoleTipsLocation", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            nrVar.H.setOnClickListener(new rp(nrVar));
            view3.setOnTouchListener(new sp(nrVar));
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((yc2.p0) mVarC).Rb(27, null);
        }
    }
}
