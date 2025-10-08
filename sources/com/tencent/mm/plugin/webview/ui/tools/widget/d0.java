package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.net.Uri;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class d0 implements yb0.f3 {

    /* renamed from: a, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f176985a;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f176989e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f176990f;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f176992h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.y0 f176993i;

    /* renamed from: j, reason: collision with root package name */
    public tw4.t4 f176994j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f176995k;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.u2 f176986b = new com.tencent.mm.sdk.platformtools.u2(12);

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f176987c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final vk4.m0 f176988d = new vk4.m0();

    /* renamed from: g, reason: collision with root package name */
    public HashMap f176991g = new HashMap();

    public d0() {
        HashMap map = new HashMap();
        this.f176992h = map;
        this.f176995k = new ArrayList();
        map.clear();
        map.put("menuItem:share:appMessage", 1);
        map.put("menuItem:share:timeline", 2);
        map.put("menuItem:copyUrl", 6);
    }

    public static final boolean a(d0 d0Var, JsapiPermissionWrapper jsapiPermissionWrapper, int i16) {
        d0Var.getClass();
        if (jsapiPermissionWrapper == null) {
            return false;
        }
        int iD = jsapiPermissionWrapper.d(i16);
        return iD == 1 || iD == 10;
    }

    public static final boolean b(d0 d0Var, JsapiPermissionWrapper jsapiPermissionWrapper, int i16) {
        d0Var.getClass();
        return jsapiPermissionWrapper != null && jsapiPermissionWrapper.d(i16) == 10;
    }

    public final boolean c(int i16) {
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f176991g.get(e().f171880a.getUrl());
        return sparseBooleanArray == null || !sparseBooleanArray.get(i16, false);
    }

    public final Context d() {
        WeakReference weakReference = this.f176989e;
        Context context = weakReference != null ? (Context) weakReference.get() : null;
        kotlin.jvm.internal.o.d(context);
        return context;
    }

    public final com.tencent.mm.plugin.webview.core.q0 e() {
        WeakReference weakReference = this.f176990f;
        com.tencent.mm.plugin.webview.core.q0 q0Var = weakReference != null ? (com.tencent.mm.plugin.webview.core.q0) weakReference.get() : null;
        kotlin.jvm.internal.o.d(q0Var);
        return q0Var;
    }

    public boolean f(JsapiPermissionWrapper jsapiPermissionWrapper, int i16, int i17) {
        return jsapiPermissionWrapper != null && jsapiPermissionWrapper.d(i16) == 1 && c(i17);
    }

    public final void g() {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f176985a;
        if (i1Var != null) {
            if (i1Var.i()) {
                com.tencent.mm.ui.widget.dialog.i1 i1Var2 = this.f176985a;
                kotlin.jvm.internal.o.d(i1Var2);
                i1Var2.t();
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var3 = this.f176985a;
            kotlin.jvm.internal.o.d(i1Var3);
            i1Var3.k();
            this.f176985a = null;
        }
        this.f176993i = null;
    }

    public final void h() {
        com.tencent.mm.ui.widget.dialog.i1 i1Var;
        Window windowD;
        View decorView;
        if (this.f176989e == null || this.f176990f == null) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = this.f176985a;
        if (!(i1Var2 != null && i1Var2.i())) {
            this.f176985a = new com.tencent.mm.ui.widget.dialog.i1(d(), 0, true);
        }
        this.f176988d.f384071d = System.currentTimeMillis();
        com.tencent.mm.ui.widget.dialog.i1 i1Var3 = this.f176985a;
        if (i1Var3 != null) {
            i1Var3.A = new v(this);
        }
        if (i1Var3 != null && (windowD = i1Var3.d()) != null && (decorView = windowD.getDecorView()) != null) {
            decorView.addOnAttachStateChangeListener(new w(this));
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var4 = this.f176985a;
        if (i1Var4 != null) {
            i1Var4.B = new x(this);
        }
        if (i1Var4 != null) {
            i1Var4.E = new y(this);
        }
        c0 c0Var = new c0(this);
        if (i1Var4 != null) {
            i1Var4.f198469q = c0Var;
        }
        if (i1Var4 != null) {
            i1Var4.f198475t = c0Var;
        }
        JsapiPermissionWrapper jsapiPermissionWrapperC = e().Q.c();
        kotlin.jvm.internal.o.f(jsapiPermissionWrapperC, "getJsPerm(...)");
        com.tencent.mm.ui.widget.dialog.i1 i1Var5 = this.f176985a;
        if (i1Var5 != null) {
            i1Var5.f198461i = new z(this, jsapiPermissionWrapperC);
        }
        if (i1Var5 != null) {
            i1Var5.f198463m = new a0(this, jsapiPermissionWrapperC);
        }
        if (i1Var5 != null) {
            i1Var5.f198453d = new b0(this);
        }
        String strA0 = e().a0();
        if (strA0 == null) {
            strA0 = e().i();
        }
        if (x8.K0(strA0)) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var6 = this.f176985a;
            if (i1Var6 != null) {
                i1Var6.q(" ", 1, 0);
            }
        } else {
            String host = Uri.parse(strA0).getHost();
            String string = d().getString(R.string.l6m, host);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            if (!x8.K0(host) && (i1Var = this.f176985a) != null) {
                i1Var.q(string, 1, 0);
            }
        }
        try {
            com.tencent.mm.ui.widget.dialog.i1 i1Var7 = this.f176985a;
            if (i1Var7 != null) {
                i1Var7.u();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.HalfScreenWebViewMenuHelper", "tryShow ex %s", e16.getMessage());
        }
        if (e().g0() != null) {
            e().g0().S("");
        }
    }
}
