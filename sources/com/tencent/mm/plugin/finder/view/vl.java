package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.FinderShowInWXProfileStruct;
import java.util.ArrayList;
import wq4.mj6;
import wq4.rg2;

/* loaded from: classes2.dex */
public final class vl implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f125195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f125196e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f125197f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ mj6 f125198g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f125199h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f125200i;

    public vl(kotlin.jvm.internal.h0 h0Var, int i16, int i17, mj6 mj6Var, int i18, Context context) {
        this.f125195d = h0Var;
        this.f125196e = i16;
        this.f125197f = i17;
        this.f125198g = mj6Var;
        this.f125199h = i18;
        this.f125200i = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfileFinderEntry$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.h0 h0Var = this.f125195d;
        if (!com.tencent.mm.sdk.platformtools.x8.K0((String) h0Var.f292782d)) {
            Intent intent = new Intent();
            intent.putExtra("finder_username", (String) h0Var.f292782d);
            intent.putExtra("key_enter_profile_type", 40);
            intent.putExtra("key_entrance_type", this.f125196e);
            intent.putExtra("KEY_REF_COMMENTSCENE", 97);
            StringBuilder sb6 = new StringBuilder("{\"half_screen_source\":");
            int i16 = this.f125197f;
            sb6.append(i16);
            sb6.append('}');
            String string = sb6.toString();
            intent.putExtra("key_extra_info", string);
            intent.putExtra("CLIENT_KV_REPORTINFO", string);
            intent.putExtra("key_common_extra_info", string);
            intent.putExtra("key_half_screen_source", i16);
            rg2 rg2Var = (rg2) this.f125198g.getCustom(8);
            if (rg2Var != null) {
                intent.putExtra("key_poi_interaction_info", vc5.e.a(rg2Var.toByteArray()));
            }
            if (this.f125199h == 8) {
                intent.putExtra("key_entrance_type", 19);
            }
            Object obj = h0Var.f292782d;
            Context context = this.f125200i;
            kotlin.jvm.internal.o.f(context, "$context");
            boolean zB = kotlin.jvm.internal.o.b(obj, np2.c.e(context));
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(14, 2, zB ? 33 : 32, intent);
            intent.putExtra("KEY_FINDER_SELF_FLAG", zB);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1 a1Var = b32.a1.f11528a;
            kotlin.jvm.internal.o.f(context, "$context");
            a1Var.t(context, intent);
            FinderShowInWXProfileStruct finderShowInWXProfileStruct = new FinderShowInWXProfileStruct();
            finderShowInWXProfileStruct.s(((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya());
            finderShowInWXProfileStruct.p("97");
            finderShowInWXProfileStruct.t("{\"scene\":" + i16 + '}');
            finderShowInWXProfileStruct.q("fans_list_to_profile");
            finderShowInWXProfileStruct.k();
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Dg(finderShowInWXProfileStruct);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfileFinderEntry$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
