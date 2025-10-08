package sz2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class z implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f360010d;

    public z(d0 d0Var) {
        this.f360010d = d0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        ArrayList arrayList;
        ArrayList arrayList2;
        qb3.o oVar = (qb3.o) obj;
        if ((oVar != null ? oVar.f335231a : null) == qb3.p.f335235f) {
            d0 d0Var = this.f360010d;
            String stringExtra = d0Var.getIntent().getStringExtra("label_name");
            if (stringExtra == null) {
                stringExtra = "";
            }
            WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) d0Var.f359843d).getValue()).k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (mvvmListA == null || (arrayList2 = mvvmListA.f143239o) == null) {
                arrayList = new ArrayList();
            } else {
                arrayList = new ArrayList(ph5.d0.q(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((s25.j) it.next()).f351530f);
                }
            }
            int size = arrayList.size();
            String str = stringExtra + '(' + size + ')';
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LabelTitleViewUIC", " size:" + size + " labelName:" + stringExtra + " labelId:" + ((String) ((oh5.n) d0Var.f359844e).getValue()), null);
            AppCompatActivity activity = d0Var.getActivity();
            MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
            if (mMActivity != null) {
                mMActivity.setMMTitle(str);
            }
        }
    }
}
