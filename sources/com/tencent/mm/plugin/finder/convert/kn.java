package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.FinderLbsCardActionReportStruct;
import com.tencent.mm.plugin.finder.feed.n10;
import com.tencent.mm.plugin.finder.feed.ui.FinderRelatedFeedUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.v30;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.d51;
import wq4.o41;
import wq4.p41;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class kn implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v30 f98203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98204e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ln f98205f;

    public kn(v30 v30Var, c75.s0 s0Var, ln lnVar) {
        this.f98203d = v30Var;
        this.f98204e = s0Var;
        this.f98205f = lnVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderMixLbsSectionFeedConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        v30 v30Var = this.f98203d;
        int iA = v30Var.a();
        fz fzVar = jz.f126821y1;
        LinkedList linkedList = v30Var.f120538b;
        c75.s0 s0Var = this.f98204e;
        if (iA == 1 || iA == 2) {
            intent.putExtra("UI_TITLE", v30Var.d());
            p41 p41Var = (p41) v30Var.c().getCustom(11);
            if (p41Var == null) {
                p41Var = new p41();
            }
            o41 o41Var = new o41();
            o41Var.set(2, p41Var.getByteString(2));
            o41Var.set(4, 2);
            oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
            o41Var.set(5, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
            o41Var.set(6, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
            o41Var.set(11, v30Var.c());
            j42.z.b(intent, 0, linkedList, p41Var.getByteString(2), null);
            intent.putExtra("SECTION_REQ", o41Var.toByteArray());
            intent.putExtra("SECTION_FIRST_RSP", p41Var.toByteArray());
            intent.putExtra("KEY_MORE_ACTION_TYPE", v30Var.a());
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Intent intent2 = null;
            fz.e(fzVar, context, intent, 0L, null, 0, 0, false, 0, 252, null);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            j0Var.getClass();
            if (!(context2 instanceof Activity)) {
                intent2 = intent;
            }
            if (intent2 != null) {
                intent2.addFlags(268435456);
            }
            intent.setClass(context2, FinderRelatedFeedUI.class);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterRelatedFeedUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterRelatedFeedUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (iA == 3 || iA == 4) {
            d51 d51Var = (d51) v30Var.c().getCustom(9);
            if (d51Var == null) {
                d51Var = new d51();
            }
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) ph5.n0.X(linkedList);
            if (baseFinderFeed != null) {
                Intent intent3 = new Intent();
                if (v30Var.a() == 4) {
                    intent3.putExtra("key_topic_type", 2);
                    intent3.putExtra("key_topic_poi_location", baseFinderFeed.getFeedObject().getLocation().toByteArray());
                } else {
                    intent3.putExtra("key_topic_type", 1);
                }
                vr2 vr2Var = (vr2) d51Var.getCustom(5);
                if (vr2Var == null || (string = vr2Var.getString(0)) == null) {
                    string = "";
                }
                intent3.putExtra("key_topic_title", string);
                intent3.putExtra("key_ref_object_id", 0);
                j42.z.b(intent3, 0, linkedList, d51Var.getByteString(2), new n10(null, d51Var.getByteString(2)));
                intent3.putExtra("KEY_SECTION_INFO", v30Var.c().toByteArray());
                intent3.putExtra("KEY_TOPIC_RSP", d51Var.toByteArray());
                Context context3 = s0Var.f20431e;
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                fz.e(fzVar, context3, intent3, 0L, null, 0, 0, false, 0, 252, null);
                com.tencent.mm.plugin.finder.assist.j0 j0Var2 = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                Context context4 = s0Var.f20431e;
                kotlin.jvm.internal.o.f(context4, "getContext(...)");
                j0Var2.jh(context4, intent3);
            }
        }
        ln lnVar = this.f98205f;
        lnVar.getClass();
        FinderLbsCardActionReportStruct finderLbsCardActionReportStruct = new FinderLbsCardActionReportStruct();
        finderLbsCardActionReportStruct.f54170h = 1L;
        finderLbsCardActionReportStruct.f54171i = nt0.kc.c();
        lnVar.f98285e.h0(finderLbsCardActionReportStruct, v30Var, -1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderMixLbsSectionFeedConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
