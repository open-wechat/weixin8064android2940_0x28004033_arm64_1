package wk2;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveFixClickIssueRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import org.json.JSONObject;
import wq4.in2;
import zd2.c6;

/* loaded from: classes3.dex */
public final class d4 {

    /* renamed from: a */
    public final uk2.h1 f392849a;

    /* renamed from: b */
    public final View f392850b;

    /* renamed from: c */
    public final String f392851c;

    /* renamed from: d */
    public final vk2.v1 f392852d;

    /* renamed from: e */
    public final RecyclerView f392853e;

    /* renamed from: f */
    public List f392854f;

    /* renamed from: g */
    public in2 f392855g;

    /* renamed from: h */
    public long f392856h;

    /* renamed from: i */
    public long f392857i;

    public d4(uk2.h1 internal, View rootView) {
        kotlin.jvm.internal.o.g(internal, "internal");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f392849a = internal;
        this.f392850b = rootView;
        this.f392851c = "FinderShoppingTagHolder";
        vk2.v1 v1Var = new vk2.v1(this);
        this.f392852d = v1Var;
        RecyclerView recyclerView = (RecyclerView) rootView.findViewById(R.id.qdg);
        recyclerView.setAdapter(v1Var);
        recyclerView.setLayoutManager(new LinearLayoutManager(rootView.getContext(), 0, false));
        this.f392853e = recyclerView;
        this.f392854f = ph5.p0.f327427d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    public final void a(in2 labelInfo, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(labelInfo, "labelInfo");
        View view = this.f392850b;
        if (z16) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("commerceAction", 1042);
            jSONObject.put("cate_id", labelInfo.getLong(2));
            jSONObject.put("tab_name", labelInfo.getString(0));
            if (kotlin.jvm.internal.o.b(labelInfo.getString(0), view.getContext().getString(R.string.ewi))) {
                jSONObject.put("tab_type", 3);
            }
            in2 in2Var = this.f392855g;
            if (in2Var != null) {
                jSONObject.put("last_cate_id", in2Var.getLong(2));
                jSONObject.put("last_tab_name", in2Var.getString(0));
                if (kotlin.jvm.internal.o.b(in2Var.getString(0), view.getContext().getString(R.string.ewi))) {
                    jSONObject.put("last_tab_type", 3);
                } else {
                    jSONObject.put("last_tab_type", in2Var.getLong(2) == 0 ? 2 : 1);
                }
            }
            jSONObject.put("last_tab_duration", kc.c() - this.f392857i);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Zb((yc2.p0) mVarC, yc2.u3.L, null, "", null, null, null, 0, 0L, jSONObject, null, null, null, false, null, 16120, null);
            com.tencent.mm.sdk.platformtools.m2.j(this.f392851c, "reportClick json = " + jSONObject, null);
            in2 in2Var2 = this.f392855g;
            if (!kotlin.jvm.internal.o.b(in2Var2 != null ? in2Var2.getString(0) : null, labelInfo.getString(0))) {
                this.f392857i = kc.c();
            }
        }
        this.f392855g = labelInfo;
        this.f392852d.notifyDataSetChanged();
        uk2.h1 h1Var = this.f392849a;
        h1Var.getClass();
        int integer = labelInfo.getInteger(4);
        tb2.e eVar = h1Var.f373698f;
        if (integer == 2) {
            uk2.v1 v1Var = h1Var.Q;
            if (v1Var == null) {
                v1Var = new uk2.v1(h1Var.f373696d, eVar);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "live " + ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0) + " pairing tab init", null);
                h1Var.Q = v1Var;
            }
            uk2.v1 v1Var2 = h1Var.Q;
            if (v1Var2 != null) {
                View view2 = v1Var2.f373869c;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingParingTab", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingParingTab", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            h1Var.p().setVisibility(8);
            if (z16) {
                v1Var.a(true);
            }
        } else {
            uk2.v1 v1Var3 = h1Var.Q;
            if (v1Var3 != null) {
                View view3 = v1Var3.f373869c;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingParingTab", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingParingTab", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            h1Var.p().setVisibility(0);
            LinkedList list = labelInfo.getList(1);
            kotlin.jvm.internal.o.f(list, "getProduct_ids(...)");
            boolean zIsEmpty = list.isEmpty();
            vk2.l1 l1Var = h1Var.M;
            if (zIsEmpty) {
                l1Var.Z(((c6) eVar.a(c6.class)).f443652o);
            } else {
                ?? B = ((c6) eVar.a(c6.class)).f443652o.b(new uk2.f(list));
                if (h1Var.x()) {
                    int iC = ph5.b1.c(ph5.d0.q(B, 10));
                    if (iC < 16) {
                        iC = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
                    Iterator it = ((ArrayList) B).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        sf2.j5 j5Var = (sf2.j5) next;
                        qd2.m0 m0Var = j5Var instanceof qd2.m0 ? (qd2.m0) j5Var : null;
                        linkedHashMap.put(m0Var != null ? Long.valueOf(m0Var.f335607w) : null, next);
                    }
                    B = new ArrayList();
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        sf2.j5 j5Var2 = (sf2.j5) linkedHashMap.get(Long.valueOf(((Number) it5.next()).longValue()));
                        if (j5Var2 != null) {
                            B.add(j5Var2);
                        }
                    }
                }
                l1Var.Z(new bh0.a(B, null));
            }
            if (z16) {
                FinderLiveFixClickIssueRecyclerView finderLiveFixClickIssueRecyclerViewP = h1Var.p();
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(finderLiveFixClickIssueRecyclerViewP, arrayList3.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "applyProductFilter", "(Ljava/util/List;Z)V", "Undefined", "scrollToPosition", "(I)V");
                finderLiveFixClickIssueRecyclerViewP.Z0(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(finderLiveFixClickIssueRecyclerViewP, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "applyProductFilter", "(Ljava/util/List;Z)V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
        RecyclerView.LayoutManager layoutManager = this.f392853e.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        c4 c4Var = new c4(view.getContext());
        c4Var.f7684a = i16;
        linearLayoutManager.startSmoothScroll(c4Var);
    }
}
