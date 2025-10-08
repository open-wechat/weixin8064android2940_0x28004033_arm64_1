package i45;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f266886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f266887e;

    public d1(g1 g1Var, x25.l0 l0Var) {
        this.f266886d = g1Var;
        this.f266887e = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/uic/SelectMassSendContactUIC$onCreate$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d90.g1 g1Var = (d90.g1) bv4.n0.c(d90.g1.class);
        g1 g1Var2 = this.f266886d;
        AppCompatActivity activity = g1Var2.getActivity();
        AppCompatActivity activity2 = g1Var2.getActivity();
        x25.l0 l0Var = this.f266887e;
        String string = activity2.getString(R.string.m67, Integer.valueOf(l0Var.f419610o.size()));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        Intent intentDa = ((c90.v0) g1Var).da(activity, string, l0Var.f419610o);
        d05.j0.a(intentDa, g1.class);
        j15.c cVar = new j15.c();
        cVar.f276078a.f276079a = g1Var2.getActivity();
        cVar.d(intentDa);
        cVar.a("com.tencent.mm.ui.mvvm.MvvmContactListUI");
        cVar.g(7);
        ie0.a.h(this, "com/tencent/mm/ui/uic/SelectMassSendContactUIC$onCreate$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
