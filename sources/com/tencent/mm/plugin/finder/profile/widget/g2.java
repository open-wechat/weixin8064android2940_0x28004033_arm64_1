package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.c92;

/* loaded from: classes2.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f117704d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f117705e;

    /* renamed from: f */
    public final /* synthetic */ i2 f117706f;

    /* renamed from: g */
    public final /* synthetic */ b32.s1 f117707g;

    public g2(String str, LinkedList linkedList, i2 i2Var, b32.s1 s1Var) {
        this.f117704d = str;
        this.f117705e = linkedList;
        this.f117706f = i2Var;
        this.f117707g = s1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/HeaderMiniProgramWidget$handleMIniProgramList$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        String str = this.f117704d;
        String str2 = str == null ? "" : str;
        LinkedList linkedList = this.f117705e;
        String string = ((c92) linkedList.get(0)).getString(0);
        String str3 = string == null ? "" : string;
        i2 i2Var = this.f117706f;
        AppCompatActivity activity = i2Var.f117723a;
        kotlin.jvm.internal.o.g(activity, "activity");
        f3Var.Oe(6, str2, "", str3, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3());
        String string2 = ((c92) linkedList.get(0)).getString(0);
        String string3 = ((c92) linkedList.get(0)).getString(1);
        if (string2 != null && string3 != null) {
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            AppCompatActivity appCompatActivity = i2Var.f117723a;
            b32.s1 s1Var = this.f117707g;
            j0Var.rh(appCompatActivity, string2, string3, com.tencent.mm.plugin.appbrand.jsapi.profile.p.CTRL_INDEX, s1Var != null ? s1Var.O0() : "");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/HeaderMiniProgramWidget$handleMIniProgramList$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
