package com.tencent.mm.plugin.appbrand.jsruntime;

import android.util.Log;
import android.webkit.ValueCallback;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.xweb.z2;

/* loaded from: classes8.dex */
public abstract class m1 {

    /* renamed from: a, reason: collision with root package name */
    public static Boolean f79095a;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f79096b;

    public static void a(t tVar, final int i16, final String str) {
        m2.j("Luggage.NativeTransLogic", "initNativeTransComponentId componentId: %d appId:%s , stack: %s", Integer.valueOf(i16), str, Log.getStackTraceString(new Throwable()));
        tVar.evaluateJavascript("if (typeof ntrans !== 'undefined') { ntrans.id = " + i16 + "; };(function(){ return typeof ntrans })();", new ValueCallback() { // from class: com.tencent.mm.plugin.appbrand.jsruntime.m1$$a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                m2.j("Luggage.NativeTransLogic", "initNativeTransComponentId componentId:%d, appId:%s, typeof ntrans:%s", Integer.valueOf(i16), str, (String) obj);
            }
        });
    }

    public static void b(t tVar, final int i16, final int i17, final String str) {
        m2.j("Luggage.NativeTransLogic", "initNativeTransServiceId serviceId:%d, componentId:%d, appId:%s, stack:%s", Integer.valueOf(i16), Integer.valueOf(i17), str, Log.getStackTraceString(new Throwable()));
        tVar.evaluateJavascript("if (typeof ntrans !== 'undefined') { ntrans.serviceId = " + i16 + "; };(function(){ return typeof ntrans})();", new ValueCallback() { // from class: com.tencent.mm.plugin.appbrand.jsruntime.m1$$c
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                m2.j("Luggage.NativeTransLogic", "initNativeTransServiceId, serviceId:%d, componentId:%d, appId:%s, typeof ntrans:%s", Integer.valueOf(i16), Integer.valueOf(i17), str, (String) obj);
            }
        });
    }

    public static boolean c(com.tencent.mm.plugin.appbrand.y yVar) {
        if (f79096b == null) {
            f79096b = Boolean.valueOf(Boolean.parseBoolean(yVar.z().Uc("nativeTrans")));
        }
        return f79096b.booleanValue();
    }

    public static synchronized boolean d(t8 t8Var) {
        if (t8Var == null) {
            n1.f79107a.a(1355L, 6L);
            m2.j("Luggage.NativeTransLogic", "isServiceOpen component null", null);
            return false;
        }
        boolean zC = c(t8Var);
        if (zC) {
            n1.f79107a.a(1355L, 4L);
        } else if (!zC) {
            n1.f79107a.a(1355L, 5L);
        }
        m2.j("Luggage.NativeTransLogic", "isServiceOpen isExprOpen:%b isLibMatch:%b", Boolean.TRUE, Boolean.valueOf(zC));
        return zC;
    }

    public static synchronized boolean e(p5 p5Var) {
        boolean z16;
        if (f79095a == null) {
            f79095a = Boolean.valueOf(z2.k(TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION));
        }
        boolean zBooleanValue = Boolean.valueOf(f79095a.booleanValue()).booleanValue();
        boolean zC = c(p5Var);
        if (zBooleanValue && zC) {
            n1.f79107a.a(1355L, 0L);
        } else if (!zBooleanValue) {
            n1.f79107a.a(1355L, 1L);
        } else if (!zC) {
            n1.f79107a.a(1355L, 2L);
        } else if (!zC && !zBooleanValue) {
            n1.f79107a.a(1355L, 3L);
        }
        z16 = false;
        m2.j("Luggage.NativeTransLogic", "isWebViewOpen exprOpen:%b webviewMatch:%b libMatch:%b", Boolean.TRUE, Boolean.valueOf(zBooleanValue), Boolean.valueOf(zC));
        if (zBooleanValue && zC) {
            z16 = true;
        }
        return z16;
    }
}
