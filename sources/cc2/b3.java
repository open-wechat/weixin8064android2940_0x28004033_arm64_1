package cc2;

import android.view.View;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.fz1;

/* loaded from: classes.dex */
public final class b3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fz1 f22094d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LoadingSwitchBtn f22095e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h3 f22096f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p8 f22097g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22098h;

    public b3(fz1 fz1Var, LoadingSwitchBtn loadingSwitchBtn, h3 h3Var, p8 p8Var, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f22094d = fz1Var;
        this.f22095e = loadingSwitchBtn;
        this.f22096f = h3Var;
        this.f22097g = p8Var;
        this.f22098h = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption$addItem$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LoadingSwitchBtn loadingSwitchBtn = this.f22095e;
        Integer numValueOf = Integer.valueOf(!loadingSwitchBtn.f197967x ? 1 : 0);
        fz1 config = this.f22094d;
        config.set(0, numValueOf);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "2");
        jSONObject.put("switch_result", loadingSwitchBtn.f197967x ? "1" : "0");
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 33L, jSONObject.toString(), null, 4, null);
        kotlinx.coroutines.x0 x0VarH = this.f22096f.h();
        if (x0VarH != null) {
            kotlinx.coroutines.l.d(x0VarH, null, null, new a3(this.f22097g, this.f22096f, this.f22094d, this.f22098h, null), 3, null);
        } else {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            kotlin.jvm.internal.o.g(config, "config");
            k32.i iVar = k32.i.f286015e;
            iVar.getClass();
            iVar.s(config, null);
            this.f22098h.h();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption$addItem$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
