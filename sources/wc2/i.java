package wc2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import qb2.nc;

/* loaded from: classes.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f390487d;

    public i(n nVar) {
        this.f390487d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        x0 x0VarB;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/quota/widget/FinderLiveRestrictConsumeDialogWidget$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f390487d;
        nVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - nVar.f390505u;
        m2.j("RestrictConsumeDialogWidget", "rightBtnClick offestTime: " + jCurrentTimeMillis, null);
        l lVar = new l(nVar);
        long j16 = (long) nVar.f390503s;
        if (jCurrentTimeMillis >= j16) {
            lVar.invoke();
        } else {
            r3 r3VarG = r3.g(nVar.f111732d, a3.f181960a.getString(R.string.zq), false, 0, null);
            r3VarG.show();
            long j17 = j16 - jCurrentTimeMillis;
            m2.j("RestrictConsumeDialogWidget", "delay time: " + j17, null);
            k0 k0Var = nc.f334687d;
            if (k0Var == null || (x0VarB = k0Var.getViewScope()) == null) {
                x0VarB = y0.b();
            }
            o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(x0VarB, kotlinx.coroutines.internal.b0.f293133a, null, new j(j17, lVar, r3VarG, null), 2, null);
        }
        nVar.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/quota/widget/FinderLiveRestrictConsumeDialogWidget$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
