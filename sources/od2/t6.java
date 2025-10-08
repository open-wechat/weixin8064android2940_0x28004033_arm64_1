package od2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.g20;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.na;
import gf5.m20;
import gf5.vc0;
import java.util.ArrayList;
import org.json.JSONException;
import qb2.nc;
import wq4.ag2;
import wq4.hr1;
import wq4.w12;
import wq4.z15;

/* loaded from: classes.dex */
public final class t6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u6 f318582d;

    /* renamed from: e */
    public final /* synthetic */ rc2.n2 f318583e;

    public t6(u6 u6Var, rc2.n2 n2Var) {
        this.f318582d = u6Var;
        this.f318583e = n2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        oh5.f0 f0Var;
        md2.k4 k4Var;
        m20 m20VarS0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLivePromoteSubListAdapter$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        u6 u6Var = this.f318582d;
        u6Var.getClass();
        StringBuilder sb6 = new StringBuilder("[onItemClick] type:");
        rc2.n2 n2Var = this.f318583e;
        sb6.append(n2Var.getType());
        String string = sb6.toString();
        String str = u6Var.f318619g;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        tb2.e eVar = nc.E;
        if (eVar != null) {
            Object data = n2Var.getData();
            if (data instanceof w12) {
                Object data2 = n2Var.getData();
                w12 w12Var = data2 instanceof w12 ? (w12) data2 : null;
                if (w12Var != null) {
                    com.tencent.mm.plugin.finder.live.plugin.o.f107658n.a(context, eVar, str, new qd2.h0(w12Var));
                }
            } else if (data instanceof z15) {
                Object data3 = n2Var.getData();
                z15 z15Var = data3 instanceof z15 ? (z15) data3 : null;
                if (z15Var != null) {
                    String string2 = z15Var.getString(4);
                    com.tencent.mm.sdk.platformtools.m2.j(str, "url: " + string2, null);
                    Intent intent = new Intent();
                    if (string2 == null) {
                        string2 = "";
                    }
                    intent.putExtra("rawUrl", string2);
                    intent.putExtra("convertActivityFromTranslucent", true);
                    oq4.l.n(context, "webview", ".ui.tools.WebViewUI", intent, 1011);
                }
            } else if (data instanceof FinderJumpInfo) {
                Object data4 = n2Var.getData();
                FinderJumpInfo finderJumpInfo = data4 instanceof FinderJumpInfo ? (FinderJumpInfo) data4 : null;
                if (finderJumpInfo != null) {
                    g20.f106696m.a(context, new qd2.b0(finderJumpInfo, n2Var.getType()));
                }
            } else if (data instanceof hr1) {
                Object data5 = n2Var.getData();
                hr1 hr1Var = data5 instanceof hr1 ? (hr1) data5 : null;
                if (hr1Var == null || (m20VarS0 = (k4Var = md2.k4.f304092a).S0(hr1Var)) == null) {
                    f0Var = null;
                } else {
                    k4Var.s2(context, m20VarS0, vc0.TingScene_Live_AnchorAddCategoryLiveHalfPage);
                    f0Var = oh5.f0.f319900a;
                }
                if (f0Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "jump ting but play info is null!", null);
                }
                tb2.e eVar2 = nc.E;
                if (eVar2 != null) {
                    w62.c.b(w62.c.f389175a, eVar2, 8, 12, null, 0, 24, null);
                }
            } else if (data instanceof ag2) {
                Object data6 = n2Var.getData();
                ag2 ag2Var = data6 instanceof ag2 ? (ag2) data6 : null;
                if (ag2Var != null) {
                    ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).Wd(context, null, null, ag2Var, true);
                    com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
                    if (k0Var != null) {
                        aj0.c.e(k0Var, aj0.b.C2, null, 2, null);
                    }
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(str, "[onItemClick] invalid item", null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLivePromoteSubListAdapter$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
