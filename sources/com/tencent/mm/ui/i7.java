package com.tencent.mm.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.conversation.MainUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f195737d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MainTabUI f195738e;

    public i7(Context context, MainTabUI mainTabUI) {
        this.f195737d = context;
        this.f195738e = mainTabUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/HomeUISearchEntranceHelper$provideTopBarEntranceView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k7 k7Var = k7.f195861a;
        MainTabUI mainTabUI = this.f195738e;
        int i16 = mainTabUI != null ? mainTabUI.f185352e : 0;
        if (i16 == 0) {
            if ((mainTabUI != null ? mainTabUI.g() : null) instanceof MainUI) {
                MMFragment mMFragmentG = mainTabUI.g();
                kotlin.jvm.internal.o.e(mMFragmentG, "null cannot be cast to non-null type com.tencent.mm.ui.conversation.MainUI");
            }
        }
        q10.q qVar = (q10.q) bv4.n0.c(q10.q.class);
        Intent intent = new Intent();
        intent.putExtra("from_tab_index", i16);
        intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.f34651bx);
        intent.putExtra("MMActivity.OverrideExitAnimation", R.anim.by);
        ((o10.u) qVar).getClass();
        es2.n.p(this.f195737d, ".ui.FTSMainUI", intent);
        ie0.a.h(this, "com/tencent/mm/ui/HomeUISearchEntranceHelper$provideTopBarEntranceView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
