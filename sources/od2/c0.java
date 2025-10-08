package od2;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import qb2.nc;
import wq4.w12;

/* loaded from: classes.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t0 f318035d;

    /* renamed from: e */
    public final /* synthetic */ String f318036e;

    /* renamed from: f */
    public final /* synthetic */ w12 f318037f;

    /* renamed from: g */
    public final /* synthetic */ Context f318038g;

    public c0(t0 t0Var, String str, w12 w12Var, Context context) {
        this.f318035d = t0Var;
        this.f318036e = str;
        this.f318037f = w12Var;
        this.f318038g = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        tb2.e eVarU2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null) {
            String str = this.f318036e;
            t0 t0Var = this.f318035d;
            yk2.a aVar = t0Var.f318566o;
            boolean z16 = false;
            if (aVar != null && (eVarU2 = aVar.U2()) != null && ((zd2.v0) eVarU2.a(zd2.v0.class)).P) {
                z16 = true;
            }
            int i16 = z16 ? 8 : 6;
            w62.c cVar = w62.c.f389175a;
            w12 w12Var = this.f318037f;
            cVar.a(eVar, i16, 4, str, w12Var.getInteger(10));
            com.tencent.mm.plugin.finder.live.plugin.j jVar = com.tencent.mm.plugin.finder.live.plugin.o.f107658n;
            Context context = this.f318038g;
            kotlin.jvm.internal.o.d(context);
            jVar.a(context, eVar, t0Var.f318559e, new qd2.h0(w12Var));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
