package y62;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.Set;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.dp1;

/* loaded from: classes.dex */
public final class n9 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t9 f431323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f431324e;

    public n9(t9 t9Var, ViewGroup viewGroup) {
        this.f431323d = t9Var;
        this.f431324e = viewGroup;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws JSONException {
        dp1 dp1Var = (dp1) obj;
        com.tencent.mm.sdk.platformtools.m2.j("LiveAnchorGuideController", "try to show anchor guide bubble, id " + dp1Var.getString(0) + " type " + dp1Var.getInteger(1) + " text " + dp1Var.getString(2), null);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = (com.tencent.mm.plugin.finder.live.view.k0) this.f431324e;
        t9 t9Var = this.f431323d;
        t9Var.getClass();
        String string = dp1Var.getString(2);
        if (string != null) {
            View viewFindViewById = k0Var.findViewById(R.id.fbe);
            n82.b viewScope = k0Var.getViewScope();
            if (viewScope != null) {
                com.tencent.mm.plugin.finder.live.widget.dk dkVar = new com.tencent.mm.plugin.finder.live.widget.dk(t9Var.B3());
                dkVar.f111596b.setText(string);
                kotlin.jvm.internal.o.d(viewFindViewById);
                dkVar.f111598d = viewFindViewById;
                dkVar.f111597c = 8000L;
                dkVar.f111604j = com.tencent.mm.plugin.finder.live.widget.xj.f113636e;
                dkVar.f111605k = 130;
                dkVar.f111599e = new p9(t9Var, dp1Var);
                dkVar.b();
                t9Var.f431768n.put(Integer.valueOf(dp1Var.getInteger(1)), dkVar);
                if (!k0Var.isScreenClear()) {
                    Set set = t9Var.f431767m;
                    if (!ph5.n0.M(set, dp1Var.getString(0))) {
                        String string2 = dp1Var.getString(0);
                        if (string2 != null) {
                            set.add(string2);
                        }
                        dkVar.c(viewScope);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", "6");
                        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434008m, jSONObject.toString(), null, 4, null);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
