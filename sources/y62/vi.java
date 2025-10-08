package y62;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class vi implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f431986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kj f431987e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f431988f;

    public vi(FinderJumpInfo finderJumpInfo, kj kjVar, ViewGroup viewGroup) {
        this.f431986d = finderJumpInfo;
        this.f431987e = kjVar;
        this.f431988f = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveHeatController$setupClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kj kjVar = this.f431987e;
        FinderJumpInfo info = this.f431986d;
        if (info != null) {
            if (md2.k4.f304092a.A1()) {
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa qaVar = (pp2.qa) mVarC;
                yc2.i4 i4Var = yc2.i4.D1;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 2);
                pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            } else {
                bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                yc2.p0 p0Var = (yc2.p0) mVarC2;
                yc2.q3 q3Var = yc2.q3.N1;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", 2);
                yc2.p0.Ma(p0Var, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
            }
            boolean zI3 = kjVar.I3();
            ViewGroup viewGroup = this.f431988f;
            if (zI3) {
                kjVar.K3(new ui(viewGroup, info));
            } else {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                Context context = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                kotlin.jvm.internal.o.g(info, "info");
                y42.t2 t2Var = y42.t2.f429717a;
                y42.l0 l0Var = new y42.l0(info);
                l0Var.f429624n = 0;
                y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(kjVar.f431118m, "jumpinfo is null", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveHeatController$setupClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
