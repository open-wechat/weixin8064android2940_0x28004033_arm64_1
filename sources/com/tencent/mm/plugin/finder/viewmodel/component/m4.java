package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class m4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAtFeedManageUIC f127078d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(FinderAtFeedManageUIC finderAtFeedManageUIC) {
        super(0);
        this.f127078d = finderAtFeedManageUIC;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("[fetchEndCallback] totalSize=");
        FinderAtFeedManageUIC finderAtFeedManageUIC = this.f127078d;
        sb6.append(finderAtFeedManageUIC.D3().getSize());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AtFeedManageUIC", sb6.toString(), null);
        finderAtFeedManageUIC.F3().setHasBottomMore(false);
        View f200111x = finderAtFeedManageUIC.F3().getF200111x();
        if (f200111x != null) {
            TextView textView = (TextView) f200111x.findViewById(R.id.ili);
            if (textView != null) {
                textView.setText(R.string.f47781el3);
            }
            TextView textView2 = (TextView) f200111x.findViewById(R.id.ili);
            if (textView2 != null) {
                textView2.setTextColor(finderAtFeedManageUIC.getActivity().getResources().getColor(R.color.FG_2));
            }
            TextView textView3 = (TextView) f200111x.findViewById(R.id.ili);
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            View viewFindViewById = f200111x.findViewById(R.id.ilg);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderAtFeedManageUIC$initLoader$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderAtFeedManageUIC$initLoader$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
