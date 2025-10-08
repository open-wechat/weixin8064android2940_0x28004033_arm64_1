package y62;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class uj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wj f431912d;

    /* renamed from: e */
    public final /* synthetic */ int f431913e;

    public uj(wj wjVar, int i16) {
        this.f431912d = wjVar;
        this.f431913e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveHonorVisitorGuideController$realShowCard$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wj wjVar = this.f431912d;
        wjVar.getClass();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = (com.tencent.mm.ui.widget.dialog.r3) h0Var2.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        h0Var2.f292782d = com.tencent.mm.ui.widget.dialog.r3.g(wjVar.B3(), wjVar.B3().getString(R.string.zq), true, 3, new nj(h0Var));
        rb2.f1 f1Var = new rb2.f1(((zd2.x0) wjVar.business(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) wjVar.business(zd2.x0.class)).f444313m, 1, rb2.f1.f343955u.e(true));
        ma5.g gVarJ = f1Var.j();
        gVarJ.K(new mj(wjVar, h0Var2));
        gVarJ.m((MMActivity) wjVar.B3());
        h0Var.f292782d = f1Var;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 4);
        jSONObject.put("click_soure", this.f431913e);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.M1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveHonorVisitorGuideController$realShowCard$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
