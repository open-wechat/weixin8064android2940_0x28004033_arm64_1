package t32;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.view.TouchableLayout;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class y implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wm.j f360537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f360538e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f360539f;

    public y(wm.j jVar, b0 b0Var, View view) {
        this.f360537d = jVar;
        this.f360538e = b0Var;
        this.f360539f = view;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/conv/FinderConversationAdapter$onCreateViewHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        wm.j jVar = this.f360537d;
        t tVar = (t) jVar.f20435i;
        v vVar = this.f360538e.f360399s;
        if (vVar != null) {
            int adapterPosition = jVar.getAdapterPosition();
            kotlin.jvm.internal.o.d(tVar);
            l0 l0Var = (l0) vVar;
            View view2 = this.f360539f;
            kotlin.jvm.internal.o.g(view2, "view");
            l0Var.f360456e = tVar;
            o55.r rVar = new o55.r(view2.getContext());
            rVar.L = l0Var;
            rVar.g(view2, adapterPosition, 0L, l0Var, l0Var, TouchableLayout.f200170d, TouchableLayout.f200171e);
            rVar.m();
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/conv/FinderConversationAdapter$onCreateViewHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
