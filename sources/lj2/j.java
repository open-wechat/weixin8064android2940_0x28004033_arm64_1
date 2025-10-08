package lj2;

import ah0.v;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.j0;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ap.g0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.w2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import zo.e0;

/* loaded from: classes9.dex */
public final class j extends w2 {
    public final Context E;
    public final b F;
    public RecyclerView G;
    public View H;
    public View I;

    /* renamed from: J */
    public View f298350J;
    public final m K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j(Context context, String username) throws Resources.NotFoundException {
        super(context);
        o.g(context, "context");
        o.g(username, "username");
        this.E = context;
        b bVar = new b(this);
        this.F = bVar;
        View viewInflate = ad.b(context).inflate(R.layout.dh7, (ViewGroup) null);
        viewInflate.setLayoutParams(new ConstraintLayout.LayoutParams(-1, (int) ((is4.a.k(context) + oj.p(context)) * eo2.a.f222480a.a(context))));
        this.f125232y.addView(viewInflate, 0);
        if (viewInflate instanceof ViewGroup) {
            this.G = (RecyclerView) viewInflate.findViewById(R.id.qd6);
            this.H = viewInflate.findViewById(R.id.ilp);
            this.I = viewInflate.findViewById(R.id.jsw);
            this.f298350J = viewInflate.findViewById(R.id.m2h);
            RecyclerView recyclerView = this.G;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(context));
            }
            RecyclerView recyclerView2 = this.G;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(bVar);
            }
            a();
            this.f125222o = true;
            k();
            View view = this.f298350J;
            if (view != null) {
                view.setOnClickListener(new i(this));
            }
        }
        m mVar = new m(username);
        this.K = mVar;
        j0 j0Var = mVar.f298354b;
        if (j0Var != null) {
            j0Var.observe((y) context, new a(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.w2
    public void i() {
        j();
        super.i();
    }

    public final void j() {
        m mVar = this.K;
        if (mVar == null || mVar.f298356d || mVar.f298355c) {
            return;
        }
        mVar.f298356d = true;
        bv4.m mVarC = n0.c(ap.i.class);
        o.f(mVarC, "getService(...)");
        k kVar = new k(mVar);
        l lVar = new l(mVar);
        String finderUsername = mVar.f298353a;
        o.g(finderUsername, "finderUsername");
        v.S(new e0(finderUsername, 2).j(), new g0(kVar, lVar));
    }

    public final void k() {
        RecyclerView recyclerView = this.G;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        View view = this.H;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "setLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "setLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.I;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "setLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "setLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = this.f298350J;
        if (view3 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "setLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "setLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
