package dt;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;
import com.tencent.mm.sdk.platformtools.x8;
import f74.k8;
import f74.u7;
import gf5.jx;
import gf5.vc0;
import java.util.Map;
import vj.h9;
import vj.i9;

/* loaded from: classes7.dex */
public final class c1 extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        TingCategoryView tingCategoryView = (TingCategoryView) containerView.findViewById(R.id.tr_);
        if (tingCategoryView == null) {
            return;
        }
        rs.f fVar = this.f215885e;
        String strD = ct.a.d(item, fVar.t(), fVar.p(), fVar.s());
        jx jxVarQ = q(item);
        if (jxVarQ == null) {
            return;
        }
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        xn4.h hVar = item.f348870e;
        tingCategoryView.g(x74.d.a(context, hVar.getString(hVar.f329097d + 0), jxVarQ, strD));
        tingCategoryView.setContainerBackgroundColor(containerView.getContext().getResources().getColor(R.color.f35331b));
        tingCategoryView.setOnClickListener(new b1(this, item));
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        String string;
        Integer numM;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        jx jxVarQ = q(item);
        if (jxVarQ == null) {
            return;
        }
        x74.e eVar = new x74.e(null, 0, 0, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388607, null);
        rs.f fVar = this.f215885e;
        eVar.f421297c = (fVar.o() == 1 ? vc0.TingScene_Fav : vc0.TingScene_ChatHistory).f245476d;
        String strT = fVar.t();
        if ((strT == null || strT.length() == 0) && ((numM = fVar.m()) == null || (strT = numM.toString()) == null)) {
            strT = "";
        }
        eVar.f421305k = strT;
        boolean z16 = !wk5.n0.K(fVar.t());
        x74.f fVar2 = eVar.f421313s;
        if (z16) {
            Long lS = fVar.s();
            if (!x8.K0(lS != null ? lS.toString() : null)) {
                Map map = fVar2.f421321d;
                Long lS2 = fVar.s();
                if (lS2 == null || (string = lS2.toString()) == null) {
                    string = "";
                }
                map.put("msgid", string);
            }
            Map map2 = fVar2.f421321d;
            String str = eVar.f421305k;
            map2.put("chat", str != null ? str : "");
        } else {
            Map map3 = fVar2.f421321d;
            String str2 = eVar.f421305k;
            boolean z17 = x8.f182599a;
            map3.put("favid", str2 != null ? str2 : "");
        }
        if (!x8.K0(fVar.r())) {
            fVar2.f421321d.put("sourceuser", fVar.r());
        }
        h9 h9VarKa = ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((u7) h9VarKa).o(context, jxVarQ, fVar.o() == 1 ? vc0.TingScene_Fav : vc0.TingScene_ChatHistory, eVar, null);
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        TingCategoryView tingCategoryView = new TingCategoryView(context, null);
        tingCategoryView.setId(R.id.tr_);
        containerView.addView(tingCategoryView, -2, -2);
    }

    public final jx q(rs.b bVar) {
        String strK;
        jx jxVarU;
        kotlin.jvm.internal.o.g(bVar, "<this>");
        xn4.e0 e0VarA0 = bVar.f348870e.a0();
        if (e0VarA0 == null || (strK = e0VarA0.k()) == null || (jxVarU = x74.d.u(strK)) == null) {
            return null;
        }
        return jxVarU;
    }
}
