package sz2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class f2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ List f359856a;

    /* renamed from: b */
    public final /* synthetic */ n2 f359857b;

    public f2(List list, n2 n2Var) {
        this.f359856a = list;
        this.f359857b = n2Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar == null) {
            return null;
        }
        int i16 = fVar.f66520a;
        n2 n2Var = this.f359857b;
        if (i16 != 0 || fVar.f66521b != 0) {
            AppCompatActivity context = n2Var.getActivity();
            c4 c4Var = n2Var.f359939g;
            String string = n2Var.getActivity().getString(R.string.mba);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            kotlin.jvm.internal.o.g(context, "context");
            if (c4Var != null) {
                b4 b4Var = c4Var.f198367d;
                b4Var.getClass();
                b4Var.f198353c = string;
                b4Var.b(R.raw.icons_filled_info);
                b4Var.e();
                return fVar;
            }
            int i17 = c4.f198366n;
            b4 b4Var2 = new b4(context);
            b4Var2.f198353c = string;
            b4Var2.b(R.raw.icons_filled_info);
            b4Var2.c();
            return fVar;
        }
        List listE = zu4.e.f447591a.e(this.f359856a);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listE, 10));
        Iterator it = ((ArrayList) listE).iterator();
        while (it.hasNext()) {
            d3 d3Var = (d3) it.next();
            s25.h hVar = s25.j.G;
            int i18 = s25.j.V;
            String strH1 = d3Var.h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            arrayList.add(u25.d.f369206i.a(n2Var.getActivity(), hVar.a(strH1, i18, 0), d3Var, i18, new u25.d(null, null, 0, 0, 0, 0, null, false, 255, null)));
        }
        WxRecyclerView wxRecyclerViewK = n2Var.L3().k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        if (mvvmListA != null) {
            MvvmList.o(mvvmListA, arrayList, false, 2, null);
        }
        AppCompatActivity context2 = n2Var.getActivity();
        c4 c4Var2 = n2Var.f359939g;
        String string2 = n2Var.getActivity().getString(R.string.mb5);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        kotlin.jvm.internal.o.g(context2, "context");
        if (c4Var2 != null) {
            b4 b4Var3 = c4Var2.f198367d;
            b4Var3.getClass();
            b4Var3.f198353c = string2;
            b4Var3.b(R.raw.check_mark_regular);
            b4Var3.e();
            return fVar;
        }
        int i19 = c4.f198366n;
        b4 b4Var4 = new b4(context2);
        b4Var4.f198353c = string2;
        b4Var4.b(R.raw.check_mark_regular);
        b4Var4.c();
        return fVar;
    }
}
