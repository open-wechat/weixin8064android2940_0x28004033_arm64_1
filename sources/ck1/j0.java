package ck1;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizContactListView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.at6;
import yt.u2;

/* loaded from: classes7.dex */
public class j0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnterpriseBizContactListView f24485d;

    public j0(EnterpriseBizContactListView enterpriseBizContactListView) {
        this.f24485d = enterpriseBizContactListView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/EnterpriseBizContactListView$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        Object tag = view.getTag();
        if (tag == null || !(tag instanceof u0)) {
            ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/EnterpriseBizContactListView$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        u0 u0Var = (u0) tag;
        at6 at6Var = u0Var.f24556c;
        EnterpriseBizContactListView enterpriseBizContactListView = this.f24485d;
        if (at6Var != null) {
            enterpriseBizContactListView.A.a(at6Var);
            ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/EnterpriseBizContactListView$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (x8.K0(u0Var.f24554a)) {
            ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/EnterpriseBizContactListView$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        boolean zK = bu0.z.k(u0Var.f24554a);
        u2 u2Var = (u2) bv4.n0.c(u2.class);
        String str = u0Var.f24554a;
        ((xt.o) u2Var).getClass();
        boolean zF = bu0.z.f(str);
        vj.o oVarB = bu0.z.b(u0Var.f24554a);
        String strI0 = oVarB == null ? null : oVarB.I0();
        if (strI0 == null) {
            strI0 = "";
        }
        if (zK) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", strI0);
            intent.putExtra("useJs", true);
            intent.putExtra("srcUsername", u0Var.f24554a);
            intent.putExtra("bizofstartfrom", "enterpriseHomeSubBrand");
            intent.addFlags(67108864);
            oq4.l.j(enterpriseBizContactListView.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
            EnterpriseBizContactListView.g(enterpriseBizContactListView, oVarB, 2);
            ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/EnterpriseBizContactListView$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (zF) {
            Intent intent2 = new Intent();
            intent2.putExtra("Contact_User", u0Var.f24554a);
            intent2.addFlags(67108864);
            intent2.putExtra("biz_chat_from_scene", 3);
            oq4.l.u(enterpriseBizContactListView.getContext(), ".ui.bizchat.BizChatConversationUI", intent2, null);
        } else {
            Intent intent3 = new Intent();
            intent3.addFlags(67108864);
            intent3.putExtra("finish_direct", true);
            intent3.putExtra("Chat_User", u0Var.f24554a);
            intent3.putExtra("chat_from_scene", 2);
            Context context = enterpriseBizContactListView.getContext();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandService.BrandServiceApplication", "startChattingUI", null);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.h(intent3, context);
            EnterpriseBizContactListView.g(enterpriseBizContactListView, oVarB, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/EnterpriseBizContactListView$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
