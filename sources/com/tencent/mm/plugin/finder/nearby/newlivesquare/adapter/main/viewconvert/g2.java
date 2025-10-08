package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import dz0.pa;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114743d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f114744e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f114745f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ vg2.b f114746g;

    public g2(c75.s0 s0Var, String str, Object obj, vg2.b bVar) {
        this.f114743d = s0Var;
        this.f114744e = str;
        this.f114745f = obj;
        this.f114746g = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/LivingConvert$bindLive$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        Context context = this.f114743d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar == null || (string = Integer.valueOf(jzVar.f126830m).toString()) == null) {
            string = "";
        }
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        yc2.q1 q1Var = yc2.q1.f434282e;
        z3Var.b(string, strC, "square_card_friend_like_word", this.f114744e);
        ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Qb(this.f114745f, this.f114746g.getFeedObject());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/LivingConvert$bindLive$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
