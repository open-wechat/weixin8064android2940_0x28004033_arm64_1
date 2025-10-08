package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.search.eventsearch.FinderActivitySearchLoader;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class zh extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderSelectActivityUI2 f104965d;

    /* renamed from: e */
    public final /* synthetic */ FinderActivitySearchLoader f104966e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh(FinderSelectActivityUI2 finderSelectActivityUI2, FinderActivitySearchLoader finderActivitySearchLoader) {
        super(1);
        this.f104965d = finderSelectActivityUI2;
        this.f104966e = finderActivitySearchLoader;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        androidx.recyclerview.widget.c2 adapter;
        int iIntValue = ((Number) obj).intValue();
        FinderActivitySearchLoader finderActivitySearchLoader = this.f104966e;
        int size = finderActivitySearchLoader.getDataList().size();
        FinderSelectActivityUI2 finderSelectActivityUI2 = this.f104965d;
        if (size == 0) {
            View view = finderSelectActivityUI2.loadingView;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI", "refreshWhenDataReady", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI", "refreshWhenDataReady", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderSelectActivityUI2.U6().setVisibility(0);
            finderSelectActivityUI2.V6().setVisibility(8);
        } else {
            View view2 = finderSelectActivityUI2.loadingView;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI", "refreshWhenDataReady", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI", "refreshWhenDataReady", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderSelectActivityUI2.U6().setVisibility(8);
            finderSelectActivityUI2.V6().setVisibility(0);
        }
        if (iIntValue == 0) {
            androidx.recyclerview.widget.c2 adapter2 = finderSelectActivityUI2.getRecyclerView().getAdapter();
            if (adapter2 != null) {
                adapter2.notifyDataSetChanged();
            }
        } else if (iIntValue < size && (adapter = finderSelectActivityUI2.getRecyclerView().getAdapter()) != null) {
            adapter.notifyItemRangeInserted(iIntValue, size - iIntValue);
        }
        finderSelectActivityUI2.V6().post(new rk2.n(iIntValue, finderSelectActivityUI2, size));
        JSONObject jSONObject = new JSONObject();
        FinderActivitySearchLoader finderActivitySearchLoader2 = finderSelectActivityUI2.B;
        if (finderActivitySearchLoader2 == null) {
            kotlin.jvm.internal.o.o("feedloader");
            throw null;
        }
        JSONObject jSONObjectPut = jSONObject.put("search_word", finderActivitySearchLoader2.f118238d).put("search_res_num", finderActivitySearchLoader.getDataList().size()).put("vst_id", finderSelectActivityUI2.C);
        fk2.x2 x2Var = fk2.x2.f230686a;
        AppCompatActivity context = finderSelectActivityUI2.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        x2Var.a("3", np2.c.e(context), jSONObjectPut);
        return oh5.f0.f319900a;
    }
}
