package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class dd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ld f116695d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(ld ldVar) {
        super(0);
        this.f116695d = ldVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("[fetchEndCallback] totalSize=");
        ld ldVar = this.f116695d;
        sb6.append(ldVar.B3().getSize());
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, sb6.toString(), null);
        if (ldVar.getRlLayout().getLoadMoreFooter() != null) {
            ldVar.getRlLayout().E(true);
            ldVar.getRlLayout().B(s65.x.a(ldVar.getContext(), 160.0f));
            View viewFindViewById = ldVar.findViewById(R.id.ilh);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileProductUIC$initFeedLoader$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileProductUIC$initFeedLoader$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = ldVar.findViewById(R.id.ilg);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileProductUIC$initFeedLoader$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileProductUIC$initFeedLoader$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
