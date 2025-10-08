package hk1;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import tw4.e1;

/* loaded from: classes3.dex */
public final class z implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f262404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f262405e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BizPCRecentReadUI f262406f;

    public z(o oVar, b0 b0Var, BizPCRecentReadUI bizPCRecentReadUI) {
        this.f262404d = oVar;
        this.f262405e = b0Var;
        this.f262406f = bizPCRecentReadUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        t tVar = (t) obj;
        o oVar = this.f262404d;
        View view = oVar.f262379f;
        ProgressBar progressBar = view != null ? (ProgressBar) view.findViewById(R.id.aly) : null;
        View view2 = oVar.f262379f;
        View viewFindViewById = view2 != null ? view2.findViewById(R.id.alx) : null;
        boolean zB = kotlin.jvm.internal.o.b(tVar, r.f262391a);
        b0 b0Var = this.f262405e;
        if (zB) {
            r3 r3Var = b0Var.f262342d;
            if (!(r3Var != null && r3Var.isShowing())) {
                r3 r3VarP = e1.P(b0Var.getActivity(), "", b0Var.getString(R.string.ggd), true, false, null);
                b0Var.f262342d = r3VarP;
                if (r3VarP != null) {
                    r3VarP.show();
                }
            }
        } else {
            r3 r3Var2 = b0Var.f262342d;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            b0Var.f262342d = null;
        }
        TextView textView = (TextView) ((oh5.n) b0Var.f262344f).getValue();
        kotlin.jvm.internal.o.f(textView, "<get-emptyWordTv>(...)");
        int i16 = kotlin.jvm.internal.o.b(tVar, s.f262392a) ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(textView, arrayList.toArray(), "com/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$initStateObserve$1", "onChanged", "(Lcom/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$FinalListState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(textView, "com/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$initStateObserve$1", "onChanged", "(Lcom/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$FinalListState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = (View) ((oh5.n) b0Var.f262345g).getValue();
        kotlin.jvm.internal.o.f(view3, "<get-hasClosedContainer>(...)");
        int i17 = kotlin.jvm.internal.o.b(tVar, p.f262389a) ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$initStateObserve$1", "onChanged", "(Lcom/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$FinalListState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$initStateObserve$1", "onChanged", "(Lcom/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$FinalListState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f262406f.showOptionMenu(!kotlin.jvm.internal.o.b(tVar, r12));
        if (!(tVar instanceof q)) {
            if (oVar.f262379f != null) {
                oVar.B3().c0(r1.hashCode(), false);
            }
            WxRecyclerView recyclerView = oVar.getRecyclerView();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(recyclerView, arrayList3.toArray(), "com/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$initStateObserve$1", "onChanged", "(Lcom/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$FinalListState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            recyclerView.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$initStateObserve$1", "onChanged", "(Lcom/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$FinalListState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        WxRecyclerView recyclerView2 = oVar.getRecyclerView();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(recyclerView2, arrayList4.toArray(), "com/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$initStateObserve$1", "onChanged", "(Lcom/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$FinalListState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        recyclerView2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(recyclerView2, "com/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$initStateObserve$1", "onChanged", "(Lcom/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$FinalListState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = oVar.f262379f;
        if (view4 != null) {
            q qVar = (q) tVar;
            if (qVar.f262390a == u.f262393d) {
                oVar.B3().c0(view4.hashCode(), false);
                return;
            }
            oVar.B3().K(view4, -2, false);
            u uVar = qVar.f262390a;
            if (progressBar != null) {
                int i18 = uVar == u.f262394e ? 0 : 8;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Integer.valueOf(i18));
                Collections.reverse(arrayList5);
                ProgressBar progressBar2 = progressBar;
                ie0.a.d(progressBar2, arrayList5.toArray(), "com/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$initStateObserve$1", "onChanged", "(Lcom/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$FinalListState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                progressBar.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(progressBar2, "com/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$initStateObserve$1", "onChanged", "(Lcom/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$FinalListState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById != null) {
                int i19 = uVar == u.f262395f ? 0 : 8;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(Integer.valueOf(i19));
                Collections.reverse(arrayList6);
                View view5 = viewFindViewById;
                ie0.a.d(view5, arrayList6.toArray(), "com/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$initStateObserve$1", "onChanged", "(Lcom/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$FinalListState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$initStateObserve$1", "onChanged", "(Lcom/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$FinalListState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }
}
