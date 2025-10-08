package uk2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.cu2;
import wq4.h12;
import yc2.u3;

/* loaded from: classes3.dex */
public final class o1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f373793a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s1 f373794b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f373795c;

    public o1(kotlin.jvm.internal.h0 h0Var, s1 s1Var, String str) {
        this.f373793a = h0Var;
        this.f373794b = s1Var;
        this.f373795c = str;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        cu2 cu2Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean z16 = true;
        boolean z17 = fVar != null && fVar.f66520a == 0;
        String str = this.f373795c;
        kotlin.jvm.internal.h0 h0Var = this.f373793a;
        s1 s1Var = this.f373794b;
        if (z17 && fVar.f66521b == 0) {
            h12 h12Var = (h12) i62.k0.f267332v.a(fVar, new h12());
            LinkedList list = h12Var != null ? h12Var.getList(0) : null;
            h0Var.f292782d = list;
            s1Var.f373840n = (list == null || (cu2Var = (cu2) ph5.n0.X(list)) == null) ? null : cu2Var.getString(17);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            u3 u3Var = u3.f434628x0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("query", str);
            yc2.p0.Zb(p0Var, u3Var, null, null, null, null, null, 0, 0L, jSONObject, null, null, null, false, s1Var.f373840n, 7928, null);
        } else {
            String str2 = s1Var.f373830d;
            StringBuilder sb6 = new StringBuilder("search failed, errType = ");
            sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
            sb6.append(", errCode = ");
            sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
            com.tencent.mm.sdk.platformtools.m2.e(str2, sb6.toString(), null);
        }
        List<cu2> list2 = (List) h0Var.f292782d;
        View view = s1Var.f373835i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "showSearchResult", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "showSearchResult", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (list2 != null && !list2.isEmpty()) {
            z16 = false;
        }
        RecyclerView recyclerView = s1Var.f373837k;
        if (z16) {
            View view2 = s1Var.f373836j;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "showSearchResult", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "showSearchResult", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            recyclerView.setVisibility(4);
        } else {
            View view3 = s1Var.f373836j;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "showSearchResult", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "showSearchResult", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            recyclerView.setVisibility(0);
            bh0.a aVar = new bh0.a(new LinkedList(), null);
            ArrayList arrayList4 = new ArrayList(ph5.d0.q(list2, 10));
            for (cu2 cu2Var2 : list2) {
                kotlin.jvm.internal.o.g(cu2Var2, "<this>");
                arrayList4.add(new qd2.m0(cu2Var2));
            }
            aVar.f15864a.addAll(arrayList4);
            vk2.m1 m1Var = s1Var.f373838l;
            m1Var.getClass();
            kotlin.jvm.internal.o.g(str, "<set-?>");
            m1Var.C = str;
            m1Var.Z(aVar);
        }
        return oh5.f0.f319900a;
    }
}
