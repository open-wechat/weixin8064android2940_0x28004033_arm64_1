package com.tencent.mm.plugin.appbrand.utils;

import com.tencent.mm.sdk.platformtools.x8;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;

/* loaded from: classes8.dex */
public abstract class d3 {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedList f85169a = new LinkedList();

    public static void a(String str, b3 b3Var, String str2, long j16) {
        if (str2 == null || !str2.contains("11111")) {
            if (b3Var != null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsValidationInjector", "hy: file %s inject failed!", str);
                b3Var.b(str2);
                return;
            }
            return;
        }
        if (b3Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsValidationInjector", "hy: file %s inject success! cost:%d", str, Long.valueOf(System.currentTimeMillis() - j16));
            b3Var.onSuccess(str2);
        }
    }

    public static void b(com.tencent.mm.plugin.appbrand.jsruntime.t tVar, URL url, String str, b3 b3Var) {
        boolean z16;
        if (x8.K0(str)) {
            if (b3Var != null) {
                b3Var.b("isNullOrNil script");
                return;
            }
            return;
        }
        if (tVar == null) {
            if (b3Var != null) {
                b3Var.b("wv is null");
                return;
            }
            return;
        }
        LinkedList linkedList = f85169a;
        synchronized (linkedList) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = true;
                    break;
                } else if (str.startsWith((String) it.next())) {
                    z16 = false;
                    break;
                }
            }
        }
        if (z16) {
            str = str + String.format(Locale.ENGLISH, "\n;(function(){return %d;})();", 11111);
        }
        x2 x2Var = new x2(b3Var);
        if (url == null) {
            tVar.evaluateJavascript(str, x2Var);
        } else {
            tVar.W(url, str, x2Var);
        }
    }
}
