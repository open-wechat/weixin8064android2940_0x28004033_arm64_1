package rs2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.FTSConvMessageUI;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class l0 extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ m0 f349083b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var) {
        super(m0Var);
        this.f349083b = m0Var;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        m0 m0Var = (m0) gVar;
        k0 k0Var = (k0) eVar;
        View view = k0Var.f349075a;
        m0 m0Var2 = this.f349083b;
        e3.h(view, m0Var2.f283906d);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(k0Var.f349076b, m0Var2.f349088q.f233145e);
        e3.a(m0Var.f349092u, k0Var.f349078d);
        e3.a(m0Var.f349093v, k0Var.f349079e);
        e3.a(m0Var2.f349091t, k0Var.f349077c);
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bcg, viewGroup, false);
        k0 k0Var = this.f349083b.f349095x;
        k0Var.f349076b = (ImageView) viewInflate.findViewById(R.id.a_4);
        k0Var.f349077c = (TextView) viewInflate.findViewById(R.id.kbq);
        k0Var.f349078d = (TextView) viewInflate.findViewById(R.id.jue);
        k0Var.f349079e = (TextView) viewInflate.findViewById(R.id.o7z);
        k0Var.f349075a = viewInflate.findViewById(R.id.d0v);
        viewInflate.setTag(k0Var);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        m0 m0Var = this.f349083b;
        int i16 = m0Var.f349089r;
        if (i16 > 1 || i16 == 0) {
            Intent intentPutExtra = new Intent(context, (Class<?>) FTSConvMessageUI.class).putExtra("Search_Scene", m0Var.f283910h).putExtra("key_conv", m0Var.f349088q.f233145e).putExtra("key_query", m0Var.g()).putExtra("key_count", 1);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentPutExtra);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/item/FTSKefuMessageDataItem$FTSKefuMessageViewItem", "onItemClick", "(Landroid/content/Context;Landroid/view/View;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/fts/ui/item/FTSKefuMessageDataItem$FTSKefuMessageViewItem", "onItemClick", "(Landroid/content/Context;Landroid/view/View;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (d3.f4(m0Var.f349088q.f233145e)) {
            Intent intentPutExtra2 = new Intent().putExtra("Chat_User", m0Var.f349090s).putExtra("finish_direct", true).putExtra("from_global_search", true).putExtra("msg_local_id", m0Var.f349088q.f233144d).putExtra("highlight_keyword_list", x8.P1(m0Var.f283907e.f233101c));
            intentPutExtra2.putExtra("chat_from_scene", 5);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.h(intentPutExtra2, context);
        } else if (d3.B3(m0Var.f349088q.f233145e)) {
            ArrayList arrayListP1 = x8.P1(m0Var.f283907e.f233101c);
            Intent intent = new Intent();
            intent.putExtra("Chat_User", m0Var.f349090s);
            intent.putExtra("finish_direct", true);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            boolean zA = vs4.c.a();
            iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
            if (e0Var != null) {
                zA = ((oy1.e) e0Var).Na(iw1.d0.clicfg_android_appbrand_contact_support_send_video, zA);
            }
            m2.j("MicroMsg.AppBrandContactABTests", "isSupportSendVideo#get, " + zA, null);
            if (!zA) {
                intent.putExtra("key_need_send_video", false);
            }
            intent.putExtra("from_global_search", true);
            intent.putExtra("msg_local_id", m0Var.f349088q.f233144d);
            intent.putExtra("highlight_keyword_list", arrayListP1);
            intent.putExtra("app_brand_chatting_from_scene_new", 5);
            oq4.l.u(context, ".ui.chatting.AppBrandServiceChattingUI", intent, null);
        }
        return false;
    }
}
