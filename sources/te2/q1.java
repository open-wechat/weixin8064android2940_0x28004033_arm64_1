package te2;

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

/* loaded from: classes6.dex */
public final class q1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f364044d;

    public q1(o2 o2Var) {
        this.f364044d = o2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        o2 o2Var = this.f364044d;
        MMActivity mMActivity = o2Var.f363996e;
        o2Var.L = new o3(mMActivity, 0, 2);
        View viewInflate = View.inflate(mMActivity, R.layout.f44996au1, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.ir5);
        textView.setText(textView.getContext().getResources().getString(R.string.drb));
        oj.o0(textView.getPaint(), 0.8f);
        View viewFindViewById = viewInflate.findViewById(R.id.f42120ir2);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new j2(o2Var));
        }
        o3 o3Var = o2Var.L;
        if (o3Var != null) {
            o3Var.r(viewInflate);
        }
        RecyclerView recyclerView = new RecyclerView(mMActivity, null);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(mMActivity, 1, false));
        r2 r2Var = new r2();
        f fVar = o2Var.f363997f;
        r2Var.f364053d = fVar != null ? (ArrayList) ((oh5.n) ((x0) fVar).f364124y.f363911l).getValue() : null;
        r2Var.f364054e = new k2(o2Var);
        recyclerView.setAdapter(r2Var);
        o3 o3Var2 = o2Var.L;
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
        o3 o3Var3 = o2Var.L;
        if (o3Var3 != null) {
            o3Var3.A();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
