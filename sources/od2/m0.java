package od2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import qb2.nc;
import wq4.nx1;

/* loaded from: classes.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t0 f318376d;

    /* renamed from: e */
    public final /* synthetic */ nx1 f318377e;

    public m0(t0 t0Var, nx1 nx1Var) {
        this.f318376d = t0Var;
        this.f318377e = nx1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        tb2.e eVarU2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t0 t0Var = this.f318376d;
        View.OnClickListener onClickListener = t0Var.f318567p;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null) {
            yk2.a aVar = t0Var.f318566o;
            boolean z16 = false;
            if (aVar != null && (eVarU2 = aVar.U2()) != null && ((zd2.v0) eVarU2.a(zd2.v0.class)).P) {
                z16 = true;
            }
            int i16 = z16 ? 8 : 6;
            w62.c cVar = w62.c.f389175a;
            String string = this.f318377e.getString(3);
            if (string == null) {
                string = "";
            }
            w62.c.b(cVar, eVar, i16, 3, string, 0, 16, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
