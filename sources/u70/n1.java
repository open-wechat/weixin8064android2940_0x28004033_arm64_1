package u70;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.i95;
import wq4.k95;

/* loaded from: classes.dex */
public final class n1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f370545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f370546e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k2 f370547f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i95 f370548g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f370549h;

    public n1(di5.l lVar, String str, k2 k2Var, i95 i95Var, View view) {
        this.f370545d = lVar;
        this.f370546e = str;
        this.f370547f = k2Var;
        this.f370548g = i95Var;
        this.f370549h = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/profile/remark/RecommendRemarkUIC$initRecommendPhone$1$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (((Boolean) this.f370545d.invoke(this.f370546e)).booleanValue()) {
            k2 k2Var = this.f370547f;
            ArrayList arrayList2 = (ArrayList) k2Var.f370524p;
            i95 i95Var = this.f370548g;
            arrayList2.add(i95Var);
            f0 f0Var = f0.f370466a;
            k95 k95VarG3 = k2Var.G3();
            String string = i95Var.getString(1);
            kotlin.jvm.internal.o.f(string, "getPhone(...)");
            kotlin.jvm.internal.o.g(k95VarG3, "<this>");
            LinkedList list = k95VarG3.getList(5);
            kotlin.jvm.internal.o.f(list, "getPhoneInfo(...)");
            f0Var.b(list, string).set(2, 1);
        }
        View view2 = this.f370549h;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/feature/profile/remark/RecommendRemarkUIC$initRecommendPhone$1$1$1$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/feature/profile/remark/RecommendRemarkUIC$initRecommendPhone$1$1$1$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/feature/profile/remark/RecommendRemarkUIC$initRecommendPhone$1$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
