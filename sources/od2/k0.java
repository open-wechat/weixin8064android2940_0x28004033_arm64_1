package od2;

import android.view.View;
import java.util.ArrayList;
import wq4.kx1;

/* loaded from: classes.dex */
public final class k0 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ t0 f318310d;

    /* renamed from: e */
    public final /* synthetic */ z f318311e;

    public k0(t0 t0Var, z zVar) {
        this.f318310d = t0Var;
        this.f318311e = zVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        di5.q qVar = this.f318310d.f318568q;
        if (qVar != null) {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLivePromoteInfoAnchor");
            qVar.invoke((kx1) tag, view, Integer.valueOf(this.f318311e.getAdapterPosition()));
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
