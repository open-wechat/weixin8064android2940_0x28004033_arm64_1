package pi2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c75.s0;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import j11.w0;
import java.util.ArrayList;
import md2.j4;
import ox0.y1;
import ph5.c1;
import wq4.k4;
import wq4.qt5;
import wq4.ro4;
import wq4.rt5;
import wq4.uc0;

/* loaded from: classes7.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ mi2.a f327499d;

    /* renamed from: e */
    public final /* synthetic */ y f327500e;

    /* renamed from: f */
    public final /* synthetic */ s0 f327501f;

    public q(mi2.a aVar, y yVar, s0 s0Var) {
        this.f327499d = aVar;
        this.f327500e = yVar;
        this.f327501f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        rt5 rt5Var;
        String string;
        rt5 rt5Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/order/ui/OrderConvert$bindDeliveryInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        mi2.a aVar = this.f327499d;
        qt5 qt5Var = (qt5) aVar.f305446d.getCustom(3);
        boolean z16 = (qt5Var == null || (rt5Var2 = (rt5) qt5Var.getCustom(1)) == null || rt5Var2.getInteger(0) != 12) ? false : true;
        uc0 uc0Var = aVar.f305446d;
        str = "";
        y yVar = this.f327500e;
        s0 s0Var = this.f327501f;
        if (z16) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            qt5 qt5Var2 = (qt5) uc0Var.getCustom(3);
            if (qt5Var2 != null && (rt5Var = (rt5) qt5Var2.getCustom(1)) != null && (string = rt5Var.getString(4)) != null) {
                str = string;
            }
            yVar.getClass();
            m2.j("Finder.OrderConvert", "Order jump kefu kfUrl=".concat(str), null);
            mx0.z zVar = (mx0.z) n0.c(mx0.z.class);
            if (zVar != null) {
                OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = new OpenIMKefuStartConversationRequest();
                openIMKefuStartConversationRequest.f68085d = context;
                openIMKefuStartConversationRequest.f68086e = System.currentTimeMillis();
                openIMKefuStartConversationRequest.f68087f = 9;
                k4 k4Var = new k4();
                k4Var.f402867d = str;
                ro4 ro4Var = new ro4();
                int i16 = openIMKefuStartConversationRequest.f68087f;
                ro4Var.f409203d = i16;
                ro4Var.f409205f = str;
                ro4Var.f409204e = aVar.f305463x;
                k4Var.f402870g = ro4Var;
                openIMKefuStartConversationRequest.f68090i = k4Var;
                openIMKefuStartConversationRequest.f68089h = mx0.f0.a(i16);
                ((y1) zVar).da(openIMKefuStartConversationRequest);
            }
        } else {
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ni2.a aVar2 = (ni2.a) zVar2.a((AppCompatActivity) context2).a(ni2.a.class);
            oh5.l[] lVarArr = new oh5.l[3];
            String str2 = aVar.f305455p;
            lVarArr[0] = new oh5.l("shipment_id", str2);
            lVarArr[1] = new oh5.l("current_page", "order_list");
            String string2 = uc0Var.getString(0);
            lVarArr[2] = new oh5.l("order_id", string2 != null ? string2 : "");
            aVar2.B3("enter_shipment_detail", c1.j(lVarArr));
            if (str2.length() > 0) {
                yVar.getClass();
                StringBuilder sb6 = new StringBuilder("delivery appid ");
                sb6.append(str2);
                sb6.append(", path:");
                String str3 = aVar.f305456q;
                sb6.append(str3);
                m2.j("Finder.OrderConvert", sb6.toString(), null);
                w0 w0Var = new w0();
                w0Var.f275952b = str2;
                w0Var.f275960f = str3;
                w0Var.f275967k = com.tencent.mm.plugin.appbrand.jsapi.pay.j0.CTRL_INDEX;
                w0Var.f275954c = j4.f304079a.x();
                ((oc) ((b5) n0.c(b5.class))).Ia(s0Var.f20431e, w0Var);
            } else {
                yVar.getClass();
                m2.j("Finder.OrderConvert", "delivery appid is empty", null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/order/ui/OrderConvert$bindDeliveryInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
