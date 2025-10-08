package rg2;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePersonalCenterUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePersonalCenterWithAffinityUI;
import com.tencent.mm.plugin.finder.service.l3;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import pp2.b8;
import pp2.f5;

/* loaded from: classes.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v f345794d;

    public r(v vVar) {
        this.f345794d = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon$onViewCreated$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("jumpToLivePersonalPage preloadPrepareStamp: ");
        v vVar = this.f345794d;
        sb6.append(vVar.f345836g);
        com.tencent.mm.sdk.platformtools.m2.j("LiveEntranceFragmentUICMoreIcon", sb6.toString(), null);
        xc2.e eVar = xc2.e.f422337a;
        xc2.b[] bVarArr = xc2.b.f422332d;
        String strValueOf = String.valueOf(13);
        xc2.a[] aVarArr = xc2.a.f422331d;
        eVar.n(strValueOf, "LivePersonalCenter", 3);
        ((w6) ((f5) bv4.n0.c(f5.class))).ke().Q("LiveMentionEntrance");
        ((w6) ((f5) bv4.n0.c(f5.class))).ke().Q("LivePersonalCenter");
        bc.n nVar = (bc.n) bv4.n0.c(bc.n.class);
        Activity context = vVar.getContext();
        Intent intent = new Intent();
        intent.putExtra("KEY_ENTER_LIVE_SCENE_STAMP", vVar.f345836g);
        ((v00.s) nVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (((l3) ((b8) bv4.n0.c(b8.class))).Ca(context) || ((l3) ((b8) bv4.n0.c(b8.class))).ga(context)) {
            intent.setClass(context, FinderLivePersonalCenterWithAffinityUI.class);
        } else {
            intent.setClass(context, FinderLivePersonalCenterUI.class);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/FinderNearByActivityRouter", "enterLivePersonalCenterPageUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/nearby/FinderNearByActivityRouter", "enterLivePersonalCenterPageUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        vVar.E3("main_page_person_button", false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon$onViewCreated$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
