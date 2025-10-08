package po3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bu0.z;
import bv4.n0;
import com.tencent.mm.plugin.fts.ui.FTSConvMessageUI;
import com.tencent.mm.plugin.fts.ui.FTSConvTalkerMessageUI;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import nt0.b2;
import o10.w;
import q10.r;
import rs2.p0;
import rs2.p1;
import vr.v1;
import xt.o;
import yt.u2;

/* loaded from: classes9.dex */
public class l implements js2.i {
    @Override // js2.h
    public boolean b(Context context, View view, js2.g gVar, Object... objArr) {
        p0 p0Var = (p0) gVar;
        ((w) ((r) n0.c(r.class))).Fa(gVar.g(), 0L);
        if (!d3.d4(p0Var.f349121s) && !d3.h4(p0Var.f349121s)) {
            boolean zE = b2.E(p0Var.f349121s);
            i9 i9Var = i9.SessionOa;
            if (!zE) {
                String str = p0Var.f349121s;
                if ((str != null && str.equalsIgnoreCase("findersayhisessionholder")) && !i9Var.k(view.getContext(), null)) {
                    return true;
                }
            } else if (!i9Var.k(view.getContext(), null)) {
                return true;
            }
        } else if (!i9.GlobalWeCom.k(view.getContext(), null)) {
            return true;
        }
        int i16 = p0Var.f349120r;
        if (i16 == 0) {
            Intent intentPutExtra = new Intent(context, (Class<?>) FTSConvMessageUI.class).putExtra("Search_Scene", p0Var.f283910h).putExtra("key_conv", p0Var.f349121s).putExtra("key_query", p0Var.g()).putExtra("key_count", 1);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentPutExtra);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/search/ui/item/handler/FTSMessageDataItemClickHandler", "onItemClick", "(Landroid/content/Context;Landroid/view/View;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/search/ui/item/handler/FTSMessageDataItemClickHandler", "onItemClick", "(Landroid/content/Context;Landroid/view/View;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (i16 == 1) {
            u2 u2Var = (u2) n0.c(u2.class);
            String str2 = p0Var.f349121s;
            ((o) u2Var).getClass();
            if (z.i(str2)) {
                ((ur.d) ((v1) n0.c(v1.class))).f375172d.i(new Intent().putExtra("Contact_User", p0Var.f349121s), context);
            } else {
                u2 u2Var2 = (u2) n0.c(u2.class);
                String str3 = p0Var.f349121s;
                ((o) u2Var2).getClass();
                if (z.f(str3)) {
                    Intent intent = new Intent();
                    intent.putExtra("Contact_User", p0Var.f349121s);
                    intent.addFlags(67108864);
                    intent.putExtra("biz_chat_from_scene", 5);
                    oq4.l.u(context, ".ui.bizchat.BizChatConversationUI", intent, null);
                } else if (z.k(p0Var.f349121s)) {
                    vj.o oVarB = z.b(p0Var.f349121s);
                    String strI0 = oVarB == null ? null : oVarB.I0();
                    if (strI0 == null) {
                        strI0 = "";
                    }
                    Intent intent2 = new Intent();
                    intent2.putExtra("rawUrl", strI0);
                    intent2.putExtra("useJs", true);
                    intent2.putExtra("srcUsername", p0Var.f349121s);
                    intent2.putExtra("bizofstartfrom", "enterpriseHomeSubBrand");
                    intent2.addFlags(67108864);
                    oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent2, null);
                } else if (d3.B3(p0Var.f349121s)) {
                    ArrayList arrayListP1 = x8.P1(p0Var.f283907e.f233101c);
                    Intent intent3 = new Intent();
                    intent3.putExtra("Chat_User", p0Var.f349119q.f233147g);
                    intent3.putExtra("finish_direct", true);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    boolean zA = vs4.c.a();
                    e0 e0Var = (e0) n0.c(e0.class);
                    if (e0Var != null) {
                        zA = ((oy1.e) e0Var).Na(d0.clicfg_android_appbrand_contact_support_send_video, zA);
                    }
                    m2.j("MicroMsg.AppBrandContactABTests", "isSupportSendVideo#get, " + zA, null);
                    if (!zA) {
                        intent3.putExtra("key_need_send_video", false);
                    }
                    intent3.putExtra("from_global_search", true);
                    intent3.putExtra("msg_local_id", p0Var.f349119q.f233144d);
                    intent3.putExtra("highlight_keyword_list", arrayListP1);
                    intent3.putExtra("app_brand_chatting_from_scene_new", 5);
                    oq4.l.u(context, ".ui.chatting.AppBrandServiceChattingUI", intent3, null);
                } else if (d3.T3(p0Var.f349121s)) {
                    Intent intentPutExtra2 = new Intent().putExtra("Chat_User", p0Var.f349121s).putExtra("Chat_Self", ((ow2.e) ((ow2.h) ((dw2.e0) n0.c(dw2.e0.class))).da(p0Var.f349121s)).y0()).putExtra("finish_direct", true);
                    intentPutExtra2.putExtra("chat_from_scene", 5);
                    ((ur.d) ((v1) n0.c(v1.class))).f375172d.h(intentPutExtra2, context);
                } else {
                    Intent intentPutExtra3 = new Intent().putExtra("Chat_User", p0Var.f349121s).putExtra("finish_direct", true).putExtra("from_global_search", true).putExtra("msg_local_id", p0Var.f349119q.f233144d).putExtra("highlight_keyword_list", x8.P1(p0Var.f283907e.f233101c));
                    intentPutExtra3.putExtra("chat_from_scene", 5);
                    ((ur.d) ((v1) n0.c(v1.class))).f375172d.h(intentPutExtra3, context);
                }
            }
        } else {
            u2 u2Var3 = (u2) n0.c(u2.class);
            String str5 = p0Var.f349121s;
            ((o) u2Var3).getClass();
            if (z.f(str5)) {
                Intent intent4 = new Intent();
                intent4.putExtra("Contact_User", p0Var.f349121s);
                intent4.addFlags(67108864);
                intent4.putExtra("biz_chat_from_scene", 5);
                oq4.l.u(context, ".ui.bizchat.BizChatConversationUI", intent4, null);
            } else if (z.k(p0Var.f349121s)) {
                vj.o oVarB2 = z.b(p0Var.f349121s);
                String strI02 = oVarB2 == null ? null : oVarB2.I0();
                if (strI02 == null) {
                    strI02 = "";
                }
                Intent intent5 = new Intent();
                intent5.putExtra("rawUrl", strI02);
                intent5.putExtra("useJs", true);
                intent5.putExtra("srcUsername", p0Var.f349121s);
                intent5.putExtra("bizofstartfrom", "enterpriseHomeSubBrand");
                intent5.addFlags(67108864);
                oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent5, null);
            } else if (d3.T3(p0Var.f349121s)) {
                Intent intentPutExtra4 = new Intent().putExtra("Chat_User", p0Var.f349121s).putExtra("Chat_Self", ((ow2.e) ((ow2.h) ((dw2.e0) n0.c(dw2.e0.class))).da(p0Var.f349121s)).y0()).putExtra("finish_direct", true);
                intentPutExtra4.putExtra("chat_from_scene", 5);
                ((ur.d) ((v1) n0.c(v1.class))).f375172d.h(intentPutExtra4, context);
            } else if (p0Var instanceof p1) {
                p1 p1Var = (p1) p0Var;
                Intent intentPutExtra5 = new Intent(context, (Class<?>) FTSConvTalkerMessageUI.class).putExtra("Search_Scene", p1Var.f283910h).putExtra("key_talker_query", p1Var.B.f233162v.f233099a).putExtra("key_talker", p1Var.B.f233145e).putExtra("key_conv", p1Var.f349121s).putExtra("key_query", p1Var.g()).putExtra("detail_type", p1Var.C);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intentPutExtra5);
                Collections.reverse(arrayList2);
                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/search/ui/item/handler/FTSMessageDataItemClickHandler", "onItemClick", "(Landroid/content/Context;Landroid/view/View;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/search/ui/item/handler/FTSMessageDataItemClickHandler", "onItemClick", "(Landroid/content/Context;Landroid/view/View;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                Intent intentPutExtra6 = new Intent(context, (Class<?>) FTSConvMessageUI.class).putExtra("Search_Scene", p0Var.f283910h).putExtra("key_conv", p0Var.f349121s).putExtra("key_query", p0Var.g()).putExtra("key_count", p0Var.f349120r);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(intentPutExtra6);
                Collections.reverse(arrayList3);
                ie0.a.d(context, arrayList3.toArray(), "com/tencent/mm/plugin/search/ui/item/handler/FTSMessageDataItemClickHandler", "onItemClick", "(Landroid/content/Context;Landroid/view/View;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList3.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/search/ui/item/handler/FTSMessageDataItemClickHandler", "onItemClick", "(Landroid/content/Context;Landroid/view/View;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
        return true;
    }
}
