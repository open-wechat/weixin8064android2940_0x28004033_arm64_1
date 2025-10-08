package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import nt0.kc;
import org.json.JSONException;
import wq4.sw0;

/* loaded from: classes2.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f117779d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f117780e;

    public o(String str, q qVar) {
        this.f117779d = str;
        this.f117780e = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/HeaderActivityWidget$initActivity$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rj.l lVar = com.tencent.mm.plugin.finder.profile.uic.n2.f117144s;
        com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) com.tencent.mm.plugin.finder.profile.uic.n2.f117144s.get(this.f117779d);
        sw0 sw0Var = j2Var != null ? j2Var.f116965h : null;
        if (sw0Var != null) {
            Intent intent = new Intent();
            intent.putExtra("key_activity_id", sw0Var.getLong(0));
            intent.putExtra("key_activity_name", sw0Var.getString(2));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "eventTopicId :" + sw0Var.getLong(0) + " eventName:" + sw0Var.getString(2), null);
            fz fzVar = jz.f126821y1;
            q qVar = this.f117780e;
            fz.e(fzVar, qVar.f117810a, intent, 0L, null, 0, 0, false, 0, 128, null);
            intent.putExtra("key_activity_profile_src_type", "2");
            w12.g.f388338a.a(qVar.f117810a, intent, kc.c(), 2);
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((com.tencent.mm.plugin.finder.assist.j0) mVarC).fa(qVar.f117810a, intent, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/HeaderActivityWidget$initActivity$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
