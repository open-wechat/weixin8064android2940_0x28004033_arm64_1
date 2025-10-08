package od2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import org.json.JSONException;
import qb2.nc;
import wq4.it3;
import wq4.kx1;

/* loaded from: classes.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ kx1 f318209d;

    /* renamed from: e */
    public final /* synthetic */ Context f318210e;

    /* renamed from: f */
    public final /* synthetic */ FinderJumpInfo f318211f;

    /* renamed from: g */
    public final /* synthetic */ t0 f318212g;

    public h0(kx1 kx1Var, Context context, FinderJumpInfo finderJumpInfo, t0 t0Var) {
        this.f318209d = kx1Var;
        this.f318210e = context;
        this.f318211f = finderJumpInfo;
        this.f318212g = t0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        tb2.e eVarU2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$30", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kx1 kx1Var = this.f318209d;
        if (kx1Var.getInteger(1) == 15) {
            nc ncVar = nc.f334681a;
            tb2.e eVar = nc.E;
            if (eVar != null) {
                yk2.a aVar = this.f318212g.f318566o;
                boolean z16 = false;
                if (aVar != null && (eVarU2 = aVar.U2()) != null && ((zd2.v0) eVarU2.a(zd2.v0.class)).P) {
                    z16 = true;
                }
                w62.c.b(w62.c.f389175a, eVar, z16 ? 8 : 6, 11, null, 0, 24, null);
            }
        }
        int integer = kx1Var.getInteger(1);
        FinderJumpInfo info = this.f318211f;
        Context context = this.f318210e;
        if (integer == 15) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            kotlin.jvm.internal.o.f(context, "$context");
            it3 it3Var = new it3();
            it3Var.set(4, Float.valueOf(0.65f));
            kotlin.jvm.internal.o.g(info, "info");
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(info);
            l0Var.f429611c = it3Var;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        } else {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            kotlin.jvm.internal.o.f(context, "$context");
            kotlin.jvm.internal.o.g(info, "info");
            y42.t2 t2Var2 = y42.t2.f429717a;
            y42.l0 l0Var2 = new y42.l0(info);
            l0Var2.f429624n = 0;
            y42.t2.g(t2Var2, context, l0Var2, 0, null, 8, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$30", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
