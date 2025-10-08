package com.tencent.mm.plugin.finder.presenter.contract;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.k4;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLiveChargeIncomeContract;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import di5.l;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;", "Lsf2/j5;", "it", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes9.dex */
final class FinderLiveChargeIncomeContract$Presenter$onAttach$3 extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveChargeIncomeContract.Presenter f115802d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveChargeIncomeContract$Presenter$onAttach$3(FinderLiveChargeIncomeContract.Presenter presenter) {
        super(1);
        this.f115802d = presenter;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        o.g(it, "it");
        if (it instanceof k4) {
            StringBuilder sb6 = new StringBuilder("wecoinHotList.size:");
            k4 k4Var = (k4) it;
            LinkedList linkedList = k4Var.f102238a;
            sb6.append(linkedList.size());
            sb6.append(", totalWecoinHot:");
            long j16 = k4Var.f102239b;
            sb6.append(j16);
            m2.j("FinderLiveChargeIncomeContract.Presenter", sb6.toString(), null);
            boolean zIsEmpty = linkedList.isEmpty();
            FinderLiveChargeIncomeContract.Presenter presenter = this.f115802d;
            if (zIsEmpty) {
                FinderLiveChargeIncomeContract.ViewCallback viewCallback = presenter.f115800f;
                if (viewCallback != null) {
                    RecyclerView recyclerView = viewCallback.f115805f;
                    if (recyclerView == null) {
                        o.o("chargeCustomerRecyclerView");
                        throw null;
                    }
                    recyclerView.setVisibility(8);
                    View view = viewCallback.f115811o;
                    if (view == null) {
                        o.o("loadingView");
                        throw null;
                    }
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$ViewCallback", "showEmptyView", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderLiveWecoinHotLoader$LiveWecoinHotResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    a.f(view, "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$ViewCallback", "showEmptyView", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderLiveWecoinHotLoader$LiveWecoinHotResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                FinderLiveChargeIncomeContract.ViewCallback viewCallback2 = presenter.f115800f;
                if (viewCallback2 != null) {
                    TextView textView = viewCallback2.f115809m;
                    if (textView == null) {
                        o.o("userAmount");
                        throw null;
                    }
                    textView.setText(String.valueOf(linkedList.size()));
                    TextView textView2 = viewCallback2.f115810n;
                    if (textView2 == null) {
                        o.o("hotAmount");
                        throw null;
                    }
                    MMActivity mMActivity = viewCallback2.f115803d;
                    textView2.setText(j16 > 0 ? mMActivity.getResources().getString(R.string.d9_, md2.k4.f304092a.T(j16, 4)) : mMActivity.getResources().getString(R.string.d99));
                    RecyclerView recyclerView2 = viewCallback2.f115805f;
                    if (recyclerView2 == null) {
                        o.o("chargeCustomerRecyclerView");
                        throw null;
                    }
                    recyclerView2.setVisibility(0);
                    View view2 = viewCallback2.f115811o;
                    if (view2 == null) {
                        o.o("loadingView");
                        throw null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$ViewCallback", "showContentView", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderLiveWecoinHotLoader$LiveWecoinHotResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    a.f(view2, "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$ViewCallback", "showContentView", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderLiveWecoinHotLoader$LiveWecoinHotResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                WxRecyclerAdapter wxRecyclerAdapter = presenter.f115799e;
                if (wxRecyclerAdapter == null) {
                    o.o("adapter");
                    throw null;
                }
                wxRecyclerAdapter.notifyDataSetChanged();
            }
        }
        return f0.f319900a;
    }
}
