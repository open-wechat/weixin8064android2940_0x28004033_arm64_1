package y62;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.plugin.finder.live.plugin.lf0;
import com.tencent.mm.plugin.finder.live.plugin.x00;
import com.tencent.mm.plugin.finder.live.widget.k20;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class gg implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sg f430736d;

    public gg(sg sgVar) {
        this.f430736d = sgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroupE1;
        oh5.l lVar;
        View viewFindViewById;
        View viewT3;
        k20 k20Var;
        sg sgVar = this.f430736d;
        ld0 ld0Var = (ld0) sgVar.E3(ld0.class);
        oh5.f0 f0Var = null;
        if (ld0Var == null || (viewGroupE1 = ld0Var.E1()) == null || !viewGroupE1.isShown()) {
            viewGroupE1 = null;
        }
        View viewT32 = sgVar.T3();
        if (viewGroupE1 == null || viewT32 == null) {
            lVar = null;
        } else {
            Rect rectQ = ah0.v.q(viewGroupE1);
            int i16 = rectQ.left;
            lVar = new oh5.l(Integer.valueOf(i16 + ((rectQ.right - i16) / 2)), Integer.valueOf(rectQ.top));
        }
        View viewT33 = sgVar.T3();
        if (viewT33 == null || (viewFindViewById = viewT33.findViewById(R.id.rvo)) == null) {
            viewFindViewById = null;
        } else {
            viewFindViewById.setOnClickListener(new eg(sgVar));
        }
        if (lVar != null && viewFindViewById != null) {
            int width = viewFindViewById.getWidth();
            int height = viewFindViewById.getHeight();
            int iIntValue = ((Number) lVar.f319907d).intValue();
            int iIntValue2 = ((Number) lVar.f319908e).intValue();
            int i17 = iIntValue - (width / 2);
            if (i17 < 0) {
                i17 = 0;
            }
            int i18 = com.tencent.mm.ui.nk.b(sgVar.B3()).x - width;
            if (i17 > i18) {
                i17 = i18;
            }
            viewFindViewById.setTranslationX(i17);
            View viewT34 = sgVar.T3();
            View viewFindViewById2 = viewT34 != null ? viewT34.findViewById(R.id.rvm) : null;
            if (viewFindViewById2 != null) {
                viewFindViewById2.setTranslationX(((iIntValue - viewFindViewById.getTranslationX()) - viewFindViewById.getPaddingLeft()) - (((Number) ((oh5.n) sgVar.A).getValue()).intValue() / 2));
            }
            viewFindViewById.setTranslationY((iIntValue2 - height) + ((Number) ((oh5.n) sgVar.B).getValue()).intValue());
            lf0 lf0Var = (lf0) sgVar.E3(lf0.class);
            if (lf0Var != null && (k20Var = lf0Var.f107320s) != null) {
                k20Var.k(false);
            }
            x00 x00Var = (x00) sgVar.E3(x00.class);
            if (x00Var != null) {
                x00Var.u1();
                f0Var = oh5.f0.f319900a;
            }
        }
        if (f0Var == null && (viewT3 = sgVar.T3()) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewT3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveGameTeamUpController$checkLocation$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewT3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewT3, "com/tencent/mm/plugin/finder/live/controller/LiveGameTeamUpController$checkLocation$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewT35 = sgVar.T3();
        if (viewT35 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(viewT35, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveGameTeamUpController$checkLocation$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewT35.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(viewT35, "com/tencent/mm/plugin/finder/live/controller/LiveGameTeamUpController$checkLocation$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
