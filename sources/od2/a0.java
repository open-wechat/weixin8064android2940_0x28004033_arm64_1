package od2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import dz0.na;
import java.util.ArrayList;
import org.json.JSONException;
import qb2.nc;
import wq4.rv1;

/* loaded from: classes.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f317970d;

    /* renamed from: e */
    public final /* synthetic */ rv1 f317971e;

    /* renamed from: f */
    public final /* synthetic */ z f317972f;

    /* renamed from: g */
    public final /* synthetic */ t0 f317973g;

    public a0(Context context, rv1 rv1Var, z zVar, t0 t0Var) {
        this.f317970d = context;
        this.f317971e = rv1Var;
        this.f317972f = zVar;
        this.f317973g = t0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        tb2.e eVarU2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        Context context = this.f317970d;
        kotlin.jvm.internal.o.f(context, "$context");
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_CONTACT", np2.c.e(context));
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_INFO", this.f317971e.toByteArray());
        boolean z16 = false;
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VISITOR", false);
        na naVar = (na) bv4.n0.c(na.class);
        Context context2 = this.f317972f.itemView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).Jc(context2, intent, 1013);
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null) {
            yk2.a aVar = this.f317973g.f318566o;
            if (aVar != null && (eVarU2 = aVar.U2()) != null && ((zd2.v0) eVarU2.a(zd2.v0.class)).P) {
                z16 = true;
            }
            w62.c.b(w62.c.f389175a, eVar, z16 ? 8 : 6, 1, null, 0, 24, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
