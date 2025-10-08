package od2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.qo;
import com.tencent.mm.plugin.finder.live.plugin.to;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import org.json.JSONException;
import qb2.nc;

/* loaded from: classes.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f318095d;

    /* renamed from: e */
    public final /* synthetic */ FinderJumpInfo f318096e;

    /* renamed from: f */
    public final /* synthetic */ t0 f318097f;

    public e0(z zVar, FinderJumpInfo finderJumpInfo, t0 t0Var) {
        this.f318095d = zVar;
        this.f318096e = finderJumpInfo;
        this.f318097f = t0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        tb2.e eVarU2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$22", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qo qoVar = to.f108437p;
        Context context = this.f318095d.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        qoVar.a(context, this.f318096e);
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null) {
            yk2.a aVar = this.f318097f.f318566o;
            boolean z16 = false;
            if (aVar != null && (eVarU2 = aVar.U2()) != null && ((zd2.v0) eVarU2.a(zd2.v0.class)).P) {
                z16 = true;
            }
            w62.c.b(w62.c.f389175a, eVar, z16 ? 8 : 6, 8, null, 0, 24, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$22", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
