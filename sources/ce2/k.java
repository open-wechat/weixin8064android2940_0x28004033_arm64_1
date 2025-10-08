package ce2;

import android.app.Activity;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.q7;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import md2.k4;
import wq4.i35;

/* loaded from: classes.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f23204d;

    public k(t tVar) {
        this.f23204d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        com.tencent.mm.ui.widget.picker.b0 b0Var;
        o9.i iVar;
        Button button;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC$initLayout$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f23204d;
        tVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        k4 k4Var = k4.f304092a;
        k4Var.Q0(arrayList2, R.string.e0q);
        k4.y0(k4Var, arrayList3, arrayList2.size(), 0, 4, null);
        tVar.A = new com.tencent.mm.ui.widget.picker.b0(tVar.getActivity(), arrayList2, arrayList3);
        int iC3 = tVar.C3();
        if (iC3 < 60) {
            iC3 = 60;
        }
        com.tencent.mm.ui.widget.picker.b0 b0Var2 = tVar.A;
        if (b0Var2 != null) {
            b0Var2.j(iC3 / 3600, (iC3 % 3600) / 60);
        }
        com.tencent.mm.ui.widget.picker.b0 b0Var3 = tVar.A;
        if (b0Var3 != null) {
            String string = tVar.getActivity().getResources().getString(R.string.e0_);
            Button button2 = b0Var3.f198842i;
            if (button2 != null) {
                button2.setText(string);
            }
        }
        com.tencent.mm.ui.widget.picker.b0 b0Var4 = tVar.A;
        if (b0Var4 != null) {
            b0Var4.f198850t = new r(tVar, arrayList2, arrayList3);
        }
        View viewInflate = LayoutInflater.from(tVar.getActivity()).inflate(R.layout.b0j, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.obc);
        i35 i35Var = (i35) tVar.C.getCustom(3);
        textView.setText(i35Var != null && i35Var.getInteger(0) == 2 ? tVar.getContext().getResources().getString(R.string.d_7) : tVar.getContext().getResources().getString(R.string.d_6));
        com.tencent.mm.ui.widget.picker.b0 b0Var5 = tVar.A;
        if (b0Var5 != null) {
            int color = tVar.getActivity().getResources().getColor(R.color.f35895oq);
            Button button3 = b0Var5.f198843m;
            if (button3 != null) {
                button3.setTextColor(color);
            }
        }
        com.tencent.mm.ui.widget.picker.b0 b0Var6 = tVar.A;
        if (b0Var6 != null) {
            b0Var6.h(2);
        }
        com.tencent.mm.ui.widget.picker.b0 b0Var7 = tVar.A;
        if (b0Var7 != null && (button = b0Var7.f198842i) != null) {
            button.setBackgroundResource(R.drawable.f38499a12);
        }
        com.tencent.mm.ui.widget.picker.b0 b0Var8 = tVar.A;
        if (b0Var8 != null) {
            b0Var8.g(viewInflate);
        }
        com.tencent.mm.ui.widget.picker.b0 b0Var9 = tVar.A;
        if (b0Var9 != null) {
            b0Var9.l();
        }
        Activity context = tVar.getContext();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if ((mMActivity != null && j45.t.b(mMActivity)) && (b0Var = tVar.A) != null && (iVar = b0Var.f198837d) != null) {
            q7.a(iVar, tVar.getContext());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC$initLayout$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
