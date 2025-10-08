package jq3;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import bu0.x2;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.shake.ui.TVInfoUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import dl.cf;
import dl.jx;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import rg0.j1;
import vr.v1;
import yy0.o1;

/* loaded from: classes9.dex */
public abstract class z {
    public static void a(h0 h0Var, Context context, int i16) {
        if (h0Var == null) {
            return;
        }
        if (!x8.K0(h0Var.field_username) || !x8.K0(h0Var.field_deeplink)) {
            b(h0Var.field_username, h0Var.field_deeplink, i16, context);
            m2.j("Micromsg.ShakeTVLogic", "doShakeTvHistoryItemClick start do nth", null);
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[3];
        String str = h0Var.field_username;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = 0;
        g0Var.c(12108, objArr);
    }

    public static void b(String str, String str2, int i16, Context context) {
        if (x8.K0(str2)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setData(Uri.parse(str2));
        intent.putExtra("translate_link_scene", (i16 == 3 || i16 == 4) ? 17 : 16);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/shake/shakemedia/model/ShakeTVLogic", "doShakeTvOpenTempSession", "(Ljava/lang/String;Ljava/lang/String;ILandroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/shake/shakemedia/model/ShakeTVLogic", "doShakeTvOpenTempSession", "(Ljava/lang/String;Ljava/lang/String;ILandroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        m2.j("Micromsg.ShakeTVLogic", "doShakeTvHistoryItemClick start tempsession open deeplink", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[3];
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = 1;
        g0Var.c(12108, objArr);
    }

    public static void c(eq3.r rVar, Context context, boolean z16) {
        if (rVar == null) {
        }
        switch (rVar.field_type) {
            case 6:
                String str = rVar.field_username;
                d3 d3VarN = ((o3) n8.b().r()).n(str, true);
                if (d3VarN != null) {
                    Intent intent = new Intent();
                    if (d3VarN.u2() && d3VarN.o2()) {
                        x2.Ka().g1(str);
                        if (rVar.field_distance.equals("1")) {
                            intent.putExtra("Chat_User", str);
                            intent.putExtra("finish_direct", true);
                            ((ur.d) ((v1) n0.c(v1.class))).f375172d.h(intent, context);
                            break;
                        }
                    }
                    intent.putExtra("Contact_User", str);
                    intent.putExtra("force_get_contact", true);
                    oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
                    break;
                }
                break;
            case 7:
                Intent intent2 = new Intent();
                intent2.putExtra("geta8key_scene", z16 ? 26 : 18);
                intent2.putExtra("stastic_scene", 6);
                intent2.putExtra("KAppId", "wxaf060266bfa9a35c");
                Bundle bundle = new Bundle();
                bundle.putString("jsapi_args_appid", "wxaf060266bfa9a35c");
                intent2.putExtra("jsapiargs", bundle);
                intent2.putExtra("rawUrl", rVar.field_username);
                intent2.putExtra("srcUsername", rVar.field_distance);
                ((ur.d) ((v1) n0.c(v1.class))).f375172d.z(intent2, context);
                break;
            case 8:
                Intent intent3 = new Intent();
                intent3.setClass(context, TVInfoUI.class);
                intent3.putExtra("key_TV_xml_bytes", rVar.field_lvbuffer);
                intent3.putExtra("key_TV_come_from_shake", true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent3);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/shake/shakemedia/model/ShakeTVLogic", "handleRedirect", "(Lcom/tencent/mm/plugin/shake/model/ShakeItem;Landroid/content/Context;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/shake/shakemedia/model/ShakeTVLogic", "handleRedirect", "(Lcom/tencent/mm/plugin/shake/model/ShakeItem;Landroid/content/Context;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                break;
            case 9:
                GetA8KeyRedirectEvent getA8KeyRedirectEvent = new GetA8KeyRedirectEvent();
                cf cfVar = getA8KeyRedirectEvent.f51721g;
                cfVar.f212489a = 11;
                cfVar.f212490b = rVar.field_username;
                cfVar.f212491c = new WeakReference(context);
                getA8KeyRedirectEvent.f181874d = null;
                getA8KeyRedirectEvent.b(Looper.myLooper());
                break;
            case 10:
                Intent intent4 = new Intent();
                intent4.putExtra("key_product_id", rVar.field_username);
                intent4.putExtra("key_product_scene", 9);
                oq4.l.j(context, "product", ".ui.MallProductUI", intent4, null);
                break;
            case 12:
                b(rVar.field_distance, rVar.field_username, z16 ? 4 : 3, context);
                break;
            case 13:
                String str2 = rVar.field_username;
                String str3 = rVar.field_reserved3;
                int i16 = rVar.field_reserved2;
                if (!x8.K0(str2)) {
                    StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                    jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                    jxVar.f213336a = str2;
                    if (str3 == null) {
                        str3 = "";
                    }
                    jxVar.f213337b = str3;
                    jxVar.f213338c = 0;
                    jxVar.f213339d = i51.h.CTRL_INDEX;
                    jxVar.f213344i = i16;
                    startAppBrandUIFromOuterEvent.e();
                    m2.j("Micromsg.ShakeTVLogic", "gotoAppBrand userName:%s, path:%s, scene:%d openType:%d version:%d", jxVar.f213336a, jxVar.f213337b, Integer.valueOf(jxVar.f213339d), Integer.valueOf(jxVar.f213338c), Integer.valueOf(jxVar.f213344i));
                    break;
                } else {
                    m2.j("Micromsg.ShakeTVLogic", "gotoAppBrand commField.app_brand_user_name is null", null);
                    break;
                }
        }
    }

    public static boolean d(int i16) {
        return 7 == i16 || 6 == i16 || 8 == i16 || 9 == i16 || 10 == i16 || 12 == i16 || 13 == i16;
    }

    public static boolean e() {
        if (o1.f440461k) {
            return true;
        }
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("ShowShakeTV");
        return !x8.K0(strD) && strD.equals("1");
    }
}
