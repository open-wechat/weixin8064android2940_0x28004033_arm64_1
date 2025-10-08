package com.tencent.mm.plugin.finder.member.all;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.ph;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class a extends ph {

    /* renamed from: e */
    public final /* synthetic */ m f114145e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(m mVar, FinderRefreshLayout rlLayout) {
        super(rlLayout);
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        this.f114145e = mVar;
    }

    @Override // com.tencent.mm.plugin.finder.view.ph
    public int a() {
        RecyclerView recyclerView = this.f124802d.getRecyclerView();
        c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter != null) {
            return wxRecyclerAdapter.X();
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    @Override // com.tencent.mm.plugin.finder.view.ph
    public void b() {
        m mVar = this.f114145e;
        if (mVar.f114165f.getDataList().size() > mVar.f114165f.f101643g) {
            q qVar = mVar.f114166g;
            if (qVar != null) {
                qVar.e(false, mVar.f114168i);
                return;
            }
            return;
        }
        q qVar2 = mVar.f114166g;
        if (qVar2 != null) {
            View view = qVar2.f114190r;
            if (view == null) {
                kotlin.jvm.internal.o.o("footer");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "hideFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "hideFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
