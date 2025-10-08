package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class ak implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f125758d;

    public ak(fl flVar) {
        this.f125758d = flVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fz fzVar = jz.f126821y1;
        fl flVar = this.f125758d;
        jz jzVarF = fzVar.f(flVar.getActivity());
        fk2.o0 o0VarN3 = jzVarF != null ? jzVarF.N3(-1) : null;
        if (o0VarN3 instanceof fk2.a4) {
            fk2.a4.T0((fk2.a4) o0VarN3, j42.j.a(ph5.b1.d(new oh5.l("feedActionType", 3))), false, 2, null);
        }
        flVar.E3(2);
        fk2.p1 p1Var = fk2.p1.f230543a;
        AppCompatActivity activity = flVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        p1Var.q(((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).C3(), 95);
        Intent intent = new Intent();
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("TLPersonalCenter");
        intent.putExtra("RED_DOT_EXIST_ON_ENTER", (raVarI0 != null ? raVarI0.P0("TLPersonalCenter") : null) != null);
        c75.c cVarMc = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Mc(flVar.getActivity());
        intent.putExtra("key_ref_feed_id", cVarMc != null ? cVarMc.getItemId() : 0L);
        AppCompatActivity activity2 = flVar.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        intent.putExtra("key_ref_comment_scene", ((jz) d05.z.f207384a.a(activity2).a(jz.class)).f126830m);
        fz.e(fzVar, flVar.getActivity(), intent, 0L, null, 0, 0, false, 0, 252, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Ce(flVar.getActivity(), intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
