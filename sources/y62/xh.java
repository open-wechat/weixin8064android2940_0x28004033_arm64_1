package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class xh implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ti f432168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f432169e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f432170f;

    public xh(ti tiVar, kotlin.jvm.internal.c0 c0Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f432168d = tiVar;
        this.f432169e = c0Var;
        this.f432170f = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomTextController$delCustomText$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ti tiVar = this.f432168d;
        com.tencent.mm.sdk.platformtools.m2.j(tiVar.f431805m, "[delCustomText] ok click", null);
        this.f432169e.f292771d = true;
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            ld2.u.f(k0Var, null, null, new wh(tiVar, null), 3, null);
        }
        this.f432170f.t();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomTextController$delCustomText$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
