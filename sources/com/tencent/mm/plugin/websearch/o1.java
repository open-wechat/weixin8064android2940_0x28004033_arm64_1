package com.tencent.mm.plugin.websearch;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class o1 {

    /* renamed from: a */
    public static int f171581a;

    public static int a(int i16) {
        return f(i16).b();
    }

    public static String b() {
        return w4.y(a3.f181960a) ? "wifi" : w4.q(a3.f181960a) ? "4g" : w4.p(a3.f181960a) ? "3g" : w4.o(a3.f181960a) ? "2g" : !w4.s(a3.f181960a) ? "fail" : "";
    }

    public static boolean c(Map map, String str, boolean z16) {
        String strE = e(map, str);
        if (x8.K0(strE)) {
            return z16;
        }
        try {
            if ("1".equals(strE)) {
                return true;
            }
            if ("0".equals(strE)) {
                return false;
            }
            return Boolean.valueOf(strE).booleanValue();
        } catch (Exception unused) {
            return z16;
        }
    }

    public static int d(Map map, String str, int i16) {
        String strE = e(map, str);
        if (x8.K0(strE)) {
            return i16;
        }
        try {
            return Integer.valueOf(strE).intValue();
        } catch (Exception unused) {
            return i16;
        }
    }

    public static String e(Map map, String str) {
        return (!map.containsKey(str) || map.get(str) == null) ? "" : map.get(str).toString();
    }

    public static ni4.c f(int i16) {
        oh5.g gVar = ni4.f.f311614a;
        return (ni4.c) ((HashMap) ((oh5.n) ni4.f.f311614a).getValue()).get(Integer.valueOf(i16));
    }

    public static boolean g(int i16) {
        m2.j("MicroMsg.WebSearch.WebSearchApiLogic", "isFTSH5TemplateAvail exportType:%d, use search default.", Integer.valueOf(i16));
        return ((ni4.b) f(i16)).b() > 1;
    }

    public static void h(Context context, String str, Intent intent) {
        if (intent == null) {
            try {
                intent = new Intent();
            } catch (Exception e16) {
                m2.e("MicroMsg.WebSearch.WebSearchApiLogic", "Class Not Found when startActivity %s", e16);
                return;
            }
        }
        if (str.startsWith(".")) {
            str = "com.tencent.mm.plugin.topstory".concat(str);
        }
        intent.setClassName(a3.f181961b, str);
        Class.forName(str, false, context.getClassLoader());
        if (context instanceof Activity) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/websearch/WebSearchApiLogic", "startTopStoryActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/websearch/WebSearchApiLogic", "startTopStoryActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        intent.addFlags(268435456);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/websearch/WebSearchApiLogic", "startTopStoryActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/websearch/WebSearchApiLogic", "startTopStoryActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void i(Context context, String str, Intent intent, int i16) throws ClassNotFoundException {
        if (intent == null) {
            try {
                intent = new Intent();
            } catch (Exception e16) {
                m2.e("MicroMsg.WebSearch.WebSearchApiLogic", "Class Not Found when startActivity %s", e16);
                return;
            }
        }
        if (str.startsWith(".")) {
            str = "com.tencent.mm.plugin.topstory".concat(str);
        }
        intent.setClassName(a3.f181961b, str);
        Class.forName(str, false, context.getClassLoader());
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/websearch/WebSearchApiLogic", "startTopStoryActivityForResult", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
    }

    public static String j(Map map) {
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry entry : map.entrySet()) {
            stringBuffer.append((String) entry.getKey());
            stringBuffer.append("=");
            if (entry.getValue() != null) {
                stringBuffer.append(entry.getValue().toString());
            }
            stringBuffer.append("&");
        }
        return stringBuffer.substring(0, stringBuffer.length() - 1).toString();
    }
}
