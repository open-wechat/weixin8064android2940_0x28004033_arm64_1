package od2;

import android.content.Context;
import android.view.View;
import dz0.na;
import java.util.ArrayList;
import org.json.JSONException;
import qb2.nc;

/* loaded from: classes.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f318108d;

    /* renamed from: e */
    public final /* synthetic */ t0 f318109e;

    public f0(Context context, t0 t0Var) {
        this.f318108d = context;
        this.f318109e = t0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String str;
        tb2.e eVarU2;
        tb2.e eVarU22;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        t0 t0Var = this.f318109e;
        if (eVar != null) {
            yk2.a aVar = t0Var.f318566o;
            boolean z16 = false;
            if (aVar != null && (eVarU22 = aVar.U2()) != null && ((zd2.v0) eVarU22.a(zd2.v0.class)).P) {
                z16 = true;
            }
            w62.c.b(w62.c.f389175a, eVar, z16 ? 8 : 6, 10, null, 0, 24, null);
        }
        na naVar = (na) bv4.n0.c(na.class);
        Context context = this.f318108d;
        kotlin.jvm.internal.o.f(context, "$context");
        yk2.a aVar2 = t0Var.f318566o;
        if (aVar2 == null || (eVarU2 = aVar2.U2()) == null || (str = ((zd2.v0) eVarU2.a(zd2.v0.class)).f444185n) == null) {
            str = "";
        }
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).Sf(context, null, str, 0, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
