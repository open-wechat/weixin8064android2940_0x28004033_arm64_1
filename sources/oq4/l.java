package oq4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.plugin.appbrand.jsapi.lbs.r0;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.pluginsdk.ui.n;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.service.ProcessService$DexOptProcessService;
import com.tencent.mm.service.ProcessService$ExDeviceProcessService;
import com.tencent.mm.service.ProcessService$LiteProcessService;
import com.tencent.mm.service.ProcessService$MMProcessService;
import com.tencent.mm.service.ProcessService$PushProcessServicer;
import com.tencent.mm.service.ProcessService$SandBoxProcessService;
import com.tencent.mm.service.ProcessService$SupportProcessService;
import com.tencent.mm.service.ProcessService$ToolsProcessService;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.qc;
import com.tencent.mm.ui.v9;
import com.tencent.xweb.z2;
import gu4.f0;
import gu4.h0;
import iw1.d0;
import iw1.e0;
import j45.o0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.o;
import rg0.j1;
import rg0.m;

/* loaded from: classes9.dex */
public abstract class l {

    /* renamed from: a */
    public static final List f321457a;

    /* renamed from: b */
    public static final List f321458b;

    /* renamed from: c */
    public static final String[] f321459c;

    /* renamed from: d */
    public static final HashSet f321460d;

    static {
        HashMap map = new HashMap();
        map.put(oa.b.LOCATION, "talkroom");
        map.put("talkroom", "voip");
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        f321457a = copyOnWriteArrayList;
        f321458b = new CopyOnWriteArrayList();
        copyOnWriteArrayList.add(new e());
        f321459c = new String[]{w9.a(R.string.fyt), w9.a(R.string.fyx), w9.a(R.string.fyr)};
        f321460d = new f();
    }

    public static void A(Intent intent) {
        f0.e(intent, "mm", true, e("mm"));
    }

