package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class mf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ rf f117132d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf(rf rfVar) {
        super(0);
        this.f117132d = rfVar;
    }

    @Override // di5.a
    public Object invoke() {
        rf rfVar = this.f117132d;
        com.tencent.mm.sdk.platformtools.m2.j(rfVar.f117287i, "[fetchEndCallback] totalSize=" + rfVar.B3().getSize(), null);
        View f200111x = rfVar.D3().getF200111x();
        if (f200111x != null) {
            TextView textView = (TextView) f200111x.findViewById(R.id.ili);
            if (textView != null) {
                textView.setText(R.string.el3);
            }
            TextView textView2 = (TextView) f200111x.findViewById(R.id.ili);
            if (textView2 != null) {
                textView2.setTextColor(rfVar.getActivity().getResources().getColor(R.color.FG_2));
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
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileShopUIC$onCreate$4", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileShopUIC$onCreate$4", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        rfVar.D3().setHasBottomMore(false);
        return oh5.f0.f319900a;
    }
}
