package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class j8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116989d;

    public j8(lb lbVar) {
        this.f116989d = lbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleMessageBtn$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        lb lbVar = this.f116989d;
        Activity context = lbVar.getContext();
        b32.s1 profileContact = lbVar.getProfileContact();
        int i16 = profileContact != null ? profileContact.field_extFlag : 0;
        kotlin.jvm.internal.o.g(context, "context");
        boolean z16 = (i16 & 64) != 0;
        if (z16) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
            r1Var.g(context.getResources().getString(R.string.eo6));
            r1Var.a(true);
            r1Var.m(R.string.l_e);
            r1Var.l(q6.f117249a);
            r1Var.e(r6.f117276d);
            r1Var.o();
        }
        if (!z16) {
            fk2.k kVar = fk2.p.f230540g;
            kVar.c(np2.c.e(lbVar.getContext()), "", lbVar.getUsername());
            fk2.k.a(kVar, lbVar.getContextObj(), 3L, 2L, null, 8, null);
            Intent intent = new Intent();
            np2.c.c(lbVar.getActivity(), intent);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Activity context2 = lbVar.getContext();
            String username = lbVar.getUsername();
            Integer numValueOf = Integer.valueOf(lbVar.getIntent().getIntExtra("key_enter_profile_type", 0));
            Activity context3 = lbVar.getContext();
            kotlin.jvm.internal.o.g(context3, "context");
            jz jzVar = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context3).a(jz.class) : null;
            j0Var.Fa(context2, username, 2, intent, null, numValueOf, jzVar != null ? Integer.valueOf(jzVar.J3().getInteger(7)) : null, Long.valueOf(lbVar.G1));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleMessageBtn$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
