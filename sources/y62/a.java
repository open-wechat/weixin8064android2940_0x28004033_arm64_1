package y62;

import android.content.res.Resources;
import com.tencent.mm.R;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.dp1;

/* loaded from: classes.dex */
public final class a implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ g f430199d;

    public a(g gVar) {
        this.f430199d = gVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException, Resources.NotFoundException {
        oh5.f0 f0Var;
        dp1 dp1Var = (dp1) obj;
        if (dp1Var != null) {
            String string = dp1Var.getString(0);
            if (string == null) {
                string = "";
            }
            g gVar = this.f430199d;
            if (gVar.f430691q.contains(string)) {
                com.tencent.mm.sdk.platformtools.m2.s("CreateNextNoticeGuide", "observe: has shown this guide, msgId=".concat(string), null);
                return;
            }
            gVar.f430691q.add(string);
            com.tencent.mm.sdk.platformtools.m2.j("CreateNextNoticeGuide", "showBubble: show msgId=" + dp1Var.getString(0) + ", guideTitle=" + dp1Var.getString(2) + ", guideText=" + dp1Var.getString(3), null);
            gVar.W3(gVar);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.P1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            gVar.U3(new b(gVar));
            String string2 = dp1Var.getString(2);
            if (string2 == null || string2.length() == 0) {
                string2 = gVar.B3().getResources().getString(R.string.mn_);
            }
            String str = string2;
            String string3 = dp1Var.getString(3);
            if (string3 == null || string3.length() == 0) {
                string3 = gVar.B3().getResources().getString(R.string.mn9);
            }
            String string4 = gVar.B3().getResources().getString(R.string.mn8);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            gVar.X3(new u7(str, string3, string4, null, 0, 0, 48, null));
            gVar.T3(new f(gVar));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("CreateNextNoticeGuide", "observe: post null", null);
        }
    }
}
