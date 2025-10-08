package te2;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class g1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f363939d;

    public g1(o2 o2Var) {
        this.f363939d = o2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException, NumberFormatException {
        LinkedList linkedList;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initView$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o2 o2Var = this.f363939d;
        MMActivity mMActivity = o2Var.f363996e;
        o2Var.K = new o3(mMActivity, 0, 2);
        View viewInflate = View.inflate(mMActivity, R.layout.f44996au1, null);
        oj.o0(((TextView) viewInflate.findViewById(R.id.ir5)).getPaint(), 0.8f);
        View viewFindViewById = viewInflate.findViewById(R.id.f42120ir2);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new c2(o2Var));
        }
        o3 o3Var = o2Var.K;
        if (o3Var != null) {
            o3Var.r(viewInflate);
        }
        RecyclerView recyclerView = new RecyclerView(mMActivity, null);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(mMActivity, 1, false));
        r2 r2Var = new r2();
        f fVar = o2Var.f363997f;
        if (fVar != null) {
            e eVar = ((x0) fVar).f364124y;
            linkedList = eVar.f363910k;
            if (linkedList.isEmpty()) {
                eVar.e();
            }
        } else {
            linkedList = null;
        }
        r2Var.f364053d = linkedList;
        r2Var.f364054e = new d2(o2Var);
        recyclerView.setAdapter(r2Var);
        o3 o3Var2 = o2Var.K;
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
        o3 o3Var3 = o2Var.K;
        if (o3Var3 != null) {
            o3Var3.A();
        }
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).hc(yc2.g1.f433881f, "");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initView$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
