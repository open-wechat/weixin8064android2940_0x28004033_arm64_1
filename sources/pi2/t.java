package pi2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c75.s0;
import dz0.na;
import java.util.ArrayList;
import ph5.c1;

/* loaded from: classes7.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s0 f327509d;

    /* renamed from: e */
    public final /* synthetic */ mi2.a f327510e;

    public t(s0 s0Var, mi2.a aVar) {
        this.f327509d = s0Var;
        this.f327510e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/order/ui/OrderConvert$bindFinderInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s0 s0Var = this.f327509d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ni2.a aVar = (ni2.a) zVar.a((AppCompatActivity) context).a(ni2.a.class);
        oh5.l[] lVarArr = new oh5.l[3];
        mi2.a aVar2 = this.f327510e;
        lVarArr[0] = new oh5.l("finderuin", aVar2.f305463x);
        lVarArr[1] = new oh5.l("current_page", "order_list");
        String string = aVar2.f305446d.getString(0);
        if (string == null) {
            string = "";
        }
        lVarArr[2] = new oh5.l("order_id", string);
        aVar.B3("enter_finder_profile", c1.j(lVarArr));
        if (!(aVar2.f305463x.length() == 0)) {
            Intent intent = new Intent();
            intent.putExtra("finder_username", aVar2.f305463x);
            na naVar = (na) n0.c(na.class);
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            ((com.tencent.mm.plugin.finder.assist.j0) naVar).pe(context2, intent);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/order/ui/OrderConvert$bindFinderInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
