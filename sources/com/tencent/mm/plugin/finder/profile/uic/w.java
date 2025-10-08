package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI;
import com.tencent.mm.plugin.finder.ui.slideprofile.FinderPagerView;
import com.tencent.mm.ui.vas.VASActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i0 f117430d;

    public w(i0 i0Var) {
        this.f117430d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileActionBarUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f117430d;
        if (i0Var.getIntent().getBooleanExtra("key_is_from_slide", false)) {
            Activity context = i0Var.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((n2) zVar.a((AppCompatActivity) context).a(n2.class)).f117158r = 1;
            AppCompatActivity activity = i0Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.vas.VASActivity");
            Activity parentActivity = ((VASActivity) activity).getParentActivity();
            FinderHomeSlideProfileUI finderHomeSlideProfileUI = parentActivity instanceof FinderHomeSlideProfileUI ? (FinderHomeSlideProfileUI) parentActivity : null;
            if (finderHomeSlideProfileUI != null) {
                FinderPagerView finderPagerView = (FinderPagerView) finderHomeSlideProfileUI.findViewById(R.id.t99);
                if (finderHomeSlideProfileUI.f122082s == 1 && finderPagerView != null) {
                    finderPagerView.b();
                }
            }
        } else {
            AppCompatActivity activity2 = i0Var.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((y5) d05.z.f207384a.a(activity2).a(y5.class)).getClass();
            i0Var.getActivity().finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileActionBarUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
