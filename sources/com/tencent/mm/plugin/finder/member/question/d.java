package com.tencent.mm.plugin.finder.member.question;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.ph;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class d extends ph {

    /* renamed from: e */
    public final /* synthetic */ s f114398e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(s sVar, FinderRefreshLayout rlLayout) {
        super(rlLayout);
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        this.f114398e = sVar;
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
        s sVar = this.f114398e;
        if (sVar.f114422f.getDataList().size() > sVar.f114422f.f101656h) {
            w wVar = sVar.f114423g;
            if (wVar != null) {
                wVar.f(false, sVar.f114426m);
                return;
            }
            return;
        }
        w wVar2 = sVar.f114423g;
        if (wVar2 != null) {
            View view = wVar2.f114458s;
            if (view == null) {
                kotlin.jvm.internal.o.o("footer");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "hideFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "hideFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
