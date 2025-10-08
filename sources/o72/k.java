package o72;

import android.view.View;
import android.widget.RelativeLayout;
import b32.s1;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import ld2.u;
import org.json.JSONException;
import org.json.JSONObject;
import yc2.p0;
import yc2.q3;
import zd2.v0;
import zd2.x0;

/* loaded from: classes.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f317086d;

    public k(q qVar) {
        this.f317086d = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/screenshotshare/ShareEntranceController$onViewMount$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f317086d;
        qVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 2);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.H1, string, 0L, null, null, null, null, null, 252, null);
        q2 q2Var = qVar.f317105r;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        RelativeLayout relativeLayout = qVar.f317100m;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        s1 s1VarB = b32.h.f11556a.b(((v0) qVar.business(v0.class)).f444185n);
        String strG0 = s1VarB != null ? s1VarB.G0() : null;
        m2.j("FinderLiveScreenShotShareEntranceController", "#onEntranceClick live_id=" + ((x0) qVar.business(x0.class)).f444317q.getLong(0) + " nickname=" + strG0, null);
        qVar.f317106s = u.d(qVar, null, null, new j(qVar, strG0, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/screenshotshare/ShareEntranceController$onViewMount$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
