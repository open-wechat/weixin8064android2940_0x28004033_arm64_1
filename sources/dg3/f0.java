package dg3;

import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.k0;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.profile.ui.newbizinfo.auth.NewBizInfoRecordingUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class f0 implements k0 {

    /* renamed from: d */
    public final /* synthetic */ NewBizInfoRecordingUI f211166d;

    /* renamed from: e */
    public final /* synthetic */ RecyclerView f211167e;

    /* renamed from: f */
    public final /* synthetic */ TextView f211168f;

    /* renamed from: g */
    public final /* synthetic */ ProgressBar f211169g;

    public f0(NewBizInfoRecordingUI newBizInfoRecordingUI, RecyclerView recyclerView, TextView textView, ProgressBar progressBar) {
        this.f211166d = newBizInfoRecordingUI;
        this.f211167e = recyclerView;
        this.f211168f = textView;
        this.f211169g = progressBar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        qb3.p pVar = ((qb3.o) obj).f335231a;
        MvvmList mvvmList = this.f211166d.f145138f;
        if (mvvmList == null) {
            kotlin.jvm.internal.o.o("liveList");
            throw null;
        }
        ArrayList arrayList = mvvmList.f143239o;
        boolean z16 = true;
        if (!arrayList.isEmpty() && ((d) arrayList.get(0)).f211163e != 1) {
            z16 = false;
        }
        qb3.p pVar2 = qb3.p.f335235f;
        Object obj2 = b0.f211158a;
        Object obj3 = a0.f211153a;
        Object obj4 = c0.f211161a;
        Object obj5 = (pVar == pVar2 && z16) ? obj4 : ((pVar == qb3.p.f335234e || pVar == qb3.p.f335233d) && z16) ? obj2 : obj3;
        RecyclerView recyclerView = this.f211167e;
        kotlin.jvm.internal.o.f(recyclerView, "$recyclerView");
        int i16 = kotlin.jvm.internal.o.b(obj5, obj3) ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/newbizinfo/auth/NewBizInfoRecordingUI$onCreate$3", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        recyclerView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/profile/ui/newbizinfo/auth/NewBizInfoRecordingUI$onCreate$3", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView noDataTips = this.f211168f;
        kotlin.jvm.internal.o.f(noDataTips, "$noDataTips");
        int i17 = kotlin.jvm.internal.o.b(obj5, obj4) ? 0 : 8;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(i17));
        Collections.reverse(arrayList3);
        ie0.a.d(noDataTips, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/newbizinfo/auth/NewBizInfoRecordingUI$onCreate$3", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        noDataTips.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(noDataTips, "com/tencent/mm/plugin/profile/ui/newbizinfo/auth/NewBizInfoRecordingUI$onCreate$3", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ProgressBar initialProgressBar = this.f211169g;
        kotlin.jvm.internal.o.f(initialProgressBar, "$initialProgressBar");
        int i18 = kotlin.jvm.internal.o.b(obj5, obj2) ? 0 : 8;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(i18));
        Collections.reverse(arrayList4);
        ie0.a.d(initialProgressBar, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/newbizinfo/auth/NewBizInfoRecordingUI$onCreate$3", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        initialProgressBar.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(initialProgressBar, "com/tencent/mm/plugin/profile/ui/newbizinfo/auth/NewBizInfoRecordingUI$onCreate$3", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
