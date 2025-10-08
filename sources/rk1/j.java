package rk1;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.webkit.ValueCallback;
import com.tencent.mm.plugin.appbrand.jsruntime.n;
import com.tencent.mm.plugin.appbrand.jsruntime.r;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.io.IOException;
import java.util.Arrays;
import jh4.m;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import oh5.f0;
import tq4.lf;
import vc.l;
import vk4.w;
import vn.w0;
import zc1.o0;

/* loaded from: classes6.dex */
public final class j implements zc.h {

    /* renamed from: d */
    public static final j f346739d = new j();

    /* renamed from: e */
    public static r f346740e = null;

    /* renamed from: f */
    public static l f346741f = null;

    /* renamed from: g */
    public static String f346742g = "";

    /* renamed from: h */
    public static String f346743h = "";

    public static final Object a(j jVar, Continuation continuation) throws IOException {
        jVar.getClass();
        Point pointB = nk.b(a3.f181960a);
        int iA = ((pointB.y - nk.a(a3.f181960a)) - nk.h(a3.f181960a)) - nk.c(a3.f181960a);
        float fG = is4.a.g(a3.f181960a);
        String strC = w4.c(a3.f181960a);
        String strE = zc1.h.e("game_jscore_system_info.js");
        o.d(strE);
        String strValueOf = String.valueOf(pointB.x);
        String strValueOf2 = String.valueOf(iA);
        String strValueOf3 = String.valueOf(pointB.x);
        String strValueOf4 = String.valueOf(pointB.y);
        String strValueOf5 = String.valueOf(fG);
        String str = Build.BRAND;
        String strM = w0.m();
        String str2 = String.format("0x%08X", Arrays.copyOf(new Object[]{new Integer(lf.f366626g)}, 1));
        o.f(str2, "format(...)");
        String str3 = String.format(strE, Arrays.copyOf(new Object[]{strValueOf, strValueOf2, strValueOf3, strValueOf4, strValueOf5, strC, str, strM, str2, "Android-" + Build.VERSION.SDK_INT, k2.f(a3.f181960a), Boolean.valueOf(oj.C())}, 12));
        o.f(str3, "format(...)");
        Object objB = jVar.b(str3, i.f346738d, continuation);
        return objB == uh5.a.f373049d ? objB : f0.f319900a;
    }

    @Override // vc.p
    public void addJavascriptInterface(Object obj, String str) {
        r rVar = f346740e;
        if (rVar != null) {
            ((n) rVar).addJavascriptInterface(obj, str);
        }
    }

    public final Object b(String str, di5.l lVar, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        r rVar = f346740e;
        if (rVar != null) {
            ((n) rVar).evaluateJavascript(str, new b(lVar, nVar));
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    @Override // zc.h
    public void destroy() {
        f346741f = null;
        r rVar = f346740e;
        if (rVar != null) {
            rVar.destroy();
        }
    }

    @Override // vc.p
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        r rVar = f346740e;
        if (rVar != null) {
            ((n) rVar).evaluateJavascript(str, valueCallback);
        }
    }

    @Override // vc.p
    public Context getContext() {
        return null;
    }

    @Override // vc.p
    public String getUserAgent() {
        Context context = a3.f181960a;
        String strA = w.f384093f.a();
        oh5.g gVar = m.f280087d;
        return o0.a(context, strA, (w) ((oh5.n) m.f280087d).getValue());
    }

    @Override // zc.h
    public void injectInitScript() {
    }
}
