package th1;

import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.k7;
import hl.r2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class i1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o1 f364480d;

    public i1(o1 o1Var) {
        this.f364480d = o1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/uic/RoamSearchContactUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o1 o1Var = this.f364480d;
        ft4.f fVarD3 = o1Var.f364516g;
        if (fVarD3 == null) {
            fVarD3 = o1Var.D3();
            o1Var.f364516g = fVarD3;
        }
        if (fVarD3 != null) {
            fVarD3.v(new d(e.f364447h, null));
        }
        m2.j("RoamSearchContactUIC", "showSearchView", null);
        AppCompatActivity activity = o1Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        oh5.g gVar = o1Var.f364515f;
        ((MMActivity) activity).addSearchMenu(true, (k7) ((oh5.n) gVar).getValue());
        ((k7) ((oh5.n) gVar).getValue()).c(true);
        r2 r2Var = o1Var.f364514e;
        if (r2Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r2Var.d().setVisibility(0);
        r2 r2Var2 = o1Var.f364514e;
        if (r2Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        ListView listViewD = r2Var2.d();
        h1 h1Var = o1Var.f364513d;
        if (h1Var == null) {
            m2.j("RoamSearchContactUIC", "showSearchView, create new SearchResultAdapter", null);
            h1Var = new h1(new k1(o1Var, o1Var), new m1(o1Var));
            o1Var.f364513d = h1Var;
        }
        listViewD.setAdapter((ListAdapter) h1Var);
        r2 r2Var3 = o1Var.f364514e;
        if (r2Var3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r2Var3.d().setOnItemClickListener(new n1(o1Var));
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamSearchContactUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
