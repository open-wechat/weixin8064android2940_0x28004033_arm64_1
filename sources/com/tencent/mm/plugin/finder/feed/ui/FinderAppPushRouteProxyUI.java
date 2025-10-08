package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.kr2;
import wq4.nk2;
import wq4.pw2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderAppPushRouteProxyUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderAppPushRouteProxyUI extends MMFinderUI {
    public static final /* synthetic */ int B = 0;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f103363q = oh5.h.a(new c1(this));

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f103364r = oh5.h.a(new p0(this));

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f103365s = oh5.h.a(new l0(this));

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f103366t = oh5.h.a(new o0(this));

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f103367u = oh5.h.a(new m0(this));

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f103368v = oh5.h.a(new w0(this));

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f103369w = oh5.h.a(new b1(this));

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f103370x = oh5.h.a(new v0(this));

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f103371y = oh5.h.a(new y0(this));

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f103372z = oh5.h.a(new z0(this));
    public final oh5.g A = oh5.h.a(new a1(this));

    public static final void T6(FinderAppPushRouteProxyUI finderAppPushRouteProxyUI) throws JSONException {
        nk2 nk2Var;
        nk2 nk2Var2;
        finderAppPushRouteProxyUI.getClass();
        pp2.z8 z8VarKe = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke();
        String strLc = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).lc(finderAppPushRouteProxyUI.W6(), 2, 65);
        boolean zB = g12.g.f235098a.b();
        com.tencent.mm.plugin.finder.extension.reddot.p9 p9Var = com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a;
        long j16 = 0;
        if (zB) {
            com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = z8VarKe.I0("FinderLiveEntrance");
            if (raVarI0 != null && (nk2Var2 = raVarI0.N) != null) {
                j16 = nk2Var2.getLong(3);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AppPushRouteProxyUI", "[handleLiveEntranceRedDot] objId=" + ah0.v.t(j16) + " feedId=" + ah0.v.t(finderAppPushRouteProxyUI.X6()), null);
            if (finderAppPushRouteProxyUI.X6() == j16) {
                finderAppPushRouteProxyUI.c7(z8VarKe, "FinderLiveEntrance", strLc);
                p9Var.b(strLc, 1, new pp2.h9(null, 0, false, null, 0, null, null, 127, null));
                z8VarKe.Q("FinderLiveEntrance");
                finderAppPushRouteProxyUI.c7(z8VarKe, "Discovery", strLc);
                pp2.c9.B(z8VarKe, "Discovery", t0.f104739d, true, null, 8, null);
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_EXIT_FINDER_LIVE_SQUARE_LONG_SYNC, Long.valueOf(nt0.kc.c()));
            return;
        }
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI02 = z8VarKe.I0("NearbyEntrance");
        if (raVarI02 != null && (nk2Var = raVarI02.N) != null) {
            j16 = nk2Var.getLong(3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AppPushRouteProxyUI", "[handleLiveEntranceRedDot] objId=" + ah0.v.t(j16) + " feedId=" + ah0.v.t(finderAppPushRouteProxyUI.X6()), null);
        if (finderAppPushRouteProxyUI.X6() == j16) {
            finderAppPushRouteProxyUI.c7(z8VarKe, "NearbyEntrance", strLc);
            p9Var.c(strLc, 1);
            z8VarKe.Q("NearbyEntrance");
            finderAppPushRouteProxyUI.c7(z8VarKe, "Discovery", strLc);
            pp2.c9.B(z8VarKe, "Discovery", u0.f104769d, true, null, 8, null);
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_EXIT_NEARBY_LONG_SYNC, Long.valueOf(nt0.kc.c()));
    }

    public final void U6(Intent intent) throws Throwable {
        if (intent == null) {
            return;
        }
        if ((V6() & 1) != 0) {
            com.tencent.mm.plugin.finder.feed.model.m0.f102288t = true;
        }
        if ((V6() & 4) != 0) {
            dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
            long jX6 = X6();
            ((f12.a1) qaVar).getClass();
            com.tencent.mm.plugin.finder.feed.model.e4.f101954y = jX6;
        }
        long jK = nt0.w1.k();
        JSONObject jSONObject = new JSONObject();
        if ((34359738368L & jK) != 0) {
            long j16 = jK & (-34359738369L);
            rg0.j1.u().d().w(147457, Long.valueOf(j16));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AppPushRouteProxyUI", "openFinderEntrance extstatus:" + j16, null);
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = 57;
            pw2Var.f407715e = 1;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
            jSONObject.put("if_enforce_disc_finder_on", 1);
            jSONObject.put("client_trigger_scene", a7());
        } else {
            jSONObject.put("if_enforce_disc_finder_on", 0);
            jSONObject.put("client_trigger_scene", a7());
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        String strB7 = b7();
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        g0Var.c(23498, strB7, 1, lValueOf, wk5.i0.r(string, ",", ";", false), Integer.valueOf(Y6()), Integer.valueOf(Z6()), (String) ((oh5.n) this.A).getValue(), (String) ((oh5.n) this.f103372z).getValue());
        intent.putExtra("KEY_FROM_PATH", "appPush");
        d05.u uVar = d05.u.f207372a;
        androidx.lifecycle.c1 c1VarA = uVar.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        to2.l0 l0Var = (to2.l0) c1VarA;
        to2.g0 g0VarA3 = l0Var.A3(4);
        g0VarA3.a(to2.i0.f366252e);
        g0VarA3.f366225h = -1L;
        g0VarA3.f366228k = true;
        g0VarA3.f366229l = (((Number) ((oh5.n) this.f103365s).getValue()).longValue() & 64) != 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AppPushRouteProxyUI", "[enterFinderHome] tabStateVM=" + l0Var.hashCode() + " stateCache=" + g0VarA3.hashCode() + " reset isAtAppPush=true isOuterAppPush=" + g0VarA3.f366229l, null);
        cj2.i1 i1VarD3 = ((FinderStreamTabPreloadCore) uVar.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class)).D3(4);
        if (i1VarD3 != null) {
            i1VarD3.e(false, "FinderAppPush");
        }
        if ((V6() & 16) == 0) {
            g0VarA3.f366220c.clear();
            cl2.e0.f24667a.d(8, "", n0.f104551d, true);
        }
        to2.h hVar = (to2.h) uVar.e(dz0.w6.class).a(to2.h.class);
        hVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AlternateRedDotVM", "[markNeed] scene=23", null);
        hVar.f366237f = 23;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0("FinderEntrance");
        hVar.C3(raVarI0 != null ? raVarI0.field_ctrInfo : null);
        String strRb = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(W6(), 2, 20, getIntent());
        fk2.q2.f230566b = strRb;
        pp2.z8 z8VarKe = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke();
        c7(z8VarKe, "FinderEntrance", strRb);
        pp2.c9.B(z8VarKe, "FinderEntrance", q0.f104643d, true, null, 8, null);
        c7(z8VarKe, "TLPersonalCenter", strRb);
        pp2.c9.B(z8VarKe, "TLPersonalCenter", r0.f104675d, true, null, 8, null);
        c7(z8VarKe, "Discovery", strRb);
        pp2.c9.B(z8VarKe, "Discovery", s0.f104708d, true, null, 8, null);
        c7(z8VarKe, "TLFollow", strRb);
        z8VarKe.Q("TLFollow");
        c7(z8VarKe, "TLRecommendTab", strRb);
        z8VarKe.Q("TLRecommendTab");
        c7(z8VarKe, "finder_tl_hot_tab", strRb);
        z8VarKe.Q("finder_tl_hot_tab");
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        dz0.na.s1((dz0.na) mVarC, context, intent, 0, false, 12, null);
    }

    public final long V6() {
        return ((Number) ((oh5.n) this.f103367u).getValue()).longValue();
    }

    public final int W6() {
        return (((Number) ((oh5.n) this.f103365s).getValue()).longValue() & 64) != 0 ? 29 : 34;
    }

    public final long X6() {
        return ((Number) ((oh5.n) this.f103364r).getValue()).longValue();
    }

    public final int Y6() {
        return ((Number) ((oh5.n) this.f103370x).getValue()).intValue();
    }

    public final int Z6() {
        return ((Number) ((oh5.n) this.f103371y).getValue()).intValue();
    }

    public final String a7() {
        return (String) ((oh5.n) this.f103369w).getValue();
    }

    public final String b7() {
        return (String) ((oh5.n) this.f103363q).getValue();
    }

    public final void c7(pp2.z8 z8Var, String str, String str2) {
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = z8Var.I0(str);
        kr2 kr2VarG0 = z8Var.G0(str);
        if (raVarI0 == null || kr2VarG0 == null) {
            return;
        }
        fk2.q2.f230565a.k(raVarI0, kr2VarG0, 1, str2, 1L);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b_t;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        byte[] byteArrayExtra;
        super.onCreate(bundle);
        pp2.s.f329572b = System.currentTimeMillis();
        String strB7 = b7();
        kotlin.jvm.internal.o.d(strB7);
        pp2.s.f329571a = strB7;
        kotlin.jvm.internal.o.d(b7());
        if (getIntent().getIntExtra("KEY_ROUTE_TYPE", -1) == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23669, b7(), "route_create", Long.valueOf(System.currentTimeMillis()), "", 1, 1);
            U6(getIntent());
        } else if (getIntent().getIntExtra("KEY_ROUTE_TYPE", -1) == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23669, b7(), "route_create", Long.valueOf(System.currentTimeMillis()), "", 1, 2);
            String strLc = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).lc(W6(), 2, 65);
            long jX6 = X6();
            String str = (String) ((oh5.n) this.f103368v).getValue();
            al2 al2Var = new al2();
            al2Var.set(1, strLc);
            g32.w3 w3Var = new g32.w3(jX6, str, 65, 2, "", true, null, null, 0L, null, false, false, null, al2Var, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null);
            com.tencent.mm.modelbase.o oVar = w3Var.f66557f;
            kotlin.jvm.internal.o.f(oVar, "getReqResp(...)");
            oVar.setIsUserCmd(true);
            w3Var.j().s(new x0(this, strLc));
        } else {
            int intExtra = getIntent().getIntExtra("KEY_ROUTE_TYPE", -1);
            oh5.g gVar = this.f103372z;
            oh5.g gVar2 = this.A;
            if (intExtra == 2) {
                if (getIntent().getByteArrayExtra("KEY_JUMP_INFO") != null) {
                    getIntent().putExtra("KEY_ROUTE_TO_TOPIC", true);
                    U6(getIntent());
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("client_trigger_scene", a7());
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    String strB72 = b7();
                    Long lValueOf = Long.valueOf(System.currentTimeMillis());
                    String string = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    g0Var.c(23498, strB72, 1, lValueOf, wk5.i0.r(string, ",", ";", false), Integer.valueOf(Y6()), Integer.valueOf(Z6()), (String) ((oh5.n) gVar2).getValue(), (String) ((oh5.n) gVar).getValue());
                }
            } else if (getIntent().getIntExtra("KEY_ROUTE_TYPE", -1) == 3 && (byteArrayExtra = getIntent().getByteArrayExtra("KEY_JUMP_INFO")) != null) {
                FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
                finderJumpInfo.parseFrom(byteArrayExtra);
                y42.t2 t2Var = y42.t2.f429717a;
                AppCompatActivity context = getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                y42.t2.g(t2Var, context, new y42.l0(finderJumpInfo), 0, null, 12, null);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("client_trigger_scene", a7());
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                String strB73 = b7();
                Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
                String string2 = jSONObject2.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                g0Var2.c(23498, strB73, 1, lValueOf2, wk5.i0.r(string2, ",", ";", false), Integer.valueOf(Y6()), Integer.valueOf(Z6()), (String) ((oh5.n) gVar2).getValue(), (String) ((oh5.n) gVar).getValue());
            }
        }
        finish();
    }
}
