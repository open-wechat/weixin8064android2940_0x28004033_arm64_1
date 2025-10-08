package com.tencent.mm.plugin.brandservice.ui.userinfo.ui;

import android.view.View;
import android.widget.ProgressBar;
import androidx.lifecycle.k0;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class n implements k0 {

    /* renamed from: d */
    public final /* synthetic */ BrandServiceUserInfoManageUI f89207d;

    /* renamed from: e */
    public final /* synthetic */ RecyclerView f89208e;

    /* renamed from: f */
    public final /* synthetic */ View f89209f;

    /* renamed from: g */
    public final /* synthetic */ View f89210g;

    /* renamed from: h */
    public final /* synthetic */ ProgressBar f89211h;

    public n(BrandServiceUserInfoManageUI brandServiceUserInfoManageUI, RecyclerView recyclerView, View view, View view2, ProgressBar progressBar) {
        this.f89207d = brandServiceUserInfoManageUI;
        this.f89208e = recyclerView;
        this.f89209f = view;
        this.f89210g = view2;
        this.f89211h = progressBar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        qb3.p pVar = ((qb3.o) obj).f335231a;
        int i16 = BrandServiceUserInfoManageUI.f89184i;
        ArrayList arrayList = ((MvvmList) ((oh5.n) this.f89207d.f89186f).getValue()).f143239o;
        qb3.p pVar2 = qb3.p.f335235f;
        j jVar = h.f89202a;
        j jVar2 = g.f89201a;
        j jVar3 = i.f89203a;
        j jVar4 = (pVar == pVar2 && arrayList.isEmpty()) ? jVar3 : ((pVar == qb3.p.f335234e || pVar == qb3.p.f335233d) && arrayList.isEmpty()) ? jVar : jVar2;
        RecyclerView recyclerView = this.f89208e;
        kotlin.jvm.internal.o.f(recyclerView, "$recyclerView");
        int i17 = kotlin.jvm.internal.o.b(jVar4, jVar2) ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/brandservice/ui/userinfo/ui/BrandServiceUserInfoManageUI$onCreate$3", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        recyclerView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/brandservice/ui/userinfo/ui/BrandServiceUserInfoManageUI$onCreate$3", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View recyclerViewHeader = this.f89209f;
        kotlin.jvm.internal.o.f(recyclerViewHeader, "$recyclerViewHeader");
        int i18 = kotlin.jvm.internal.o.b(jVar4, jVar2) ? 0 : 8;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(i18));
        Collections.reverse(arrayList3);
        ie0.a.d(recyclerViewHeader, arrayList3.toArray(), "com/tencent/mm/plugin/brandservice/ui/userinfo/ui/BrandServiceUserInfoManageUI$onCreate$3", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        recyclerViewHeader.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(recyclerViewHeader, "com/tencent/mm/plugin/brandservice/ui/userinfo/ui/BrandServiceUserInfoManageUI$onCreate$3", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View noDataTvContainer = this.f89210g;
        kotlin.jvm.internal.o.f(noDataTvContainer, "$noDataTvContainer");
        int i19 = kotlin.jvm.internal.o.b(jVar4, jVar3) ? 0 : 8;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(i19));
        Collections.reverse(arrayList4);
        ie0.a.d(noDataTvContainer, arrayList4.toArray(), "com/tencent/mm/plugin/brandservice/ui/userinfo/ui/BrandServiceUserInfoManageUI$onCreate$3", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        noDataTvContainer.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(noDataTvContainer, "com/tencent/mm/plugin/brandservice/ui/userinfo/ui/BrandServiceUserInfoManageUI$onCreate$3", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ProgressBar initialLoading = this.f89211h;
        kotlin.jvm.internal.o.f(initialLoading, "$initialLoading");
        int i26 = kotlin.jvm.internal.o.b(jVar4, jVar) ? 0 : 8;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(Integer.valueOf(i26));
        Collections.reverse(arrayList5);
        ie0.a.d(initialLoading, arrayList5.toArray(), "com/tencent/mm/plugin/brandservice/ui/userinfo/ui/BrandServiceUserInfoManageUI$onCreate$3", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        initialLoading.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(initialLoading, "com/tencent/mm/plugin/brandservice/ui/userinfo/ui/BrandServiceUserInfoManageUI$onCreate$3", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
