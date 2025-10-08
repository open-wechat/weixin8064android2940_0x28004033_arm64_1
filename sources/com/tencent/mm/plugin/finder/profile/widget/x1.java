package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import wq4.mj;

/* loaded from: classes2.dex */
public final class x1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b32.s1 f117939d;

    /* renamed from: e */
    public final /* synthetic */ mj f117940e;

    /* renamed from: f */
    public final /* synthetic */ z1 f117941f;

    public x1(b32.s1 s1Var, mj mjVar, z1 z1Var) {
        this.f117939d = s1Var;
        this.f117940e = mjVar;
        this.f117941f = z1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/HeaderMediaEntranceWidget$handleMediaEntrance$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        b32.s1 s1Var = this.f117939d;
        String strO0 = s1Var != null ? s1Var.O0() : "";
        mj mjVar = this.f117940e;
        String string = mjVar.getString(0);
        if (string == null) {
            string = "";
        }
        z1 z1Var = this.f117941f;
        AppCompatActivity activity = z1Var.f117959a;
        kotlin.jvm.internal.o.g(activity, "activity");
        f3Var.Oe(4, strO0, string, "", ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3());
        Intent intent = new Intent();
        intent.putExtra("Contact_User", mjVar.getString(0));
        intent.putExtra("Contact_Scene", 183);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        intent.putExtra("Contact_Scene", 210);
        oq4.l.j(z1Var.f117959a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/HeaderMediaEntranceWidget$handleMediaEntrance$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
