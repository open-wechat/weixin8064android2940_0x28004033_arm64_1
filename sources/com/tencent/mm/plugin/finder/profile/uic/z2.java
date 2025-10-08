package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f117542d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(h3 h3Var) {
        super(0);
        this.f117542d = h3Var;
    }

    @Override // di5.a
    public Object invoke() {
        h3 h3Var = this.f117542d;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileDraftUIC", "onFetchEnd : " + h3Var.B3().getDataListJustForAdapter().size(), null);
        if (h3Var.B3().f101708h == com.tencent.mm.plugin.finder.feed.model.d6.f101915f) {
            h3Var.D3();
        } else {
            View f200111x = h3Var.C3().getF200111x();
            if (f200111x != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(f200111x, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileDraftUIC", "onFetchEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f200111x.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(f200111x, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileDraftUIC", "onFetchEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById = f200111x.findViewById(R.id.ili);
                if (viewFindViewById != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileDraftUIC", "onFetchEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileDraftUIC", "onFetchEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById2 = f200111x.findViewById(R.id.ilg);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileDraftUIC", "onFetchEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileDraftUIC", "onFetchEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
