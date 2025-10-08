package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class dt implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b32.s1 f97661d;

    /* renamed from: e */
    public final /* synthetic */ jt f97662e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f97663f;

    public dt(b32.s1 s1Var, jt jtVar, BaseFinderFeed baseFinderFeed) {
        this.f97661d = s1Var;
        this.f97662e = jtVar;
        this.f97663f = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        oh5.f0 f0Var;
        wq4.mj mjVarA;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderProfileUIMediaViewHolder$bindMedia$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        jt jtVar = this.f97662e;
        b32.s1 s1Var = this.f97661d;
        if (s1Var == null || (mjVarA = b32.d.a(s1Var, false)) == null) {
            f0Var = null;
        } else {
            Intent intent = new Intent();
            String string = mjVarA.getString(0);
            if (string == null) {
                string = "";
            }
            intent.putExtra("Contact_User", string);
            intent.putExtra("Contact_Scene", 213);
            intent.putExtra("biz_profile_enter_from_finder", true);
            intent.putExtra("force_get_contact", true);
            intent.putExtra("key_use_new_contact_profile", true);
            intent.putExtra("biz_profile_tab_type", 1);
            oq4.l.j(jtVar.itemView.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            f0Var = oh5.f0.f319900a;
        }
        BaseFinderFeed baseFinderFeed = this.f97663f;
        if (f0Var == null) {
            Intent intent2 = new Intent();
            intent2.putExtra("finder_username", s1Var != null ? s1Var.O0() : null);
            fz fzVar = jz.f126821y1;
            Context context = jtVar.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            fz.e(fzVar, context, intent2, baseFinderFeed.getItemId(), null, 0, 6, false, 0, 192, null);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context2 = jtVar.itemView.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            j0Var.pe(context2, intent2);
        }
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        long itemId = baseFinderFeed.getItemId();
        Context context3 = jtVar.itemView.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        f3Var.ya(4, itemId, np2.c.d(context3), 1, s1Var != null ? s1Var.O0() : null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderProfileUIMediaViewHolder$bindMedia$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
