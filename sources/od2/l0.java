package od2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import qb2.nc;
import wq4.px1;
import wq4.z15;

/* loaded from: classes.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ px1 f318352d;

    /* renamed from: e */
    public final /* synthetic */ t0 f318353e;

    /* renamed from: f */
    public final /* synthetic */ Context f318354f;

    public l0(px1 px1Var, t0 t0Var, Context context) {
        this.f318352d = px1Var;
        this.f318353e = t0Var;
        this.f318354f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        tb2.e eVarU2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = false;
        LinkedList list = this.f318352d.getList(0);
        kotlin.jvm.internal.o.f(list, "getInfos(...)");
        z15 z15Var = (z15) ph5.n0.X(list);
        String string = z15Var != null ? z15Var.getString(4) : null;
        t0 t0Var = this.f318353e;
        com.tencent.mm.sdk.platformtools.m2.j(t0Var.f318559e, "url: " + string, null);
        Intent intent = new Intent();
        if (string == null) {
            string = "";
        }
        intent.putExtra("rawUrl", string);
        intent.putExtra("convertActivityFromTranslucent", true);
        oq4.l.n(this.f318354f, "webview", ".ui.tools.WebViewUI", intent, 1011);
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null) {
            yk2.a aVar = t0Var.f318566o;
            if (aVar != null && (eVarU2 = aVar.U2()) != null && ((zd2.v0) eVarU2.a(zd2.v0.class)).P) {
                z16 = true;
            }
            w62.c.b(w62.c.f389175a, eVar, z16 ? 8 : 6, 7, null, 0, 24, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
