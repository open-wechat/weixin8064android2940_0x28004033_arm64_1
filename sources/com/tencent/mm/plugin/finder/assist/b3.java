package com.tencent.mm.plugin.finder.assist;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.view.View;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePostPendingUI;
import com.tencent.mm.ui.nk;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import dz0.na;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.ax2;
import wq4.vr5;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class b3 {

    /* renamed from: a */
    public static final b3 f96532a = new b3();

    /* renamed from: b */
    public static final List f96533b = ph5.c0.i(1, 2, 3, 4, 5, 7, 8, 9, 10, 11);

    public final void a(View view) {
        if (view != null) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + nk.h(view.getContext()), view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final boolean b(Context context, String packageName) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(packageName, "packageName");
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderGameLiveUtil", "checkInstalled " + packageName + " Exception: %s", e16.getMessage());
        }
        return context.getPackageManager().getPackageInfo(packageName, 64) != null;
    }

    public final void c(Context context, String downloadUrl) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(downloadUrl, "downloadUrl");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLiveUtil", "download SecondCut url ".concat(downloadUrl), null);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", downloadUrl);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final void d(int i16, String errMsg, String str, String str2) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errCode", i16);
        jSONObject.put("errmsg", errMsg);
        kotlin.jvm.internal.o.f(jSONObject.toString(), "toString(...)");
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da(str == null ? "" : str, jSONObject.toString(), str2 == null ? "" : str2, -1, "");
    }

    public final void e(LinkedList gameList) {
        Iterator it;
        kotlin.jvm.internal.o.g(gameList, "gameList");
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        long j16 = 1024;
        long j17 = (memoryInfo.totalMem / j16) / j16;
        Iterator it5 = gameList.iterator();
        while (it5.hasNext()) {
            LinkedList list = ((ax2) it5.next()).getList(2);
            if (list != null && (it = list.iterator()) != null) {
                while (it.hasNext()) {
                    zw2 zw2Var = (zw2) it.next();
                    if (j17 <= zw2Var.getInteger(10)) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLiveUtil", "#filterGame2 remove game by mem: " + zw2Var.getString(1) + ", min_mem_size=" + zw2Var.getInteger(10) + ", totalMem=" + j17, null);
                        it.remove();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.pi0 f() {
        /*
            r9 = this;
            java.lang.Class<lc0.s> r0 = lc0.s.class
            bv4.m r0 = bv4.n0.c(r0)
            lc0.s r0 = (lc0.s) r0
            lc0.u r1 = lc0.u.f297412g
            java.lang.String r2 = "DisableScreenCastGame"
            wm4.v2 r0 = (wm4.v2) r0
            java.lang.String r0 = r0.aa(r1, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "#isNotLowDeviceScreenCastGame DisableScreenCastGame->cfgValue="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "Finder.FinderGameLiveUtil"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            r1 = 0
            r4 = 1
            if (r0 == 0) goto L33
            int r5 = r0.length()
            if (r5 != 0) goto L31
            goto L33
        L31:
            r5 = r1
            goto L34
        L33:
            r5 = r4
        L34:
            if (r5 != 0) goto L48
            float r0 = com.tencent.mm.sdk.platformtools.x8.B1(r0)
            r5 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L42
            r0 = r4
            goto L43
        L42:
            r0 = r1
        L43:
            if (r0 != 0) goto L46
            goto L48
        L46:
            r0 = r1
            goto L49
        L48:
            r0 = r4
        L49:
            r0 = r0 ^ r4
            x52.nl r5 = x52.nl.f420402a
            oh5.g r5 = x52.nl.f420568u5
            r6 = r5
            oh5.n r6 = (oh5.n) r6
            java.lang.Object r6 = r6.getValue()
            o32.g r6 = (o32.g) r6
            java.lang.Object r6 = r6.p()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            if (r6 != r4) goto L65
            r6 = r4
            goto L66
        L65:
            r6 = r1
        L66:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "#genExtDeviceInfo isLowDevice="
            r7.<init>(r8)
            r7.append(r0)
            java.lang.String r8 = " FINDER_LIVE_SCREEN_CAST_LOW_DEVICE_ENABLE="
            r7.append(r8)
            oh5.n r5 = (oh5.n) r5
            java.lang.Object r5 = r5.getValue()
            o32.g r5 = (o32.g) r5
            java.lang.Object r5 = r5.p()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r3)
            wq4.pi0 r2 = new wq4.pi0
            r2.<init>()
            java.lang.String r3 = vn.w0.m()
            r5 = 2
            r2.set(r5, r3)
            java.lang.String r3 = android.os.Build.BRAND
            r2.set(r1, r3)
            java.lang.String r3 = android.os.Build.MANUFACTURER
            r2.set(r4, r3)
            java.lang.String r3 = android.os.Build.VERSION.RELEASE
            r5 = 3
            r2.set(r5, r3)
            java.lang.String r3 = android.os.Build.VERSION.INCREMENTAL
            r5 = 4
            r2.set(r5, r3)
            java.lang.String r3 = android.os.Build.DISPLAY
            r5 = 5
            r2.set(r5, r3)
            if (r0 == 0) goto Lbf
            if (r6 != 0) goto Lbf
            r1 = r4
        Lbf:
            r0 = 6
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.set(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.b3.f():wq4.pi0");
    }

    public final String g(boolean z16, int i16, String gameName, Context context, int i17) {
        kotlin.jvm.internal.o.g(gameName, "gameName");
        kotlin.jvm.internal.o.g(context, "context");
        if (z16) {
            String string = i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? i16 != 7 ? context.getString(R.string.d08, gameName) : context.getString(R.string.d09, gameName) : context.getString(R.string.d07, gameName) : context.getString(R.string.d06, gameName) : context.getString(R.string.d05, gameName) : context.getString(R.string.d04, gameName);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        String string2 = i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? i16 != 7 ? i16 != 8 ? context.getString(R.string.cyu, gameName) : context.getString(R.string.cyt, gameName) : context.getString(R.string.czs, gameName) : context.getString(R.string.cys, gameName) : context.getString(R.string.cyr, gameName) : context.getString(R.string.cyq, gameName) : context.getString(R.string.cyp, gameName);
        kotlin.jvm.internal.o.d(string2);
        String string3 = i17 == 1 ? context.getString(R.string.d0_) : "";
        kotlin.jvm.internal.o.d(string3);
        return string2.concat(string3);
    }

    public final SpannableString h(Context context, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        String string = z16 ? context.getString(R.string.l4y) : context.getString(R.string.l4v);
        kotlin.jvm.internal.o.d(string);
        String string2 = context.getString(i16, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        int I = wk5.n0.I(string2, string, 0, false, 6, null);
        int length = string.length() + I;
        SpannableString spannableString = new SpannableString(string2);
        if (I <= 0 || length > string2.length()) {
            length = string2.length();
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderGameLiveUtil", "license text err,all string:" + string2 + ",license:" + string, null);
            I = 0;
        }
        spannableString.setSpan(new z2(z16, context), I, length, 33);
        return spannableString;
    }

    public final String i(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        switch (i16) {
            case 2:
            case 9:
                String string = context.getString(R.string.mhl);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                return string;
            case 3:
                String string2 = context.getString(R.string.mhk);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                return string2;
            case 4:
                String string3 = context.getString(R.string.mhi);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                return string3;
            case 5:
                String string4 = context.getString(R.string.mhm);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
                return string4;
            case 6:
            default:
                String string5 = context.getString(R.string.mhj);
                kotlin.jvm.internal.o.f(string5, "getString(...)");
                return string5;
            case 7:
                String string6 = context.getString(R.string.mhn);
                kotlin.jvm.internal.o.f(string6, "getString(...)");
                return string6;
            case 8:
                String string7 = context.getString(R.string.ngc);
                kotlin.jvm.internal.o.f(string7, "getString(...)");
                return string7;
        }
    }

    public final String j(String text, int i16) {
        kotlin.jvm.internal.o.g(text, "text");
        Pattern patternCompile = Pattern.compile("[\u4e00-\u9fa5]");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        int length = text.length();
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i17 < length) {
            int i26 = i17 + 1;
            String strSubstring = text.substring(i17, i26);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            if (patternCompile.matcher(strSubstring).matches()) {
                i19++;
            } else {
                i18++;
            }
            if ((i19 * 2) + i18 > i16 * 2) {
                String strSubstring2 = text.substring(0, i17);
                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                return strSubstring2.concat("...");
            }
            i17 = i26;
        }
        return text;
    }

    public final void k(Intent intent) throws JSONException {
        intent.addFlags(268435456);
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        pa.t5((pa) mVarC, context, intent, 0L, null, 0, 0, false, 124, null);
        intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, FinderLivePostPendingUI.class);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/FinderGameLiveUtil", "goToLivePostUI", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/finder/assist/FinderGameLiveUtil", "goToLivePostUI", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void l(JSONObject jSONObject, Intent intent, vr5 vr5Var, String str) throws JSONException {
        String string = jSONObject.getString("ticket");
        intent.putExtra("KEY_POST_FROM_SHARE", vr5Var.toByteArray());
        intent.putExtra("KEY_TICKET", string);
        intent.putExtra("KEY_APPID", str);
        intent.putExtra("KEY_FROM_SCAN", false);
        na naVar = (na) bv4.n0.c(na.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((j0) naVar).Rb(context, intent);
    }

    public final void m(int i16, JSONObject jSONObject, String str, Intent intent) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLiveUtil", "jumpGameLiveUI action:" + i16, null);
        String string = jSONObject.getString("liveObjectExportId");
        String strLc = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).lc(11, 8, 65);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        v52.p3.f378610a.i(i16, intent, string, 0L, strE, strLc, "");
    }

    public final void n(JSONObject jSONObject, String str, Intent intent) throws JSONException {
        if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ie()) {
            new i62.v(str, 0, false, null, false, null, 60, null).j().K(new a3(intent, jSONObject.optString("ticket", ""), str, 0));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderGameLiveUtil", "CgiFinderLiveGetUserGameConfig failed.", null);
            k(intent);
        }
    }

    public final void o(tb2.e liveData, int i16, int i17, String str) throws JSONException {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        if (((zd2.v0) liveData.a(zd2.v0.class)).P) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", String.valueOf(i16));
            jSONObject.put("appid", str);
            jSONObject.put("gametype", String.valueOf(i17));
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.F1, jSONObject.toString(), null, 4, null);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", i16 == 1 ? "23" : "24");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("appid", str);
        jSONObject3.put("gametype", String.valueOf(i17));
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        yc2.a1 a1Var = yc2.a1.f433727e;
        String string = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        String string2 = jSONObject3.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        h0Var.Na(18L, strR, wk5.i0.r(string2, ",", ";", false));
    }

    public final int p(int i16) {
        if (i16 != 1) {
            if (i16 != 20009) {
                if (i16 == 20036) {
                    vb5.m[] mVarArr = vb5.m.f380890d;
                    return 1;
                }
                if (i16 != 20001 && i16 != 20002) {
                    if (i16 != 20013) {
                        if (i16 == 20014) {
                            vb5.m[] mVarArr2 = vb5.m.f380890d;
                            return 11;
                        }
                        if (i16 == 20019) {
                            vb5.m[] mVarArr3 = vb5.m.f380890d;
                            return 13;
                        }
                        if (i16 == 20020) {
                            vb5.m[] mVarArr4 = vb5.m.f380890d;
                            return 14;
                        }
                        switch (i16) {
                            case 10005:
                                vb5.m[] mVarArr5 = vb5.m.f380890d;
                                return 3;
                            case 10006:
                            case CdnLogic.kMediaTypeFavoriteBigFile /* 10007 */:
                                vb5.m[] mVarArr6 = vb5.m.f380890d;
                                return 6;
                            case 10008:
                                vb5.m[] mVarArr7 = vb5.m.f380890d;
                                return 7;
                            default:
                                switch (i16) {
                                    case 100000:
                                        vb5.m[] mVarArr8 = vb5.m.f380890d;
                                        return 1;
                                    case 100001:
                                        vb5.m[] mVarArr9 = vb5.m.f380890d;
                                        return 16;
                                    default:
                                        vb5.m[] mVarArr10 = vb5.m.f380890d;
                                        return 0;
                                }
                        }
                    }
                }
            }
            vb5.m[] mVarArr11 = vb5.m.f380890d;
            return 10;
        }
        vb5.m[] mVarArr12 = vb5.m.f380890d;
        return 2;
    }
}
