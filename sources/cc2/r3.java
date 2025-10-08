package cc2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class r3 extends dc2.c {

    /* renamed from: h, reason: collision with root package name */
    public final String f22600h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22600h = k() ? "anchorlive.more.morefunction.gift" : "startlive.more.morefunction.gift";
    }

    @Override // dc2.e
    public String g() {
        return this.f22600h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        b32.s1 s1VarC;
        boolean zK = k();
        p8 p8Var = this.f209953a;
        if (!zK) {
            ld2.g2 g2Var = ld2.g2.f297647a;
            l8 l8Var = p8Var.f22527g;
            return g2Var.d((l8Var == null || (s1VarC = l8Var.c()) == null) ? 0L : s1VarC.field_liveSwitchFlag);
        }
        if (md2.k4.f304092a.P1(p8Var.f22517b) || !((zd2.v0) p8Var.c(zd2.v0.class)).f444145f3 || !((zd2.v0) p8Var.c(zd2.v0.class)).f444157h3) {
            return false;
        }
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("xlab");
        return true;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        Integer num2 = 1;
        if (k()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 6);
            if (num2 != null) {
                num2.intValue();
                jSONObject.put("type", num2.intValue());
            }
            jSONObject.put("sub_element", 3);
            jSONObject.put("sub_type", 1);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("element", 6);
            if (num2 != null) {
                num2.intValue();
                jSONObject2.put("type", num2.intValue());
            }
            jSONObject2.put("sub_element", 3);
            jSONObject2.put("sub_type", 1);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 37L, jSONObject2.toString(), null, 4, null);
        }
        View view = bottomSheet.f125216f;
        boolean zA4 = k() ? ((zd2.v0) p8Var.c(zd2.v0.class)).a4() : md2.k4.f304092a.U1(p8Var.f22517b);
        View viewFindViewById = view.findViewById(R.id.hxv);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRewardOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRewardOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LoadingSwitchBtn loadingSwitchBtnG = p8Var.g(view, R.id.ntm, zA4);
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            loadingSwitchBtnG.g(x0VarH, new l3(this, p8Var), new q3(this, view, loadingSwitchBtnG, p8Var, null));
        }
        bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
        qa.w4((qa) mVarC3, zA4 ? yc2.r1.f434414J : yc2.r1.I, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(k() ? yc2.p1.f434240f : yc2.p1.f434239e), null, null, null, null, false, 124, null);
        String string = ((TextView) view.findViewById(R.id.m2q)).getText().toString();
        View viewFindViewById2 = view.findViewById(R.id.hxv);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        s(string, viewFindViewById2, loadingSwitchBtnG);
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(R.id.m2p);
    }
}
