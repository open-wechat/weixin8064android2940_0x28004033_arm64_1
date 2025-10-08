package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import dz0.pa;
import dz0.qa;
import java.util.ArrayList;
import pp2.k9;
import wq4.al2;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class c3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f117661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2 f117662e;

    public c3(b4 b4Var, v2 v2Var) {
        this.f117661d = b4Var;
        this.f117662e = v2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b4 b4Var = this.f117661d;
        if (b4Var.f117633f) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        b4Var.f117650w.d();
        Context context = b4Var.f117629b;
        com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(context, context.getString(R.string.f9y), false, 2, null);
        qa qaVar = (qa) bv4.n0.c(qa.class);
        String userName = np2.c.e(context);
        v2 v2Var = this.f117662e;
        rv1 noticeInfo = v2Var.f117910a;
        k9 k9VarWc = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Wc(context);
        al2 al2VarJ3 = k9VarWc != null ? ((jz) k9VarWc).J3() : null;
        ((f12.a1) qaVar).getClass();
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(noticeInfo, "noticeInfo");
        ma5.g gVarJ = new g32.v(userName, noticeInfo, 1, al2VarJ3).j();
        gVarJ.m((MMActivity) context);
        gVarJ.K(new p3(r3VarG, b4Var, v2Var));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
