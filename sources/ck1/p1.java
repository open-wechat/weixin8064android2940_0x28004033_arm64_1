package ck1;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;
import wq4.at6;

/* loaded from: classes7.dex */
public class p1 {

    /* renamed from: a */
    public final o1 f24528a;

    public p1(o1 o1Var) {
        this.f24528a = o1Var;
    }

    public void a(at6 at6Var) {
        int i16 = at6Var.f395100d;
        o1 o1Var = this.f24528a;
        if (i16 != 1) {
            if (i16 == 2) {
                Intent intent = new Intent();
                intent.putExtra("enterprise_from_scene", 1);
                intent.putExtra("enterprise_biz_name", o1Var.a());
                oq4.l.j(o1Var.getContext(), "brandservice", ".ui.EnterpriseBizContactListUI", intent, null);
                return;
            }
            if (i16 != 3) {
                return;
            }
            String str = at6Var.f395103g;
            Intent intent2 = new Intent();
            intent2.putExtra("rawUrl", str);
            intent2.putExtra("useJs", true);
            intent2.putExtra("bizofstartfrom", "enterpriseHomeSubBrand");
            intent2.addFlags(67108864);
            oq4.l.j(o1Var.getContext(), "webview", ".ui.tools.WebViewUI", intent2, null);
            return;
        }
        try {
            Intent intent3 = new Intent();
            intent3.setClassName(o1Var.getContext(), "com.tencent.mm.ui.conversation.EnterpriseConversationUI");
            intent3.putExtra("enterprise_biz_name", o1Var.a());
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String strA = o1Var.a();
            ((o53.a) u0Var).getClass();
            intent3.putExtra("enterprise_biz_display_name", nt0.x1.c(strA));
            Context context = o1Var.getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent3);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/brandservice/ui/EnterpriseBizEntranceListUI$BizEntranceListItemBinding", "jumpToMsgListUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/brandservice/ui/EnterpriseBizEntranceListUI$BizEntranceListItemBinding", "jumpToMsgListUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BrandService.EnterpriseBizEntranceListUI", "jumpToMsgListUI fail, father=%s, error msg: %s", o1Var.a(), th6.getMessage());
        }
    }
}
