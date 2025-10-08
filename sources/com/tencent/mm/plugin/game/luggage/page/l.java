package com.tencent.mm.plugin.game.luggage.page;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.luggage.y1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class l extends x0 {

    /* renamed from: c2, reason: collision with root package name */
    public final Map f131494c2;

    /* renamed from: d2, reason: collision with root package name */
    public final Map f131495d2;

    /* renamed from: e2, reason: collision with root package name */
    public k f131496e2;

    /* renamed from: f2, reason: collision with root package name */
    public FrameLayout f131497f2;

    /* renamed from: g2, reason: collision with root package name */
    public View f131498g2;

    /* renamed from: h2, reason: collision with root package name */
    public x0 f131499h2;

    /* renamed from: i2, reason: collision with root package name */
    public final String f131500i2;

    /* renamed from: j2, reason: collision with root package name */
    public Dialog f131501j2;

    /* renamed from: k2, reason: collision with root package name */
    public final MMActivity f131502k2;

    /* renamed from: l2, reason: collision with root package name */
    public j f131503l2;

    public l(zc.x xVar, zc.o0 o0Var, Bundle bundle) {
        super(xVar, o0Var, bundle);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f131494c2 = concurrentHashMap;
        this.f131495d2 = new ConcurrentHashMap();
        Context context = this.f443406d;
        if (context instanceof MMActivity) {
            this.f131502k2 = (MMActivity) context;
        }
        String string = bundle.getString("game_tab_key");
        if (!x8.K0(string)) {
            concurrentHashMap.put(string, this);
        }
        this.f131499h2 = this;
        this.O1 = this;
        c0(this, string);
        y1 y1Var = this.f172155t;
        if (y1Var != null) {
            y1Var.b();
        }
        this.f131500i2 = bundle.getString("game_pre_inject_data");
        this.f443453n.remove("game_pre_inject_data");
        if (this.f131501j2 == null) {
            androidx.appcompat.app.i0 i0Var = new androidx.appcompat.app.i0(this.f443406d, R.style.f49747hf);
            this.f131501j2 = i0Var;
            i0Var.setCanceledOnTouchOutside(true);
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, com.tencent.mm.plugin.webview.luggage.e0
    public void C(String str) {
        super.C(str);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, com.tencent.mm.plugin.webview.luggage.e0
    public void D(int i16, String str, String str2) throws JSONException {
        super.D(i16, str, str2);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0
    public String O() {
        return this.f131500i2;
    }

    public void W(String str) {
        x0 x0Var;
        View view;
        if (x8.K0(str) || (x0Var = (x0) ((ConcurrentHashMap) this.f131494c2).get(str)) == null) {
            return;
        }
        m2.j("MicroMsg.GameTabWebPage", "switch to tab: %s", str);
        if (x0Var != this || (view = this.f131498g2) == null) {
            x0Var.f443450h.bringToFront();
            x0Var.g();
            x0 x0Var2 = this.f131499h2;
            if (x0Var2 != x0Var) {
                x0Var2.d();
            }
        } else {
            view.bringToFront();
        }
        this.f131499h2 = x0Var;
    }

    public final void X(String str, int i16) {
        Map map = this.f131495d2;
        Integer num = (Integer) map.get(str);
        if (num == null) {
            map.put(str, Integer.valueOf(i16));
        } else {
            map.put(str, Integer.valueOf(i16 | num.intValue()));
        }
        if (x8.K0(str) || !map.containsKey(str)) {
            return;
        }
        Map map2 = this.f131494c2;
        if (map2.containsKey(str) && ((Integer) map.get(str)).intValue() == 3) {
            map.put(str, 4);
            ((x0) map2.get(str)).o("javascript:(function(){ window.__gameTabFirstShow__= 1; })()", null);
            m2.j("MicroMsg.GameTabWebPage", "injectTabFirstShow, tabKey:%s", str);
        }
    }

    public void Y() {
        m2.j("MicroMsg.GameTabWebPage", "computeFcp()", null);
        for (x0 x0Var : ((ConcurrentHashMap) this.f131494c2).values()) {
            if (x0Var != null) {
                x0Var.M(null);
            }
        }
    }

    public final String Z(x0 x0Var) {
        if (x0Var == null) {
            return "";
        }
        for (Map.Entry entry : this.f131494c2.entrySet()) {
            if (x0Var == entry.getValue()) {
                return (String) entry.getKey();
            }
        }
        return "";
    }

    @Override // zc.u0, zc.k
    public void a() {
        super.a();
        Map map = this.f131494c2;
        for (x0 x0Var : map.values()) {
            if (x0Var != null && x0Var != this) {
                x0Var.a();
            }
        }
        map.clear();
    }

    public void a0(String str, String str2, boolean z16) {
        if (x8.K0(str) || x8.K0(str2)) {
            return;
        }
        Map map = this.f131494c2;
        if (((ConcurrentHashMap) map).containsKey(str) || this.f131497f2 == null) {
            return;
        }
        m2.j("MicroMsg.GameTabWebPage", "insertTabHomeWeb, tabKey:%s, url:%s", str, str2);
        Bundle bundle = new Bundle();
        bundle.putAll(this.f443453n);
        bundle.putString("rawUrl", str2);
        x0 x0Var = new x0(this.f443408f, null, bundle);
        y1 y1Var = x0Var.f172155t;
        if (y1Var != null) {
            y1Var.b();
        }
        x0Var.O1 = this;
        x0Var.P1 = z16;
        MMActivity mMActivity = this.f131502k2;
        if (mMActivity != null && mMActivity.isPaused() && z16) {
            x0Var.R1 = true;
            m2.j("MicroMsg.GameTabWebPage", "mockFetchFcp, url:%s", str2);
        }
        c0(x0Var, str);
        this.f131497f2.addView(x0Var.f443450h, 0, new FrameLayout.LayoutParams(-1, -1));
        x0Var.b(str2, bundle);
        ((ConcurrentHashMap) map).put(str, x0Var);
    }

    public void b0() {
    }

    public void c0(x0 x0Var, String str) {
        if (x0Var == null || x8.K0(str)) {
            return;
        }
        x0Var.Z1 = new i(this, str, x0Var);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, zc.k
    public void d() {
        x0 x0Var = this.f131499h2;
        if (x0Var == null) {
            return;
        }
        if (!(x0Var instanceof l)) {
            m2.j("MicroMsg.GameTabWebPage", "onBackground, url:%s", x0Var.s());
            this.f131499h2.e();
            x0 x0Var2 = this.f131499h2;
            if (x0Var2.f172160w.isShown()) {
                x0Var2.J(false);
                return;
            }
            return;
        }
        m2.j("MicroMsg.GameTabWebPage", "GameTabWebPage onBackground, url:%s", x0Var.s());
        x0 x0Var3 = this.f131499h2;
        if (x0Var3 == this) {
            super.d();
        } else {
            x0Var3.d();
        }
        if (this.f172160w.isShown()) {
            J(false);
        }
    }

    public void d0(String str) {
        if (this.f131496e2 != null) {
            if (!TextUtils.equals(str, "chat")) {
                this.f131496e2.g(str);
            } else if (this.f131496e2.h() == 1) {
                b0();
            } else {
                this.f131496e2.g(str);
            }
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, zc.k
    public void f() throws JSONException {
        m2.j("MicroMsg.GameTabWebPage", "onDestroy", null);
        Dialog dialog = this.f131501j2;
        if (dialog != null) {
            dialog.dismiss();
            this.f131501j2 = null;
        }
        super.f();
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, zc.k
    public void g() {
        x0 x0Var = this.f131499h2;
        if (x0Var == null) {
            return;
        }
        X(Z(x0Var), 1);
        x0 x0Var2 = this.f131499h2;
        if (x0Var2 instanceof l) {
            m2.j("MicroMsg.GameTabWebPage", "GameTabWebPage onForeground, url:%s", x0Var2.s());
            x0 x0Var3 = this.f131499h2;
            if (x0Var3 == this) {
                super.g();
            } else {
                x0Var3.g();
            }
        } else {
            m2.j("MicroMsg.GameTabWebPage", "onForeground, url:%s", x0Var2.s());
            this.f131499h2.h();
        }
        Dialog dialog = this.f131501j2;
        if (dialog != null) {
            dialog.show();
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        g gVar = new g(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(gVar, 50L, false);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, com.tencent.mm.plugin.webview.luggage.e0, zc.u0
    public View k() {
        View viewK = super.k();
        this.f131498g2 = viewK;
        FrameLayout frameLayout = new FrameLayout(this.f443406d);
        this.f131497f2 = frameLayout;
        frameLayout.addView(viewK, new FrameLayout.LayoutParams(-1, -1));
        return this.f131497f2;
    }
}
