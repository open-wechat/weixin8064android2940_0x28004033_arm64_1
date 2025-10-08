package od2;

import android.content.Context;
import android.view.View;
import gf5.m20;
import gf5.vc0;
import java.util.ArrayList;
import org.json.JSONException;
import qb2.nc;

/* loaded from: classes.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m20 f318247d;

    /* renamed from: e */
    public final /* synthetic */ Context f318248e;

    /* renamed from: f */
    public final /* synthetic */ t0 f318249f;

    public i0(m20 m20Var, Context context, t0 t0Var) {
        this.f318247d = m20Var;
        this.f318248e = context;
        this.f318249f = t0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        oh5.f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$32", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null) {
            w62.c.b(w62.c.f389175a, eVar, 8, 12, null, 0, 24, null);
        }
        m20 m20Var = this.f318247d;
        if (m20Var != null) {
            md2.k4 k4Var = md2.k4.f304092a;
            Context context = this.f318248e;
            kotlin.jvm.internal.o.d(context);
            k4Var.s2(context, m20Var, vc0.TingScene_Live_AnchorAddCategoryLiveHalfPage);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f318249f.f318559e, "jump ting but play info is null!", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$32", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
