package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class y2 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final y2 f176523d = new y2();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String str;
        gj4.g gVar;
        Object obj;
        oh5.f0 f0Var;
        Activity activity;
        Object obj2;
        String string;
        Object obj3;
        String string2;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str2 = (String) ((HashMap) msg.f247333a).get("action");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleHaoKanAction", "JsApiHandleHaoKanAction action=%s", str2);
        boolean z16 = str2 == null || str2.length() == 0;
        gj4.g gVar2 = env.f247399d;
        if (z16) {
            gVar2.c(msg.f247558c, msg.f247564i + ":fail action is empty", null);
            return true;
        }
        int iHashCode = str2.hashCode();
        ti4.j0 j0Var = ti4.k0.f364830a;
        String str3 = "result";
        switch (iHashCode) {
            case -1893015372:
                if (!str2.equals("checkSyncHaoKanPermission")) {
                    return false;
                }
                if (com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("tophitory_show_init_dialog", false)) {
                    HashMap map = new HashMap();
                    map.put("result", 1);
                    map.put("dialogShowed", 0);
                    gVar2.c(msg.f247558c, msg.f247564i + ":ok", map);
                } else {
                    WeakReference weakReferenceK = com.tencent.mm.app.x.k();
                    if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
                        str = ":ok";
                        gVar = gVar2;
                        obj = "dialogShowed";
                        f0Var = null;
                    } else {
                        xa0.g0 g0Var = (xa0.g0) bv4.n0.c(xa0.g0.class);
                        x2 x2Var = new x2(env, msg);
                        if (((wa0.h0) g0Var).da()) {
                            String string3 = activity.getString(R.string.oat);
                            kotlin.jvm.internal.o.f(string3, "getString(...)");
                            gVar = gVar2;
                            String string4 = activity.getString(R.string.oas);
                            kotlin.jvm.internal.o.f(string4, "getString(...)");
                            try {
                                obj3 = ((HashMap) msg.f247333a).get("haoKanScene");
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandleHaoKanAction", "checkHaoKanPermission New, e = %s", e16);
                            }
                            if (kotlin.jvm.internal.o.b("1", obj3)) {
                                string2 = activity.getString(R.string.oas);
                                kotlin.jvm.internal.o.f(string2, "getString(...)");
                            } else if (kotlin.jvm.internal.o.b("2", obj3)) {
                                string2 = activity.getString(R.string.oar);
                                kotlin.jvm.internal.o.f(string2, "getString(...)");
                            } else {
                                if (kotlin.jvm.internal.o.b("3", obj3)) {
                                    string2 = activity.getString(R.string.oau);
                                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleHaoKanAction", "handleCheckSyncHanKanPermissionAction New, type = %s, tips = %s", obj3, string4);
                                String str4 = string4;
                                ((sb0.c3) ((tb0.b1) bv4.n0.c(tb0.b1.class))).getClass();
                                obj = "dialogShowed";
                                j0Var.b(activity, x2Var, str4, string3, true, "tophitory_show_init_dialog");
                                str3 = "result";
                                str = ":ok";
                            }
                            string4 = string2;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleHaoKanAction", "handleCheckSyncHanKanPermissionAction New, type = %s, tips = %s", obj3, string4);
                            String str42 = string4;
                            ((sb0.c3) ((tb0.b1) bv4.n0.c(tb0.b1.class))).getClass();
                            obj = "dialogShowed";
                            j0Var.b(activity, x2Var, str42, string3, true, "tophitory_show_init_dialog");
                            str3 = "result";
                            str = ":ok";
                        } else {
                            gVar = gVar2;
                            obj = "dialogShowed";
                            str = ":ok";
                            String string5 = activity.getString(R.string.k1d);
                            kotlin.jvm.internal.o.f(string5, "getString(...)");
                            try {
                                obj2 = ((HashMap) msg.f247333a).get("haoKanScene");
                            } catch (Exception e17) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandleHaoKanAction", "checkHaoKanPermission, e = %s", e17);
                            }
                            if (kotlin.jvm.internal.o.b("1", obj2)) {
                                string = activity.getString(R.string.k1d);
                                kotlin.jvm.internal.o.f(string, "getString(...)");
                            } else if (kotlin.jvm.internal.o.b("2", obj2)) {
                                string = activity.getString(R.string.k1c);
                                kotlin.jvm.internal.o.f(string, "getString(...)");
                            } else {
                                if (kotlin.jvm.internal.o.b("3", obj2)) {
                                    string = activity.getString(R.string.k1e);
                                    kotlin.jvm.internal.o.f(string, "getString(...)");
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleHaoKanAction", "handleCheckSyncHanKanPermissionAction, type = %s, tips = %s", obj2, string5);
                                ((sb0.c3) ((tb0.b1) bv4.n0.c(tb0.b1.class))).getClass();
                                j0Var.d(activity, x2Var, string5);
                            }
                            string5 = string;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleHaoKanAction", "handleCheckSyncHanKanPermissionAction, type = %s, tips = %s", obj2, string5);
                            ((sb0.c3) ((tb0.b1) bv4.n0.c(tb0.b1.class))).getClass();
                            j0Var.d(activity, x2Var, string5);
                        }
                        f0Var = oh5.f0.f319900a;
                    }
                    if (f0Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleHaoKanAction", "handleCheckSyncHanKanPermissionAction activity is null", null);
                        HashMap map2 = new HashMap();
                        map2.put(str3, 0);
                        map2.put(obj, 0);
                        gVar.c(msg.f247558c, msg.f247564i + str, map2);
                    }
                }
                return true;
            case -824426050:
                if (!str2.equals("openHaoKanSettingsPage")) {
                    return false;
                }
                String str5 = (String) ((HashMap) msg.f247333a).get("mode");
                if (str5 == null) {
                    str5 = "normal";
                }
                xa0.g0 g0Var2 = (xa0.g0) bv4.n0.c(xa0.g0.class);
                Context context = env.f247396a;
                ((wa0.h0) g0Var2).getClass();
                o94.u.t(context, str5);
                break;
            case 24293759:
                if (!str2.equals("isHaoKanSwitchOn")) {
                    return false;
                }
                HashMap map3 = new HashMap();
                boolean zAa = ((wa0.w) ((xa0.e0) bv4.n0.c(xa0.e0.class))).aa();
                map3.put("isOpen", Boolean.valueOf(zAa));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleHaoKanAction", "checkHaoKanSwitchOn isOpen " + zAa, null);
                gVar2.c(msg.f247558c, msg.f247564i + ":ok", map3);
                break;
            case 1195381771:
                if (!str2.equals("checkSyncCommentPermission")) {
                    return false;
                }
                if (!com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("tophitory_show_comment_dialog", false)) {
                    WeakReference weakReferenceK2 = com.tencent.mm.app.x.k();
                    kotlin.jvm.internal.o.f(weakReferenceK2, "getTopActivity(...)");
                    if (((Activity) weakReferenceK2.get()) == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleHaoKanAction", "handleCheckSyncCommentPermission activity is null", null);
                        HashMap map4 = new HashMap();
                        map4.put("result", 0);
                        map4.put("dialogShowed", 0);
                        gVar2.c(msg.f247558c, msg.f247564i + ":ok", map4);
                        break;
                    } else {
                        tb0.b1 b1Var = (tb0.b1) bv4.n0.c(tb0.b1.class);
                        Activity activity2 = (Activity) weakReferenceK2.get();
                        kotlin.jvm.internal.o.d(activity2);
                        w2 w2Var = new w2(env, msg);
                        ((sb0.c3) b1Var).getClass();
                        j0Var.c(activity2, w2Var, true);
                        break;
                    }
                } else {
                    HashMap map5 = new HashMap();
                    map5.put("result", 1);
                    map5.put("dialogShowed", 0);
                    gVar2.c(msg.f247558c, msg.f247564i + ":ok", map5);
                    break;
                }
            default:
                return false;
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 335;
    }

    @Override // gj4.q2
    public String c() {
        return "handleHaokanAction";
    }

    @Override // jj4.a
    public boolean d() {
        return true;
    }
}
