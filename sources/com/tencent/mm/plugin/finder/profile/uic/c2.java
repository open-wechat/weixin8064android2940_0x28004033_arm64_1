package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g2 f116649d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(g2 g2Var) {
        super(0);
        this.f116649d = g2Var;
    }

    @Override // di5.a
    public Object invoke() {
        g2 g2Var = this.f116649d;
        com.tencent.mm.sdk.platformtools.m2.j(g2Var.f116783i, "[fetchEndCallback] totalSize=" + g2Var.B3().getSize(), null);
        if (g2Var.getRlLayout().getLoadMoreFooter() != null) {
            TextView textView = (TextView) g2Var.findViewById(R.id.ili);
            if (textView != null) {
                textView.setText(R.string.el3);
            }
            TextView textView2 = (TextView) g2Var.findViewById(R.id.ili);
            if (textView2 != null) {
                textView2.setTextColor(g2Var.getActivity().getResources().getColor(R.color.FG_2));
            }
            TextView textView3 = (TextView) g2Var.findViewById(R.id.ili);
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            View viewFindViewById = g2Var.findViewById(R.id.ilg);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileCourseUIC$onCreate$4", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileCourseUIC$onCreate$4", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        g2Var.getRlLayout().E(true);
        return oh5.f0.f319900a;
    }
}
