package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class m9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ lb f117123d;

    public m9(lb lbVar) {
        this.f117123d = lbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$initEditLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("[initEditLayout] onClick username:");
        lb lbVar = this.f117123d;
        sb6.append(lbVar.getUsername());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", sb6.toString(), null);
        Intent intent = new Intent();
        fz.e(jz.f126821y1, lbVar.getActivity(), intent, 0L, null, 0, 0, false, 0, 128, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Fe(lbVar.getActivity(), intent, 10010, lbVar.getUsername());
        kr2 kr2VarB0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().b0("FinderSetting", lbVar.getUsername());
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarR = pp2.c9.r(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), "FinderSetting", lbVar.getUsername(), false, false, 12, null);
        if (raVarR != null && kr2VarB0 != null) {
            fk2.q2.i(fk2.q2.f230565a, "3", raVarR, kr2VarB0, 2, lbVar.getContextObj(), 0, null, 0, 0, 480, null);
        }
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().D("FinderSetting", lbVar.getUsername());
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().R("ProfileEntrance", new int[]{1000}, lbVar.getUsername());
        ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).Fa(lbVar.getUsername(), nt0.kc.a(), 1);
        lbVar.V3().setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$initEditLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
