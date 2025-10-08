package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class nl extends mi {

    /* renamed from: r */
    public int f102712r;

    /* renamed from: s */
    public boolean f102713s;

    /* renamed from: t */
    public float f102714t;

    /* renamed from: u */
    public boolean f102715u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl(MMActivity context, kl presenter, int i16, int i17) {
        super(context, presenter, i16, i17);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public View g() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public void p(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        super.p(data);
        l0 l0Var = this.f103031e;
        kotlin.jvm.internal.o.e(l0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderMemberTimelineUIContract.Presenter");
        kl klVar = (kl) l0Var;
        int i16 = klVar.f101344w;
        if ((i16 == 9 || i16 == 10 || !ff2.f.f228669a.d(Integer.valueOf(klVar.f101343v))) ? false : true) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutL = l();
            View viewInflate = com.tencent.mm.ui.ad.b(this.f103030d).inflate(R.layout.bs8, (ViewGroup) null);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            refreshLoadMoreLayoutL.setLoadMoreFooter(viewInflate);
        }
        if (this.f102713s) {
            RecyclerView recyclerView = getRecyclerView();
            kotlin.jvm.internal.o.e(recyclerView, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView");
            ((FinderRecyclerView) recyclerView).setInterceptTouchEventListener(new ml(this, klVar));
        }
    }
}
