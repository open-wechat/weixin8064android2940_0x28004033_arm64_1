package vi2;

import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.zh2;

/* loaded from: classes2.dex */
public final class y4 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ z4 f382451a;

    public y4(z4 z4Var) {
        this.f382451a = z4Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            if (!((zh2) fVar.f66523d).getList(1).isEmpty()) {
                z4 z4Var = this.f382451a;
                z4Var.f382460e = true;
                z4Var.f382461f = ((zh2) fVar.f66523d).getList(1).size();
                LinkedList list = ((zh2) fVar.f66523d).getList(1);
                kotlin.jvm.internal.o.f(list, "getUsual_topics(...)");
                z4Var.f382463h = list;
                LinearLayout linearLayout = (LinearLayout) z4Var.getActivity().findViewById(R.id.gca);
                z4Var.f382459d = linearLayout;
                if (linearLayout != null) {
                    linearLayout.setOnClickListener(v4.f382425d);
                }
                LinearLayout linearLayout2 = z4Var.f382459d;
                RecyclerView recyclerView = linearLayout2 != null ? (RecyclerView) linearLayout2.findViewById(R.id.gcb) : null;
                if (recyclerView != null) {
                    recyclerView.setLayoutManager(new LinearLayoutManager(z4Var.getActivity(), 0, false));
                    recyclerView.N(new w4(z4Var));
                    t4 t4Var = new t4(list, new x4(z4Var));
                    z4Var.f382464i = t4Var;
                    recyclerView.setAdapter(t4Var);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.PostTopicUIC", "[requestPostPreData] usual_topics.size=" + ((zh2) fVar.f66523d).getList(1).size(), null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.PostTopicUIC", "[requestPostPreData] errType=" + fVar.f66520a + " errCode=" + fVar.f66521b + " errMsg=" + fVar.f66522c, null);
        }
        return oh5.f0.f319900a;
    }
}
