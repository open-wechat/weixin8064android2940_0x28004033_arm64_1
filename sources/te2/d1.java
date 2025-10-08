package te2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import yc2.i4;

/* loaded from: classes6.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o2 f363892d;

    public d1(o2 o2Var) {
        this.f363892d = o2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initPrizeSourceChooser$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o2 o2Var = this.f363892d;
        MMActivity mMActivity = o2Var.f363996e;
        o2Var.M = new o3(mMActivity, 0, 2);
        View viewInflate = View.inflate(mMActivity, R.layout.der, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.q8_);
        textView.setText(textView.getContext().getResources().getString(R.string.drb));
        oj.o0(textView.getPaint(), 0.8f);
        View viewFindViewById = viewInflate.findViewById(R.id.q8a);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new h2(o2Var));
        }
        o3 o3Var = o2Var.M;
        if (o3Var != null) {
            o3Var.r(viewInflate);
        }
        RecyclerView recyclerView = new RecyclerView(mMActivity, null);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(mMActivity, 1, false));
        r2 r2Var = new r2();
        f fVar = o2Var.f363997f;
        r2Var.f364053d = fVar != null ? ((x0) fVar).f364124y.f363904e : null;
        r2Var.f364054e = new i2(o2Var);
        recyclerView.setAdapter(r2Var);
        o3 o3Var2 = o2Var.M;
        if (o3Var2 != null) {
            o3Var2.j(recyclerView);
        }
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = nk.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
            }
        }
        o3 o3Var3 = o2Var.M;
        if (o3Var3 != null) {
            o3Var3.A();
        }
        if (((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Xd()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 19);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, i4.f434010o, jSONObject.toString(), null, 4, null);
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", 8);
            bv4.m mVarC2 = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf((qa) mVarC2, 6L, jSONObject2.toString(), null, 4, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initPrizeSourceChooser$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
