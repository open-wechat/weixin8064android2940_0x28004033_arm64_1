package p62;

import android.view.View;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.be;
import qb2.nc;
import wq4.su1;

/* loaded from: classes3.dex */
public final class t1 extends s65.m0 {

    /* renamed from: a */
    public final Set f325137a = new LinkedHashSet();

    /* renamed from: b */
    public final /* synthetic */ u1 f325138b;

    public t1(u1 u1Var) {
        this.f325138b = u1Var;
    }

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) throws JSONException {
        String strValueOf;
        List list;
        od2.u uVar;
        be beVar;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
            if (h3Var instanceof od2.v) {
                boolean zX = nc.f334681a.x();
                u1 u1Var = this.f325138b;
                androidx.recyclerview.widget.c2 adapter = u1Var.getMusicRv().getAdapter();
                od2.y yVar = adapter instanceof od2.y ? (od2.y) adapter : null;
                su1 su1Var = (yVar == null || (list = yVar.f318703f) == null || (uVar = (od2.u) ph5.n0.Y(list, ((od2.v) h3Var).getAdapterPosition())) == null || (beVar = uVar.f318592b) == null) ? null : beVar.f334206a;
                if (su1Var == null || (strValueOf = su1Var.getString(9)) == null) {
                    strValueOf = String.valueOf(su1Var != null ? Integer.valueOf(su1Var.getInteger(0)) : null);
                }
                Set set = this.f325137a;
                if (!set.contains(strValueOf)) {
                    set.add(strValueOf);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", 2);
                    jSONObject.put("tab_type", u1Var.getType().f402084d);
                    jSONObject.put("base_listenid", su1Var != null ? su1Var.getString(9) : null);
                    if (zX) {
                        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        pp2.qa.L6((pp2.qa) mVarC, yc2.i4.J1, jSONObject.toString(), null, 4, null);
                    } else {
                        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                        yc2.a1 a1Var = yc2.a1.f433727e;
                        pp2.qa.wf((pp2.qa) mVarC2, 48L, jSONObject.toString(), null, 4, null);
                    }
                }
            }
        }
    }
}
