package com.tencent.mm.plugin.webview.modeltools;

import android.content.Context;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.newjsapi.n4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.coroutines.Continuation;
import yb0.j3;

/* loaded from: classes6.dex */
public final class o0 implements j3 {

    /* renamed from: a */
    public final HashMap f173270a = new HashMap();

    /* renamed from: b */
    public final HashMap f173271b = new HashMap();

    /* renamed from: c */
    public final oh5.g f173272c = oh5.h.a(h0.f173205d);

    /* renamed from: d */
    public final oh5.g f173273d = oh5.h.a(i0.f173233d);

    public static final Object a(o0 o0Var, Context context, ArrayList arrayList, String str, Continuation continuation) {
        o0Var.getClass();
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        l0 l0Var = new l0(nVar);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        ((g70.f) jVar).getClass();
        pp4.u.k(context, 0, l0Var, strArr, "", "", str, null);
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public static final Object b(o0 o0Var, Context context, String str, Continuation continuation) {
        o0Var.getClass();
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        tw4.e1.J(context, false, "", str, context.getString(R.string.a4f), context.getString(R.string.a4j), new m0(nVar), new n0(nVar));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final void c(boolean z16, String str, String str2, GeolocationPermissions.Callback callback) {
        if (callback != null) {
            callback.invoke(str2, z16, false);
        }
        if (str == null) {
            return;
        }
        String strT = n4.f176254d.t(str);
        this.f173270a.put(strT, Boolean.valueOf(z16));
        e().C("##allow##".concat(strT), z16);
    }

    public final void d(PermissionRequest permissionRequest, String str, boolean z16, boolean z17) {
        if (z16) {
            permissionRequest.grant(permissionRequest.getResources());
        } else {
            permissionRequest.deny();
        }
        if (z17) {
            this.f173271b.put(f(permissionRequest, str), Boolean.valueOf(z16));
        }
    }

    public final r4 e() {
        return (r4) ((oh5.n) this.f173273d).getValue();
    }

    public final String f(PermissionRequest permissionRequest, String str) {
        String[] resources = permissionRequest.getResources();
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        String str2 = "";
        for (String str3 : resources) {
            if (!(str2 == null || wk5.n0.K(str2))) {
                str2 = str2 + '-';
            }
            str2 = str2 + str3;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str != null ? n4.f176254d.t(str) : null);
        sb6.append('-');
        sb6.append(str2);
        return sb6.toString();
    }

    public void g(Context context, String str, String str2, int i16, String str3, String str4, GeolocationPermissions.Callback callback) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.WebViewPermissionRequestHelper", "onGeolocationPermissionsShowPrompt, origin = %s", str4);
        if (str == null || wk5.n0.K(str)) {
            if (callback != null) {
                callback.invoke(str4, false, false);
            }
            m2.j("MicroMsg.WebViewPermissionRequestHelper", "onGeolocationPermissionsShowPrompt, url is null", null);
            return;
        }
        String strT = n4.f176254d.t(str);
        HashMap map = this.f173270a;
        if (map.containsKey(strT)) {
            Boolean bool = (Boolean) map.get(strT);
            if (bool == null) {
                bool = Boolean.TRUE;
            }
            boolean zBooleanValue = bool.booleanValue();
            m2.j("MicroMsg.WebViewPermissionRequestHelper", "onGeolocationPermissionsShowPrompt use cache, allow = " + zBooleanValue, null);
            if (callback != null) {
                callback.invoke(str4, zBooleanValue, false);
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jP = e().p(strT, 0L);
        long jAbs = Math.abs(jCurrentTimeMillis - jP);
        oh5.g gVar = this.f173272c;
        if (jAbs < ((Number) ((oh5.n) gVar).getValue()).intValue() * 3600000 && e().f("##allow##".concat(strT))) {
            boolean zI = e().i("##allow##".concat(strT), true);
            m2.j("MicroMsg.WebViewPermissionRequestHelper", "onGeolocationPermissionsShowPrompt less than " + ((Number) ((oh5.n) gVar).getValue()).intValue() + " hour(lastShowTime=" + jP + ", allow=" + zI + "), do not show alert.", null);
            if (zI) {
                c(zI, str, str4, callback);
                return;
            }
        }
        e().y(strT, jCurrentTimeMillis);
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new j0(context, this, str4, str, callback, str2, i16, str3, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(android.webkit.PermissionRequest r18, android.content.Context r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.modeltools.o0.h(android.webkit.PermissionRequest, android.content.Context, java.lang.String):void");
    }
}
