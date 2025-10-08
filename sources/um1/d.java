package um1;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.card.ui.CardNewMsgUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import dl.jx;
import java.util.ArrayList;
import java.util.Collections;
import nt0.b2;
import wq4.s20;

/* loaded from: classes13.dex */
public abstract class d {
    public static void a(MMActivity mMActivity, int i16, v9 v9Var) {
        Intent intent = new Intent();
        intent.putExtra("select_is_ret", false);
        intent.putExtra("Select_Conv_Type", 3);
        oq4.l.w(mMActivity, ".ui.transmit.SelectConversationUI", intent, i16, v9Var);
    }

    public static void b(MMActivity mMActivity, boolean z16) {
        Intent intent = new Intent(mMActivity, (Class<?>) CardNewMsgUI.class);
        intent.putExtra("from_menu", z16);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(mMActivity, arrayList.toArray(), "com/tencent/mm/plugin/card/util/CardActivityHelper", "goCardNewMsgUI", "(Lcom/tencent/mm/ui/MMActivity;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMActivity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mMActivity, "com/tencent/mm/plugin/card/util/CardActivityHelper", "goCardNewMsgUI", "(Lcom/tencent/mm/ui/MMActivity;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "CardMsgCenterView", 0, "", "", 0, 0, "", 0, "");
    }

    public static void c(MMActivity mMActivity, float f16, float f17, String str, String str2) {
        Intent intent = new Intent();
        intent.putExtra("map_view_type", 13);
        intent.putExtra("kwebmap_slat", f16);
        intent.putExtra("kwebmap_lng", f17);
        intent.putExtra("kPoiName", str);
        intent.putExtra("Kwebmap_locaion", str2);
        oq4.l.j(mMActivity, oa.b.LOCATION, ".ui.RedirectUI", intent, null);
    }

    public static boolean d(String str, String str2, String str3, int i16, int i17) {
        if (x8.K0(str2)) {
            m2.j("MicroMsg.CardActivityHelper", "gotoAppBrand commField.app_brand_user_name is null", null);
            return false;
        }
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str2;
        if (str3 == null) {
            str3 = "";
        }
        jxVar.f213337b = str3;
        jxVar.f213338c = i17;
        if (i16 == 26) {
            jxVar.f213339d = 1029;
        } else {
            jxVar.f213339d = 1028;
        }
        jxVar.f213340e = str;
        jxVar.f213348m = true;
        startAppBrandUIFromOuterEvent.e();
        m2.j("MicroMsg.CardActivityHelper", "gotoAppBrand userName:%s, path:%s, scene:%d openType:%d", jxVar.f213336a, jxVar.f213337b, Integer.valueOf(jxVar.f213339d), Integer.valueOf(jxVar.f213338c));
        return true;
    }

    public static boolean e(String str, s20 s20Var, int i16, int i17) {
        if (s20Var != null) {
            return d(str, s20Var.f409530p, s20Var.f409531q, i16, i17);
        }
        m2.j("MicroMsg.CardActivityHelper", "gotoAppBrand commField is null", null);
        return false;
    }

    public static void f(String str, String str2, int i16) {
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        jxVar.f213337b = str2;
        if (i16 > 0) {
            jxVar.f213344i = i16;
        }
        jxVar.f213339d = 1028;
        startAppBrandUIFromOuterEvent.e();
    }

    public static void g(MMActivity mMActivity, int i16, String str, boolean z16, cm1.j jVar) {
        Intent intent = new Intent();
        intent.putExtra("key_from_scene", 3);
        intent.putExtra("key_expire_time", i16);
        intent.putExtra("key_begin_time", System.currentTimeMillis());
        intent.putExtra("key_card_tips", str);
        intent.putExtra("key_is_mark", z16);
        intent.putExtra("key_card_id", jVar.f());
        intent.putExtra("key_user_card_id", jVar.g());
        intent.putExtra("key_card_code", jVar.q0().f416322o);
        oq4.l.j(mMActivity, "offline", ".ui.WalletOfflineEntranceUI", intent, null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(11850, 5, 0);
        g0Var.c(19671, 1, jVar.g());
    }

    public static void h(MMActivity mMActivity, String str) {
        Intent intent = new Intent();
        intent.putExtra("KEY_BRAND_NAME", str);
        oq4.l.j(mMActivity, "card", ".ui.CardShowWaringTransparentUI", intent, null);
    }

    public static void i(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (context == null) {
            m2.e("MicroMsg.CardActivityHelper", "context is null, err", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str);
        intent.putExtra("force_get_contact", true);
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public static void j(MMActivity mMActivity, String str, int i16) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("stastic_scene", i16);
        oq4.l.j(mMActivity, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public static void k(MMActivity mMActivity, String str, String str2) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("stastic_scene", 0);
        intent.putExtra("rawUrl", str);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str2);
        oq4.l.j(mMActivity, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public static void l(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!b2.H(str)) {
            i(context, str);
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("Chat_User", str);
            intent.putExtra("finish_direct", true);
            oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
        }
    }
}
