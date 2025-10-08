package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class f5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f116750d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(1);
        this.f116750d = finderProfileFeedUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view;
        kotlin.jvm.internal.o.g((IResponse) obj, "<anonymous parameter 0>");
        StringBuilder sb6 = new StringBuilder("[fetchEndCallback] totalSize=");
        FinderProfileFeedUIC finderProfileFeedUIC = this.f116750d;
        sb6.append(finderProfileFeedUIC.getFeedLoader().getSize());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileFeedUIC", sb6.toString(), null);
        finderProfileFeedUIC.getRlLayout().E(true);
        i75.c loadMoreFooter = finderProfileFeedUIC.getRlLayout().getLoadMoreFooter();
        if (loadMoreFooter != null && (view = loadMoreFooter.getView()) != null) {
            int iA = s65.x.a(view.getContext(), finderProfileFeedUIC.tabLayoutHeight());
            if (finderProfileFeedUIC.isSelfFlag() && finderProfileFeedUIC.getFeedLoader().getSize() > 0) {
                finderProfileFeedUIC.getRlLayout().B(s65.x.a(view.getContext(), 120.0f) + iA);
                View viewFindViewById = view.findViewById(R.id.hpy);
                if (viewFindViewById != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$onCreate$13", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$onCreate$13", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View viewFindViewById2 = viewFindViewById.findViewById(R.id.oas);
                    if (viewFindViewById2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$onCreate$13", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$onCreate$13", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        if (!((fk2.f3) bv4.n0.c(fk2.f3.class)).f230321o && finderProfileFeedUIC.getFeedLoader().getSize() > 0) {
                            ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230322p = true;
                            ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230321o = true;
                            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                            Context context = viewFindViewById2.getContext();
                            kotlin.jvm.internal.o.f(context, "getContext(...)");
                            f3Var.Af(context, false, true);
                        }
                        viewFindViewById2.setOnClickListener(new e5(finderProfileFeedUIC));
                    }
                }
            } else if (finderProfileFeedUIC.getFeedLoader().getSize() <= 0) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$onCreate$13", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$onCreate$13", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                finderProfileFeedUIC.getRlLayout().B(s65.x.a(view.getContext(), 120.0f) + iA);
            }
        }
        return oh5.f0.f319900a;
    }
}
