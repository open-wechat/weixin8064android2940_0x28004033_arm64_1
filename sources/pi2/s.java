package pi2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderUI;
import j11.w0;
import java.util.ArrayList;
import md2.j4;
import ph5.c1;

/* loaded from: classes7.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f327503d;

    /* renamed from: e */
    public final /* synthetic */ s0 f327504e;

    /* renamed from: f */
    public final /* synthetic */ mi2.a f327505f;

    /* renamed from: g */
    public final /* synthetic */ String f327506g;

    /* renamed from: h */
    public final /* synthetic */ String f327507h;

    /* renamed from: i */
    public final /* synthetic */ String f327508i;

    public s(int i16, s0 s0Var, mi2.a aVar, String str, String str2, String str3) {
        this.f327503d = i16;
        this.f327504e = s0Var;
        this.f327505f = aVar;
        this.f327506g = str;
        this.f327507h = str2;
        this.f327508i = str3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/order/ui/OrderConvert$bindEvaluation$setEvaluateClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = true;
        int i16 = this.f327503d;
        String str = i16 != 1 ? i16 != 2 ? "" : "show_order_comment_btn" : "order_comment_btn";
        boolean z17 = str.length() > 0;
        mi2.a aVar = this.f327505f;
        s0 s0Var = this.f327504e;
        if (z17) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ni2.a aVar2 = (ni2.a) zVar.a((AppCompatActivity) context).a(ni2.a.class);
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l("element_name", str);
            lVarArr[1] = new oh5.l("page_name", "order_list_page");
            String string = aVar.f305446d.getString(0);
            if (string == null) {
                string = "";
            }
            lVarArr[2] = new oh5.l("order_id", string);
            aVar2.B3("element_click", c1.j(lVarArr));
        }
        String string2 = aVar.f305446d.getString(0);
        String str2 = string2 != null ? string2 : "";
        Context context2 = s0Var.itemView.getContext();
        if (context2 instanceof FinderLiveOrderUI) {
            ((FinderLiveOrderUI) context2).V6(str2);
        }
        w0 w0Var = new w0();
        w0Var.f275950a = this.f327506g;
        w0Var.f275960f = this.f327507h;
        w0Var.f275967k = com.tencent.mm.plugin.appbrand.jsapi.pay.j0.CTRL_INDEX;
        w0Var.f275954c = j4.f304079a.x();
        String str3 = this.f327508i;
        if (str3 != null && str3.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            w0Var.f275965i = new r(str3);
        }
        ((oc) ((b5) n0.c(b5.class))).Ia(s0Var.f20431e, w0Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/order/ui/OrderConvert$bindEvaluation$setEvaluateClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
