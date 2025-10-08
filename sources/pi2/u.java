package pi2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import j11.w0;
import java.util.ArrayList;
import md2.j4;
import ph5.c1;
import wq4.gs5;

/* loaded from: classes7.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ mi2.a f327511d;

    /* renamed from: e */
    public final /* synthetic */ s0 f327512e;

    public u(mi2.a aVar, s0 s0Var) {
        this.f327511d = aVar;
        this.f327512e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/order/ui/OrderConvert$bindHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        mi2.a aVar = this.f327511d;
        gs5 gs5Var = (gs5) aVar.f305446d.getCustom(1);
        if ((gs5Var == null || gs5Var.getBoolean(5)) ? false : true) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/order/ui/OrderConvert$bindHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        s0 s0Var = this.f327512e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ni2.a aVar2 = (ni2.a) zVar.a((AppCompatActivity) context).a(ni2.a.class);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("shop_id", aVar.f305452m);
        lVarArr[1] = new oh5.l("current_page", "order_list");
        String string = aVar.f305446d.getString(0);
        if (string == null) {
            string = "";
        }
        lVarArr[2] = new oh5.l("order_id", string);
        aVar2.B3("enter_shop_detail", c1.j(lVarArr));
        if (aVar.f305454o.length() == 0) {
            w0 w0Var = new w0();
            w0Var.f275952b = aVar.f305452m;
            w0Var.f275960f = aVar.f305453n;
            w0Var.f275967k = com.tencent.mm.plugin.appbrand.jsapi.pay.j0.CTRL_INDEX;
            w0Var.f275954c = j4.f304079a.x();
            ((oc) ((b5) n0.c(b5.class))).Ia(s0Var.f20431e, w0Var);
        } else {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", aVar.f305454o);
            oq4.l.j(s0Var.f20431e, "webview", ".ui.tools.WebViewUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/order/ui/OrderConvert$bindHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
