package qz0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMobilePolicyUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindMobilePolicyUI f340990d;

    public d2(BindMobilePolicyUI bindMobilePolicyUI) {
        this.f340990d = bindMobilePolicyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindMobilePolicyUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindMobilePolicyUI bindMobilePolicyUI = this.f340990d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(bindMobilePolicyUI.getContext());
        r1Var.g(bindMobilePolicyUI.getString(R.string.agf));
        r1Var.m(R.string.agg);
        r1Var.a(true);
        r1Var.b(new c2(this));
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMobilePolicyUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
