package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.ui.FinderActivityDescUI;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class y7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderExtendActivityView f125362d;

    public y7(FinderExtendActivityView finderExtendActivityView) {
        this.f125362d = finderExtendActivityView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderExtendActivityView$onClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fk2.x2 x2Var = fk2.x2.f230686a;
        FinderExtendActivityView finderExtendActivityView = this.f125362d;
        Context context = finderExtendActivityView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        x2Var.a("1", np2.c.e(context), new lf0.g().h("vst_id", finderExtendActivityView.getVstId()));
        switch (finderExtendActivityView.f123234m) {
            case 100:
                finderExtendActivityView.d();
                break;
            case 101:
            case 102:
                finderExtendActivityView.getClass();
                Intent intent = new Intent();
                finderExtendActivityView.setIntentParam(intent);
                com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                Context context2 = finderExtendActivityView.getContext();
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                MMActivity mMActivity = (MMActivity) context2;
                j0Var.getClass();
                intent.setClass(mMActivity, FinderActivityDescUI.class);
                intent.putExtra("key_activity_already_participate", false);
                mMActivity.startActivityForResult(intent, 20002);
                break;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderExtendActivityView$onClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
