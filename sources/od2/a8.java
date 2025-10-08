package od2;

import android.view.View;
import java.util.ArrayList;
import wq4.ar1;

/* loaded from: classes4.dex */
public final class a8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ar1 f317988d;

    /* renamed from: e */
    public final /* synthetic */ b8 f317989e;

    public a8(ar1 ar1Var, b8 b8Var) {
        this.f317988d = ar1Var;
        this.f317989e = b8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongSmartBoxAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("Choose smartbox ");
        ar1 ar1Var = this.f317988d;
        sb6.append(ar1Var.f395029f);
        sb6.append(", id ");
        sb6.append(ar1Var.f395028e);
        sb6.append(", real key ");
        sb6.append(ar1Var.f395030g);
        sb6.append(", type ");
        sb6.append(ar1Var.f395027d);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSongSmartBoxAdapter", sb6.toString(), null);
        ((kotlinx.coroutines.flow.p2) this.f317989e.f318028e.f443775f).e(ar1Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongSmartBoxAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
