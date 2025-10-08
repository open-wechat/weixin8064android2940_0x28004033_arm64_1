package cw2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.vfs.w6;
import ht4.o0;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import ph5.c1;
import rd5.t0;
import rd5.u0;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public final class m0 extends bv4.w implements k {

    /* renamed from: d */
    public xu4.a0 f206541d;

    /* renamed from: e */
    public String f206542e;

    /* renamed from: f */
    public final oh5.g f206543f = oh5.h.a(l.f206535d);

    /* renamed from: g */
    public hw2.a0 f206544g;

    /* renamed from: h */
    public ow2.k f206545h;

    /* renamed from: i */
    public iw2.t f206546i;

    /* renamed from: m */
    public lw2.m f206547m;

    /* renamed from: n */
    public lw2.l f206548n;

    /* renamed from: o */
    public Boolean f206549o;

    /* renamed from: p */
    public final o0 f206550p;

    public m0() {
        oh5.h.a(a0.f206466d);
        this.f206550p = new l0(this);
    }

    public static /* synthetic */ void Ma(m0 m0Var, int i16, long j16, String str, String str2, String str3, Boolean bool, Integer num, Boolean bool2, int i17, Object obj) {
        m0Var.Ka(i16, j16, str, str2, str3, (i17 & 32) != 0 ? null : bool, (i17 & 64) != 0 ? null : num, (i17 & 128) != 0 ? null : bool2);
    }

    public static final void aa(m0 m0Var) {
        Boolean boolValueOf;
        synchronized (m0Var) {
            if (m0Var.f206549o == null) {
                Object objM = j1.u().d().m(y2.USERINFO_GAME_CHAT_UNREAD_MSG_STATE_BOOLEAN_SYNC, Boolean.FALSE);
                kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
                m0Var.f206549o = (Boolean) objM;
            }
            Boolean bool = m0Var.f206549o;
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                int iSa = ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).sa();
                if ((iSa > 0 && !zBooleanValue) || (iSa == 0 && zBooleanValue)) {
                    boolean z16 = iSa > 0;
                    m2.j("GameLife.PluginGameLife", "the state of game chat has changed, gameChatUnreadState:%b", Boolean.valueOf(z16));
                    com.tencent.mm.game.report.service.c cVar = com.tencent.mm.game.report.service.c.f64209a;
                    Bundle bundle = new Bundle();
                    bundle.putInt("cmd", 1);
                    bundle.putBoolean("has_unread_msg", z16);
                    cVar.a(bundle);
                    zBooleanValue = z16;
                }
                boolValueOf = Boolean.valueOf(zBooleanValue);
            } else {
                boolValueOf = null;
            }
            m0Var.f206549o = boolValueOf;
        }
    }

    public final xu4.a0 Ba() {
        xu4.a0 a0Var = this.f206541d;
        if (a0Var != null) {
            kotlin.jvm.internal.o.d(a0Var);
            return a0Var;
        }
        Fa();
        xu4.a0 a0Var2 = this.f206541d;
        kotlin.jvm.internal.o.d(a0Var2);
        return a0Var2;
    }

    public final ow2.k Ca() {
        j1.b().c();
        ow2.k kVar = this.f206545h;
        if (kVar == null) {
            kVar = new ow2.k(Ba());
        }
        this.f206545h = kVar;
        return kVar;
    }

    public final void Fa() {
        this.f206542e = j1.u().h() + "GameLife.db";
        xu4.a0 a0Var = this.f206541d;
        if (a0Var == null) {
            a0Var = new xu4.a0();
            String str = this.f206542e;
            if (str == null) {
                kotlin.jvm.internal.o.o("cacheDBPath");
                throw null;
            }
            if (!a0Var.x(str, c1.h(new oh5.l(684917266, p.f206562a), new oh5.l(-1596213930, q.f206563a), new oh5.l(-791091759, r.f206564a), new oh5.l(-1647188391, s.f206565a), new oh5.l(-214072634, t.f206566a)), true, true)) {
                m2.e("GameLife.PluginGameLife", "GameLife db init failed!", null);
            }
        }
        this.f206541d = a0Var;
    }

    public final void Ia(int i16, long j16, String str, String str2, String str3, String str4) {
        ma5.h.a().l(new b0(str, str2, str3, i16, j16, str4)).B();
    }

    public final void Ka(int i16, long j16, String str, String str2, String str3, Boolean bool, Integer num, Boolean bool2) {
        ma5.h.a().l(new c0(str2, str3, num, bool2, bool, i16, j16, str)).B();
    }

    public final void Na(Context context, String str, int i16, zc1.e0 e0Var, zc1.e0 e0Var2, j jVar, dw2.c0 c0Var) {
        o3 o3Var = new o3(context, 1, 2, false);
        o3Var.i(R.layout.bi4);
        View viewFindViewById = o3Var.f198538g.findViewById(R.id.gpt);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = o3Var.f198538g.findViewById(R.id.gpv);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        CheckBox checkBox = (CheckBox) viewFindViewById2;
        View viewFindViewById3 = o3Var.f198538g.findViewById(R.id.gpw);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        zc1.e0 e0Var3 = new zc1.e0();
        e0Var3.f443487a = Boolean.TRUE;
        checkBox.setOnCheckedChangeListener(new d0(e0Var3));
        if ((e0Var != null ? (Boolean) e0Var.f443487a : null) == null) {
            m2.e("GameLife.PluginGameLife", "showGameLifeDialog isBlackList null", null);
            return;
        }
        Object value = e0Var.f443487a;
        kotlin.jvm.internal.o.f(value, "value");
        if (((Boolean) value).booleanValue()) {
            if (i16 == 1) {
                textView.setText(R.string.fn1);
                if (e0Var2 != null) {
                    Object value2 = e0Var2.f443487a;
                    kotlin.jvm.internal.o.f(value2, "value");
                    if (((Boolean) value2).booleanValue()) {
                        textView2.setText(R.string.fn3);
                    } else {
                        checkBox.setVisibility(8);
                        textView2.setVisibility(8);
                    }
                }
            } else if (i16 == 2) {
                textView.setText(R.string.fn2);
                textView2.setVisibility(8);
                checkBox.setVisibility(8);
            }
            e0 e0Var4 = new e0(jVar, e0Var, o3Var, e0Var2, e0Var3, this, c0Var, i16);
            g0 g0Var = new g0(o3Var, e0Var2, e0Var3, str, this, c0Var, i16, e0Var, context, jVar);
            o3Var.D = e0Var4;
            o3Var.E = g0Var;
            o3Var.m(context.getResources().getString(R.string.sg), context.getResources().getString(R.string.fmz));
            o3Var.q(context.getResources().getString(R.string.fn0));
            o3Var.A();
            ow2.e eVar = (ow2.e) c0Var;
            Ma(this, 7, 1L, eVar.D0(), eVar.y0(), eVar.E0(), null, null, null, 224, null);
            return;
        }
        if (i16 == 1) {
            textView.setText(R.string.fmv);
            if (e0Var2 != null) {
                Object value3 = e0Var2.f443487a;
                kotlin.jvm.internal.o.f(value3, "value");
                if (((Boolean) value3).booleanValue()) {
                    textView2.setText(R.string.fmx);
                } else {
                    checkBox.setVisibility(8);
                    textView2.setVisibility(8);
                }
            }
        } else if (i16 == 2) {
            textView.setText(R.string.fmw);
            checkBox.setVisibility(8);
        }
        h0 h0Var = new h0(o3Var, jVar, e0Var, e0Var2, e0Var3, this, c0Var, i16);
        j0 j0Var = new j0(o3Var, e0Var2, e0Var3, str, this, c0Var, i16, e0Var, context, jVar);
        o3Var.D = h0Var;
        o3Var.E = j0Var;
        o3Var.u(context.getResources().getColor(R.color.a0c));
        o3Var.o(2);
        o3Var.m(context.getResources().getString(R.string.sg), context.getResources().getString(R.string.fmy));
        o3Var.q(context.getResources().getString(R.string.fmu));
        o3Var.A();
        ow2.e eVar2 = (ow2.e) c0Var;
        Ma(this, 6, 1L, eVar2.D0(), eVar2.y0(), eVar2.E0(), null, null, null, 224, null);
    }

    public final void Pa() {
        m0 m0Var = (m0) bv4.n0.c(m0.class);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        m0Var.fa(context, "U1_BgAAHED13WDGBipLzICG_mkIR7gtkryaxyn7Ed4@gamelife", "U1_BgAAHED13WDGBipLsjCl-jj_DtzKiu7ntwVX5oE@gamelife", 0, null, null);
    }

    public final void da() {
        j1.b().c();
        Ba();
        String str = this.f206542e;
        if (str == null) {
            kotlin.jvm.internal.o.o("cacheDBPath");
            throw null;
        }
        w6.h(str);
        xu4.a0 a0Var = this.f206541d;
        if (a0Var != null) {
            a0Var.o();
        }
        this.f206541d = null;
        this.f206544g = null;
        this.f206545h = null;
        this.f206546i = null;
        this.f206548n = null;
        this.f206547m = null;
        Fa();
    }

    public void fa(Context context, String selfUsername, String talker, int i16, com.tencent.mm.protobuf.g gVar, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(selfUsername, "selfUsername");
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        u0 u0Var = t0.f344539d;
        x xVar = new x(h0Var, context);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        de5.c cVarZ = t0Var.z(xVar, 1000L, false);
        ((mw2.e) ((dw2.b0) bv4.n0.c(dw2.b0.class))).aa();
        v vVar = new v(cVarZ, h0Var, str, selfUsername, context);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        LinkedList linkedList = new LinkedList();
        o oVar = new o(atomicInteger, linkedList, vVar);
        dw2.e0 e0Var = (dw2.e0) bv4.n0.c(dw2.e0.class);
        ((ow2.h) e0Var).aa(selfUsername, talker, i16, gVar, new m(atomicInteger, vVar, linkedList, oVar));
        ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).fa(ph5.c0.i(selfUsername, talker), new n(selfUsername, talker, oVar, atomicInteger, vVar));
    }

    public void ga(Context context, String str, int i16) {
        String strE0;
        ew2.l lVar;
        if (str == null || str.length() == 0) {
            return;
        }
        String str2 = "";
        if (i16 == 2) {
            if (d3.S3(str)) {
                Ia(2, 7L, str, null, null, "1");
                strE0 = str;
            } else {
                ow2.e eVar = (ow2.e) ((ow2.h) ((dw2.e0) bv4.n0.c(dw2.e0.class))).da(str);
                strE0 = eVar.E0();
                Ia(2, 7L, eVar.y0(), eVar.D0(), eVar.E0(), "2");
            }
        } else if (i16 == 1) {
            ow2.e eVar2 = (ow2.e) ((ow2.h) ((dw2.e0) bv4.n0.c(dw2.e0.class))).da(str);
            strE0 = eVar2.E0();
            Ma(this, 2, 7L, eVar2.D0(), eVar2.y0(), eVar2.E0(), null, null, null, 224, null);
        } else {
            strE0 = "";
        }
        hw2.m mVarGa = ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).ga(strE0);
        if (mVarGa != null && (lVar = mVarGa.field_jumpInfo) != null && lVar.f224385d == 1) {
            String jump_url = lVar.f224386e;
            kotlin.jvm.internal.o.f(jump_url, "jump_url");
            str2 = jump_url;
        }
        if (str2.length() == 0) {
            m2.e("GameLife.PluginGameLife", "userName:%s,jumpUrl null", null);
            return;
        }
        m2.j("GameLife.PluginGameLife", "userName:%s,jumpUrl:%s", strE0, str2);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str2);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final lw2.l ma() {
        j1.b().c();
        lw2.l lVar = this.f206548n;
        if (lVar == null) {
            lVar = new lw2.l(Ba());
        }
        this.f206548n = lVar;
        return lVar;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        m2.j("GameLife.PluginGameLife", "Account Init", null);
        ((t0) t0.f344539d).j(new z(this), 1000L);
    }

    public final hw2.a0 sa() {
        j1.b().c();
        hw2.a0 a0Var = this.f206544g;
        if (a0Var == null) {
            a0Var = new hw2.a0(Ba());
        }
        this.f206544g = a0Var;
        return a0Var;
    }

    public final iw2.t ya() {
        j1.b().c();
        iw2.t tVar = this.f206546i;
        if (tVar == null) {
            tVar = new iw2.t(Ba());
        }
        this.f206546i = tVar;
        return tVar;
    }
}
