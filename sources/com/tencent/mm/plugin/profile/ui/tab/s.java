package com.tencent.mm.plugin.profile.ui.tab;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.c0 f145322d;

    /* renamed from: e */
    public final /* synthetic */ u f145323e;

    public s(kotlin.jvm.internal.c0 c0Var, u uVar) {
        this.f145322d = c0Var;
        this.f145323e = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic$initSubscribeBtnLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u uVar = this.f145323e;
        boolean z16 = uVar.f145354k.getVisibility() == 0;
        kotlin.jvm.internal.c0 c0Var = this.f145322d;
        c0Var.f292771d = z16;
        com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "btn clicked, cur status = " + c0Var.f292771d, null);
        if (c0Var.f292771d) {
            com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "btn clicked, try to cancel!", null);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(uVar.f145356m, 1, true);
            i1Var.f198461i = new q(uVar);
            i1Var.f198469q = new r(uVar);
            i1Var.u();
        } else {
            fg3.g.d(uVar.f145345b.f400830d.f400787d, 1702, uVar.f145347d, uVar.f145344a.getIntent());
            com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "btn clicked, try to reserve!", null);
            u.a(uVar, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic$initSubscribeBtnLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
