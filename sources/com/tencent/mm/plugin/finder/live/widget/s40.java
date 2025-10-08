package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePostSelectContactUI;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.bh1;
import wq4.s62;

/* loaded from: classes.dex */
public final class s40 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g50 f113118d;

    public s40(g50 g50Var) {
        this.f113118d = g50Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        s62 s62Var;
        LinkedList list;
        LinkedList list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivingWhiteListPanel$refreshView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g50 g50Var = this.f113118d;
        if (g50Var.R().d()) {
            bh1 bh1Var = g50Var.R().f444037j;
            s62Var = bh1Var != null ? (s62) bh1Var.getCustom(2) : null;
        } else {
            s62Var = g50Var.R().f444040m;
        }
        g50Var.getClass();
        Context context = g50Var.f111497e;
        Intent intent = new Intent(context, (Class<?>) FinderLivePostSelectContactUI.class);
        MMFragmentActivity mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
        intent.putExtra("KEY_PARAMS_MAX_USER_COUNT", ((zd2.v0) g50Var.H.business(zd2.v0.class)).f444169j4);
        s62 s62Var2 = new s62();
        if (s62Var != null) {
            s62Var2.getList(0).addAll(s62Var.getList(0));
            s62Var2.getList(1).addAll(s62Var.getList(1));
            s62Var2.getList(2).addAll(s62Var.getList(2));
        }
        s62 s62Var3 = g50Var.Z;
        if (s62Var3 != null) {
            s62Var2.getList(0).addAll(s62Var3.getList(0));
            s62Var2.getList(1).addAll(s62Var3.getList(1));
            s62Var2.getList(2).addAll(s62Var3.getList(2));
        }
        intent.putExtra("KEY_PARAMS_WHITE_LIST", s62Var2.toByteArray());
        intent.putStringArrayListExtra("KEY_PARAMS_CHOSEN_WHITE_LIST", (s62Var == null || (list2 = s62Var.getList(0)) == null) ? null : new ArrayList<>(list2));
        intent.putStringArrayListExtra("KEY_PARAMS_CHOSEN_USER_LIST", (s62Var == null || (list = s62Var.getList(1)) == null) ? null : new ArrayList<>(list));
        com.tencent.mm.ui.oc ocVarStartActivityForResult = mMFragmentActivity != null ? mMFragmentActivity.startActivityForResult(intent) : null;
        if (mMFragmentActivity != null) {
            mMFragmentActivity.overridePendingTransition(R.anim.e0, R.anim.p);
        }
        if (ocVarStartActivityForResult != null) {
            ((com.tencent.mm.ui.tc) ocVarStartActivityForResult).f196675a = new r40(s62Var, g50Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivingWhiteListPanel$refreshView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
