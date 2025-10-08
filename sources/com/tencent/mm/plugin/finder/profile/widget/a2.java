package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import wq4.ln0;

/* loaded from: classes2.dex */
public final class a2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d2 f117613d;

    /* renamed from: e */
    public final /* synthetic */ ln0 f117614e;

    /* renamed from: f */
    public final /* synthetic */ String f117615f;

    public a2(d2 d2Var, ln0 ln0Var, String str) {
        this.f117613d = d2Var;
        this.f117614e = ln0Var;
        this.f117615f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/HeaderMemberWidget$handleMemberView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("key_member_inlet_source", 7);
        d2 d2Var = this.f117613d;
        intent.putExtra("key_self_flag", d2Var.f117675b);
        ln0 ln0Var = this.f117614e;
        if (ln0Var.f404251d == 2) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).mf(d2Var.f117674a, intent, this.f117615f, ln0Var.f404251d, ln0Var.f404252e);
        } else {
            d2Var.getClass();
            int i16 = ln0Var.f404252e;
            String str = this.f117615f;
            boolean z16 = true;
            if (i16 != 1 && i16 != 2 && !kotlin.jvm.internal.o.b(str, np2.c.e(d2Var.f117674a))) {
                z16 = false;
            }
            if (z16) {
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).gf(d2Var.f117674a, intent, str);
            } else if (ln0Var.f404252e == 0) {
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).zf(d2Var.f117674a, intent, str);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/HeaderMemberWidget$handleMemberView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