    public static void B(Context context, String str, String str2, Intent intent) {
        boolean z16;
        String str3 = str + str2;
        List list = f321457a;
        o.f(list, "getInterceptors(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            } else if (((i) it.next()).b(context, str3, intent, 0, null)) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        String str4 = "com.tencent.mm.plugin." + str;
        if (str2.startsWith(".")) {
            str2 = str4 + str2;
        }
        intent.setClassName(a3.f181961b, str2);
        MMWizardActivity.O6(context, intent);
    }

    public static void C(Context context, String str, String str2, Intent intent, Intent intent2) {
        boolean z16;
        String str3 = str + str2;
        List list = f321457a;
        o.f(list, "getInterceptors(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            } else if (((i) it.next()).b(context, str3, intent, 0, null)) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        String str4 = "com.tencent.mm.plugin." + str;
        if (str2.startsWith(".")) {
            str2 = str4 + str2;
        }
        intent.setClassName(a3.f181961b, str2);
        MMWizardActivity.P6(context, intent, intent2);
    }

    public static void D(Intent intent) {
        f0.f(intent, "mm", true, e("mm"));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean E(android.net.Uri r8) {
        /*
            r0 = 0
            if (r8 == 0) goto L40
            java.lang.String r8 = r8.getHost()
            java.lang.String[] r1 = oq4.l.f321459c
            int r2 = r1.length
            r3 = r0
        Lb:
            if (r3 >= r2) goto L40
            r4 = r1[r3]
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            r6 = 1
            if (r5 != 0) goto L39
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r5 == 0) goto L1d
            goto L39
        L1d:
            boolean r5 = r8.equals(r4)
            if (r5 != 0) goto L37
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "."
            r5.<init>(r7)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            boolean r4 = r8.endsWith(r4)
            if (r4 == 0) goto L39
        L37:
            r4 = r6
            goto L3a
        L39:
            r4 = r0
        L3a:
            if (r4 == 0) goto L3d
            return r6
        L3d:
            int r3 = r3 + 1
            goto Lb
        L40:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oq4.l.E(android.net.Uri):boolean");
    }

    public static void a(Context context, String str, Intent intent) {
        if (intent != null) {
            if (f321460d.contains(str)) {
                intent.putExtra("animation_pop_in", true);
            }
            tw4.f.a(context, intent);
        }
    }

    public static String b(Intent intent, Uri uri, String str) {
        String queryParameter = uri.getQueryParameter("not_in_game_luggage");
        int intExtra = intent.getIntExtra("KHalfScreenHeight", 0);
        float floatExtra = intent.getFloatExtra("KHalfScreenHeightPercent", 0.0f);
        boolean z16 = x8.f182599a;
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (!queryParameter.equals("1")) {
            if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.game_luggage, true)) {
                return (intExtra > 0 || floatExtra > 0.0f) ? t3.a() ? "com.tencent.mm.plugin.game.luggage.MMLuggageGameHalfWebViewUI" : "com.tencent.mm.plugin.game.luggage.LuggageGameHalfWebViewUI" : t3.a() ? "com.tencent.mm.plugin.game.luggage.MMLuggageGameWebViewUI" : "com.tencent.mm.plugin.game.luggage.LuggageGameWebViewUI";
            }
        }
        return ".ui.tools.game.GameWebViewUI";
    }

    public static boolean c(Uri uri) {
        if (uri != null && uri.getHost() != null && uri.getHost().equals(w9.a(R.string.fxy))) {
            String queryParameter = uri.getQueryParameter("not_in_game_luggage");
            boolean z16 = x8.f182599a;
            if (queryParameter == null) {
                queryParameter = "";
            }
            if (!queryParameter.equals("1")) {
                if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.game_luggage, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String d(Context context, Intent intent, String str) {
        String strB;
        boolean z16;
        String str2;
        String str3 = str;
        if (!x8.K0(str) && (".ui.tools.WebViewUI".equals(str3) || "com.tencent.mm.plugin.webview.ui.tools.WebViewUI".equals(str3))) {
            int iStartPerformance = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcBizEnable(), WXHardCoderJNI.getInstance().getHcBizDelay(), WXHardCoderJNI.getInstance().getHcBizCPU(), WXHardCoderJNI.getInstance().getHcBizIO(), WXHardCoderJNI.getInstance().getHcBizThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcBizTimeout(), r0.CTRL_INDEX, WXHardCoderJNI.getInstance().getHcBizAction(), "MicroMsg.PluginHelper");
            try {
                String stringExtra = intent.getStringExtra("rawUrl");
                m2.j("MicroMsg.PluginHelper", "summer hardcoder biz startPerformance [%s][%s], url: %s", Integer.valueOf(r0.CTRL_INDEX), Integer.valueOf(iStartPerformance), stringExtra);
                if (!x8.K0(stringExtra)) {
                    Uri uri = Uri.parse(stringExtra);
                    if (intent.getLongExtra("start_activity_time", 0L) == 0) {
                        intent.putExtra("start_activity_time", System.currentTimeMillis());
                    }
                    if (intent.getLongExtra("startTime", 0L) == 0) {
                        intent.putExtra("startTime", System.currentTimeMillis());
                    }
                    if (uri.getHost() != null && uri.getHost().equals("mp.weixin.qq.com") && !i9.SessionOa.k(context, null)) {
                        m2.j("MicroMsg.PluginHelper", "Block mp url %s", stringExtra);
                        return null;
                    }
                    if (uri.getHost() == null || !uri.getHost().equals(w9.a(R.string.fxy))) {
                        strB = ".ui.tools.WebViewUI";
                        z16 = false;
                    } else {
                        strB = b(intent, uri, str3);
                        z16 = true;
                    }
                    if (z16 || !t3.b()) {
                        str2 = strB;
                    } else {
                        str2 = ".ui.tools.MMWebViewUI";
                        if (!E(uri) && z2.q(stringExtra)) {
                            str2 = ".ui.tools.WebViewUI";
                        }
                    }
                    try {
                        String string = UUID.randomUUID().toString();
                        intent.putExtra("key_jsapi_pay_uuid", string);
                        m2.j("MicroMsg.PluginHelper", "open WebViewUI set uuid:%s ret:%s", string, Boolean.valueOf(r4.G().A("key_jsapi_pay_uuid", string)));
                        str3 = str2;
                    } catch (Exception e16) {
                        e = e16;
                        str3 = str2;
                        m2.e("MicroMsg.PluginHelper", "parse url failed :" + e.getMessage(), null);
                        return str3;
                    }
                }
            } catch (Exception e17) {
                e = e17;
            }
        } else {
            if (t3.b()) {
                if (!x8.K0(str) && str3.endsWith(".ui.TmplWebViewToolUI")) {
                    return ".ui.timeline.preload.ui.TmplWebViewMMUI";
                }
            }
            if ((x8.K0(str) ? false : str3.endsWith("ui.tools.CustomSchemeEntryWebViewUI")) && t3.b()) {
                return ".ui.tools.CustomSchemeEntryMMWebViewUI";
            }
        }
        return str3;
    }

    public static Intent e(String str) {
        Class cls;
        str.getClass();
        switch (str) {
            case "support":
                cls = ProcessService$SupportProcessService.class;
                break;
            case "dexopt":
                cls = ProcessService$DexOptProcessService.class;
                break;
            case "mm":
                cls = ProcessService$MMProcessService.class;
                break;
            case "lite":
                cls = ProcessService$LiteProcessService.class;
                break;
            case "push":
                cls = ProcessService$PushProcessServicer.class;
                break;
            case "tools":
                cls = ProcessService$ToolsProcessService.class;
                break;
            case "sandbox":
                cls = ProcessService$SandBoxProcessService.class;
                break;
            case "exdevice":
                cls = ProcessService$ExDeviceProcessService.class;
                break;
            default:
                cls = null;
                break;
        }
        Intent intent = new Intent(a3.f181960a, (Class<?>) cls);
        h0.b("MicroMsg.PluginHelper", intent);
        return intent;
    }

    public static boolean f() {
        return (a3.q() && j1.a()) || m.i() != 0;
    }

    public static synchronized boolean g(String str) {
        return true;
    }

    public static void h(Context context, String str, String str2) {
        k(context, str, str2, null, true);
    }

    public static void i(Context context, String str, String str2, Intent intent) {
        j(context, str, str2, intent, null);
    }

    public static void j(Context context, String str, String str2, Intent intent, Bundle bundle) {
        if (!eo.h.a(21)) {
            try {
                if (context.getSharedPreferences(a3.e(), 0).getBoolean("settings_multi_webview", false) && ".ui.tools.WebViewUI".endsWith(str2)) {
                    m2.j("MicroMsg.PluginHelper", "start multi webview!!!!!!!!!", null);
                    intent.addFlags(134217728);
                    intent.addFlags(524288);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.PluginHelper", "%s", e16.getMessage());
            }
        }
        l(context, str, str2, intent, true, bundle);
    }

    public static void k(Context context, String str, String str2, Intent intent, boolean z16) throws ClassNotFoundException {
        l(context, str, str2, intent, true, null);
    }

    public static void l(Context context, String str, String str2, Intent intent, boolean z16, Bundle bundle) throws ClassNotFoundException {
        int i16;
        boolean z17;
        Intent intent2;
        m2.j("MicroMsg.PluginHelper", "start activity, need try load plugin[%B], entry:%s", Boolean.valueOf(z16), str2);
        if (context == null) {
            m2.e("MicroMsg.PluginHelper", "start activity error, context is null", null);
            return;
        }
        String str3 = str + str2;
        List list = f321457a;
        o.f(list, "getInterceptors(...)");
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (true) {
            if (!it.hasNext()) {
                i16 = 1;
                z17 = false;
                break;
            }
            String str4 = str3;
            String str5 = str3;
            i16 = 1;
            if (((i) it.next()).b(context, str4, intent, 0, null)) {
                z17 = true;
                break;
            }
            str3 = str5;
        }
        if (z17) {
            return;
        }
        if (intent != null && !x8.K0(intent.getStringExtra("rawUrl"))) {
            intent.putExtra("startTime", System.currentTimeMillis());
        }
        String strD = d(context, intent, str2);
        if (strD == null) {
            return;
        }
        if (intent == null) {
            try {
                intent2 = new Intent();
            } catch (ClassNotFoundException e16) {
                m2.e("MicroMsg.PluginHelper", "Class Not Found when startActivity %s", e16);
                return;
            }
        } else {
            intent2 = intent;
        }
        String str6 = "com.tencent.mm.plugin." + str;
        if (strD.startsWith(".")) {
            strD = str6 + strD;
        }
        intent2.setClassName(a3.f181961b, strD);
        Class.forName(strD, false, context.getClassLoader());
        if (context instanceof Activity) {
            m2.j("MicroMsg.PluginHelper", "Activity startActivity: %s", strD);
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundle);
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginstub/PluginHelper", "startActivity", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;ZLandroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
            context.startActivity((Intent) arrayList.get(0), (Bundle) arrayList.get(i16));
            ie0.a.f(context, "com/tencent/mm/pluginstub/PluginHelper", "startActivity", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;ZLandroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
            return;
        }
        intent2.addFlags(268435456);
        if (MMFragmentActivity.isVASActivity(intent2)) {
            m2.j("MicroMsg.PluginHelper", "VASActivity startActivity: %s", strD);
            try {
                o0.d(context, intent2, bundle);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        m2.j("MicroMsg.PluginHelper", "context startActivity: %s", strD);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(bundle);
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/pluginstub/PluginHelper", "startActivity", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;ZLandroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        context.startActivity((Intent) arrayList2.get(0), (Bundle) arrayList2.get(i16));
        ie0.a.f(context, "com/tencent/mm/pluginstub/PluginHelper", "startActivity", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;ZLandroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
    }

    public static void m(Context context, String str, String str2, int i16) {
        o(context, str, str2, null, i16, true);
    }

    public static void n(Context context, String str, String str2, Intent intent, int i16) {
        o(context, str, str2, intent, i16, true);
    }

    public static void o(Context context, String str, String str2, Intent intent, int i16, boolean z16) {
        boolean z17;
        String str3;
        if (context == null) {
            m2.e("MicroMsg.PluginHelper", "start activity error, context is null", null);
            return;
        }
        String str4 = str + str2;
        List list = f321457a;
        o.f(list, "getInterceptors(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z17 = false;
                break;
            } else if (((i) it.next()).b(context, str4, intent, i16, null)) {
                z17 = true;
                break;
            }
        }
        if (z17) {
            return;
        }
        if (intent != null && !x8.K0(intent.getStringExtra("rawUrl"))) {
            intent.putExtra("startTime", System.currentTimeMillis());
        }
        String strD = d(context, intent, str2);
        if (strD == null) {
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        String str5 = "com.tencent.mm.plugin." + str;
        if (strD.startsWith(".")) {
            str3 = str5 + strD;
        } else {
            str3 = strD;
        }
        intent.setClassName(a3.f181961b, str3);
        if (!(context instanceof Activity)) {
            m2.f("MicroMsg.PluginHelper", "context not activity, skipped", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k((Activity) context, arrayList.toArray(), "com/tencent/mm/pluginstub/PluginHelper", "startActivityForResult", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;IZ)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        a(context, strD, intent);
    }

    public static void p(Fragment fragment, String str, String str2, Intent intent, int i16) {
        boolean z16;
        String str3;
        Context context = fragment.getContext();
        String str4 = str + str2;
        List list = f321457a;
        o.f(list, "getInterceptors(...)");
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            } else if (((i) it.next()).b(context, str4, intent, i16, null)) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            return;
        }
        Intent intent2 = intent == null ? new Intent() : intent;
        String str5 = "com.tencent.mm.plugin." + str;
        if (str2.startsWith(".")) {
            str3 = str5 + str2;
        } else {
            str3 = str2;
        }
        intent2.setClassName(a3.f181961b, str3);
        fragment.startActivityForResult(intent2, i16);
        a(fragment.getActivity(), str2, intent);
    }

    public static void q(h hVar, Intent intent, int i16, g gVar) {
        s(hVar, "", "", intent, i16, false, gVar);
    }

    public static void r(h hVar, String str, String str2, Intent intent, int i16, g gVar) {
        s(hVar, str, str2, intent, i16, true, gVar);
    }

    public static void s(h hVar, String str, String str2, Intent intent, int i16, boolean z16, g gVar) {
        boolean z17;
        String str3;
        com.tencent.mm.ui.chatting.manager.k kVar = (com.tencent.mm.ui.chatting.manager.k) hVar;
        nx4.c cVar = (nx4.c) kVar.f189741a.get();
        FragmentActivity activity = (cVar != null ? cVar.f315264l : null).getActivity();
        String str4 = str + str2;
        com.tencent.mm.pluginsdk.ui.m mVar = new com.tencent.mm.pluginsdk.ui.m(kVar, gVar);
        List list = f321457a;
        o.f(list, "getInterceptors(...)");
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (true) {
            if (!it.hasNext()) {
                z17 = false;
                break;
            } else if (((i) it.next()).b(activity, str4, intent, i16, mVar)) {
                z17 = true;
                break;
            }
        }
        if (z17) {
            return;
        }
        Intent intent2 = intent == null ? new Intent() : intent;
        if (!x8.K0(str2) && !x8.K0(str)) {
            String str5 = "com.tencent.mm.plugin." + str;
            if (str2.startsWith(".")) {
                str3 = str5 + str2;
            } else {
                str3 = str2;
            }
            intent2.setClassName(a3.f181961b, str3);
        }
        kVar.a(intent2, i16, gVar);
        nx4.c cVar2 = (nx4.c) kVar.f189741a.get();
        a((cVar2 != null ? cVar2.f315264l : null).getActivity(), str2, intent);
    }

    public static void t(Context context, String str, Intent intent) {
        u(context, str, intent, null);
    }

    public static void u(Context context, String str, Intent intent, Bundle bundle) {
        boolean z16;
        Intent intent2 = intent == null ? new Intent() : intent;
        if (str.startsWith(".")) {
            str = "com.tencent.mm".concat(str);
        }
        intent2.setClassName(a3.f181961b, str);
        List list = f321457a;
        o.f(list, "getInterceptors(...)");
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            } else if (((i) it.next()).b(context, str, intent, 0, null)) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            return;
        }
        if (context instanceof Activity) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundle);
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginstub/PluginHelper", "startAppActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
            context.startActivity((Intent) arrayList.get(0), (Bundle) arrayList.get(1));
            ie0.a.f(context, "com/tencent/mm/pluginstub/PluginHelper", "startAppActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
            return;
        }
        intent2.addFlags(268435456);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(bundle);
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/pluginstub/PluginHelper", "startAppActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        context.startActivity((Intent) arrayList2.get(0), (Bundle) arrayList2.get(1));
        ie0.a.f(context, "com/tencent/mm/pluginstub/PluginHelper", "startAppActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
    }

    public static void v(Context context, String str, Intent intent, int i16) {
        boolean z16;
        Intent intent2 = intent == null ? new Intent() : intent;
        String strConcat = str.startsWith(".") ? "com.tencent.mm".concat(str) : str;
        intent2.setClassName(a3.f181961b, strConcat);
        List list = f321457a;
        o.f(list, "getInterceptors(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            } else if (((i) it.next()).b(context, strConcat, intent, i16, null)) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            return;
        }
        if (!(context instanceof Activity)) {
            m2.f("MicroMsg.PluginHelper", "context not activity, skipped", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.k((Activity) context, arrayList.toArray(), "com/tencent/mm/pluginstub/PluginHelper", "startAppActivityForResult", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        a(context, str, intent);
    }

    public static void w(MMActivity mMActivity, String str, Intent intent, int i16, v9 v9Var) {
        boolean z16;
        Intent intent2 = intent == null ? new Intent() : intent;
        String strConcat = str.startsWith(".") ? "com.tencent.mm".concat(str) : str;
        n nVar = new n(v9Var);
        List list = f321457a;
        o.f(list, "getInterceptors(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            } else if (((i) it.next()).b(mMActivity, strConcat, intent, i16, nVar)) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            return;
        }
        intent2.setClassName(a3.f181961b, strConcat);
        mMActivity.mmStartActivityForResult(v9Var, intent, i16);
        a(mMActivity, str, intent);
    }

    public static void x(MMFragmentActivity mMFragmentActivity, String str, Intent intent, int i16, qc qcVar) {
        boolean z16;
        Intent intent2 = intent == null ? new Intent() : intent;
        String strConcat = str.startsWith(".") ? "com.tencent.mm".concat(str) : str;
        com.tencent.mm.pluginsdk.ui.o oVar = new com.tencent.mm.pluginsdk.ui.o(qcVar);
        List list = f321457a;
        o.f(list, "getInterceptors(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            } else if (((i) it.next()).b(mMFragmentActivity, strConcat, intent, i16, oVar)) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            return;
        }
        intent2.setClassName(a3.f181961b, strConcat);
        mMFragmentActivity.mmStartActivityForResult(qcVar, intent, i16);
        a(mMFragmentActivity, str, intent);
    }

    public static void y(Context context, Intent intent) {
        j(context, "webview", ".ui.tools.fts.MMFTSSOSHomeWebViewUI", intent, null);
    }

    public static void z(Context context, Intent intent, Bundle bundle) {
        j(context, "webview", ".ui.tools.fts.MMFTSSearchTabWebViewUI", intent, bundle);
    }
}
