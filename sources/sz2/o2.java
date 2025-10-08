package sz2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.fj6;
import wq4.he4;

/* loaded from: classes.dex */
public final class o2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t2 f359944a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ he4 f359945b;

    public o2(t2 t2Var, he4 he4Var) {
        this.f359944a = t2Var;
        this.f359945b = he4Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar == null) {
            return null;
        }
        int i16 = fVar.f66520a;
        t2 t2Var = this.f359944a;
        if (i16 != 0 || fVar.f66521b != 0) {
            AppCompatActivity context = t2Var.getActivity();
            c4 c4Var = t2Var.f359986n;
            String string = t2Var.getActivity().getString(R.string.mba);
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
        WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) t2Var.f359979d).getValue()).k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        if (mvvmListA != null) {
            LinkedList<fj6> UserLabelInfoList = this.f359945b.f400749e;
            kotlin.jvm.internal.o.f(UserLabelInfoList, "UserLabelInfoList");
            ArrayList arrayList = new ArrayList(ph5.d0.q(UserLabelInfoList, 10));
            for (fj6 fj6Var : UserLabelInfoList) {
                s25.h hVar = s25.j.G;
                String UserName = fj6Var.f399124d;
                kotlin.jvm.internal.o.f(UserName, "UserName");
                arrayList.add(hVar.a(UserName, s25.j.V, 0));
            }
            mvvmListA.s(arrayList);
        }
        AppCompatActivity context2 = t2Var.getActivity();
        c4 c4Var2 = t2Var.f359986n;
        String string2 = t2Var.getActivity().getString(R.string.mb_);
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
        int i18 = c4.f198366n;
        b4 b4Var4 = new b4(context2);
        b4Var4.f198353c = string2;
        b4Var4.b(R.raw.check_mark_regular);
        b4Var4.c();
        return fVar;
    }
}
