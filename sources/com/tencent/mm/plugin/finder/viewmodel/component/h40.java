package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class h40 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f126520d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wq4.mj f126521e;

    public h40(t40 t40Var, wq4.mj mjVar) {
        this.f126520d = t40Var;
        this.f126521e = mjVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$refreshSelf$4$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fz fzVar = jz.f126821y1;
        t40 t40Var = this.f126520d;
        jz jzVarF = fzVar.f(t40Var.getActivity());
        fk2.p5.e(fk2.p5.f230556a, jzVarF != null ? jzVarF.J3() : null, "biz_identity_tips", 1, null, false, 24, null);
        wq4.mj mjVar = this.f126521e;
        if (mjVar != null) {
            Intent intent = new Intent();
            fz.e(fzVar, t40Var.getActivity(), intent, 0L, null, 0, 0, false, 0, 252, null);
            intent.putExtra("Contact_User", mjVar.getString(0));
            intent.putExtra("Contact_Scene", 213);
            intent.putExtra("force_get_contact", true);
            intent.putExtra("key_use_new_contact_profile", true);
            intent.putExtra("biz_profile_tab_type", 1);
            oq4.l.j(t40Var.getActivity(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$refreshSelf$4$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
