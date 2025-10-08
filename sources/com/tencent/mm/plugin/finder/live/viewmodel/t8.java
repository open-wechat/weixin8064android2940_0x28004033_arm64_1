package com.tencent.mm.plugin.finder.live.viewmodel;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import nt0.kc;
import wq4.jt1;
import wq4.z61;

/* loaded from: classes.dex */
public final class t8 extends UIComponent implements pp2.u7 {

    /* renamed from: d, reason: collision with root package name */
    public RelativeLayout f110964d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View viewFindViewById = getActivity().findViewById(R.id.qfz);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f110964d = (RelativeLayout) viewFindViewById;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        oh5.f0 f0Var;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(z2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        z2 z2Var = (z2) c1VarA;
        z61 z61VarA2 = k12.b.f285577e.A2();
        RelativeLayout relativeLayout = this.f110964d;
        if (relativeLayout == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        relativeLayout.removeAllViews();
        jt1 jt1Var = new jt1();
        jt1Var.set(3, 2);
        jt1Var.set(4, Long.valueOf(kc.a()));
        View viewD3 = z2Var.D3(z61VarA2, jt1Var, true, true, false);
        if (viewD3 != null) {
            RelativeLayout relativeLayout2 = this.f110964d;
            if (relativeLayout2 == null) {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(relativeLayout2, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(relativeLayout2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorRolePrivacyUIC", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            relativeLayout2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(relativeLayout2, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorRolePrivacyUIC", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(relativeLayout2, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            RelativeLayout relativeLayout3 = this.f110964d;
            if (relativeLayout3 == null) {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
            relativeLayout3.addView(viewD3, new RelativeLayout.LayoutParams(-1, -2));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            RelativeLayout relativeLayout4 = this.f110964d;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(8);
            } else {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
        }
    }
}
