package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import pp2.f5;

/* loaded from: classes13.dex */
public final class h2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v2 f145233d;

    /* renamed from: e */
    public final /* synthetic */ String f145234e;

    /* renamed from: f */
    public final /* synthetic */ String f145235f;

    public h2(v2 v2Var, String str, String str2) {
        this.f145233d = v2Var;
        this.f145234e = str;
        this.f145235f = str2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateFinderTv$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j4 j4Var = this.f145233d.f145395c;
        String finderUserName = this.f145234e;
        kotlin.jvm.internal.o.f(finderUserName, "$finderUserName");
        String finderNickName = this.f145235f;
        kotlin.jvm.internal.o.f(finderNickName, "$finderNickName");
        v vVar = ((d0) j4Var).f145184a;
        vVar.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22118, Long.valueOf(vVar.D), vVar.f145374m.h1(), 2, finderUserName, finderNickName);
        Intent intent = new Intent();
        intent.putExtra("key_enter_profile_type", 12);
        intent.putExtra("finder_username", finderUserName);
        intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
        ((f5) bv4.n0.c(f5.class)).getClass();
        b32.a1.f11528a.t(vVar.f145371g, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateFinderTv$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
