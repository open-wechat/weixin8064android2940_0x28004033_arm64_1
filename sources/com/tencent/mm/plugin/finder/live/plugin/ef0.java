package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.Cif;
import org.json.JSONException;
import wq4.oj1;

/* loaded from: classes3.dex */
public final class ef0 extends i {

    /* renamed from: p, reason: collision with root package name */
    public kotlinx.coroutines.x0 f106506p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.n0 f106507q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.jf f106508r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.di f106509s;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.eg f106510t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f106511u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106506p = kotlinx.coroutines.y0.b();
        this.f106511u = oh5.h.a(new df0(root, this));
    }

    public static final void s1(ef0 ef0Var) {
        String string;
        ef0Var.getClass();
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Jc((yc2.p0) mVarC, yc2.y3.f434713p, null, null, 6, null);
        Intent intent = new Intent();
        oj1 oj1Var = ((zd2.f2) ef0Var.P0(zd2.f2.class)).f443767g;
        if (oj1Var == null || (string = oj1Var.getString(3)) == null) {
            string = "";
        }
        intent.putExtra("rawUrl", string);
        intent.putExtra("convertActivityFromTranslucent", true);
        oq4.l.j(ef0Var.f3734d.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public static final void t1(ef0 ef0Var, pe0 fromScene) {
        qb2.dd ddVarV0;
        gl.i4 i4Var = ((zd2.f2) ef0Var.P0(zd2.f2.class)).f443770m;
        oh5.f0 f0Var = null;
        z52.h hVar = i4Var instanceof z52.h ? (z52.h) i4Var : null;
        ViewGroup viewGroup = ef0Var.f3734d;
        if (hVar != null) {
            if (ef0Var.f106508r == null) {
                Context context = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                com.tencent.mm.plugin.finder.live.widget.jf jfVar = new com.tencent.mm.plugin.finder.live.widget.jf(context);
                jfVar.setWecoinClickCallBack(new ye0(ef0Var));
                jfVar.setJoinCallBack(new ze0(ef0Var));
                jfVar.a(ef0Var);
                ef0Var.f106508r = jfVar;
            }
            com.tencent.mm.plugin.finder.live.widget.jf jfVar2 = ef0Var.f106508r;
            if (jfVar2 != null) {
                kotlin.jvm.internal.o.g(fromScene, "fromScene");
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansJoinWidget", "show fromScene:" + fromScene + ",payGift:" + hVar.field_name, null);
                jfVar2.f112197w = hVar;
                oe0 oe0Var = pe0.f107835e;
                jfVar2.f112198x = fromScene;
                jfVar2.f112195u = false;
                if (fromScene != pe0.f107840m && com.tencent.mm.plugin.finder.live.widget.k20.T == 9) {
                    com.tencent.mm.plugin.finder.live.widget.k20.S = 0L;
                    com.tencent.mm.plugin.finder.live.widget.k20.T = 0;
                    com.tencent.mm.plugin.finder.live.widget.k20.U = "";
                    com.tencent.mm.plugin.finder.live.widget.k20.V = null;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "resetLastGameTeamClick, from:".concat("FansWidgetShow"), null);
                }
                jfVar2.f112191q.setText(String.valueOf((int) hVar.R0()));
                jfVar2.f112192r.setText(jfVar2.getContext().getString(R.string.ddv, hVar.field_name));
                gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(hVar.field_thumbnailFileUrl, com.tencent.mm.plugin.finder.storage.f40.f119622f));
                ImageView giftImage = jfVar2.f112193s;
                kotlin.jvm.internal.o.f(giftImage, "giftImage");
                ((gj0.b) cVarA).c(giftImage);
                jfVar2.f112194t.setText(hVar.field_name);
                long jCurrentTimeMillis = System.currentTimeMillis();
                i basePlugin = jfVar2.getBasePlugin();
                if (basePlugin != null && (ddVarV0 = basePlugin.V0()) != null) {
                    ((qb2.e4) ddVarV0).P(jCurrentTimeMillis, new Cif(jCurrentTimeMillis, jfVar2));
                }
                View view = jfVar2.f112188n;
                com.tencent.mm.plugin.finder.live.widget.fm fmVar = new com.tencent.mm.plugin.finder.live.widget.fm(view.getContext());
                md2.k4.f304092a.Q2(view);
                fmVar.k(view);
                fmVar.B.setBackgroundResource(R.drawable.b8l);
                fmVar.q();
                jfVar2.f112187m = fmVar;
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0.Jc((yc2.p0) mVarC, yc2.y3.f434711n, null, fromScene, 2, null);
                f0Var = oh5.f0.f319900a;
            }
        }
        if (f0Var == null) {
            tw4.u7.makeText(viewGroup.getContext(), viewGroup.getContext().getString(R.string.ddu), 0).show();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 27 || iOrdinal == 28) {
            O0();
            return;
        }
        if (iOrdinal != 215) {
            return;
        }
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorFansClubPanelPlugin", "\u9752\u5c11\u5e74\u6a21\u5f0f\u4e0d\u5c55\u793a\u7c89\u4e1d", null);
            md2.k4 k4Var = md2.k4.f304092a;
            Context context = this.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            k4Var.e3(context, "\u9752\u5c11\u5e74\u6a21\u5f0f\u4e0d\u5c55\u793a\u7c89\u4e1d");
            return;
        }
        if (!((zd2.f2) P0(zd2.f2.class)).f443766f) {
            u1(pe0.f107836f);
            return;
        }
        w1();
        com.tencent.mm.plugin.finder.live.widget.di diVar = this.f106509s;
        if (diVar != null) {
            diVar.c(false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        com.tencent.mm.plugin.finder.live.widget.jf jfVar = this.f106508r;
        if (jfVar != null) {
            jfVar.f113775f = null;
            jfVar.b();
        }
        com.tencent.mm.plugin.finder.live.widget.di diVar = this.f106509s;
        if (diVar != null) {
            diVar.f113775f = null;
            diVar.b();
            diVar.f111582r.setOnVisibilityListener(null);
        }
        com.tencent.mm.plugin.finder.live.widget.eg egVar = this.f106510t;
        if (egVar != null) {
            egVar.i();
        }
        com.tencent.mm.plugin.finder.live.widget.n0 n0Var = this.f106507q;
        if (n0Var != null) {
            n0Var.f113775f = null;
            n0Var.d();
            n0Var.f112562r = null;
            n0Var.f112558n = null;
            n0Var.f112560p = null;
            n0Var.f112563s = false;
            n0Var.f112566v = false;
        }
        com.tencent.mm.plugin.finder.live.widget.mw mwVar = (com.tencent.mm.plugin.finder.live.widget.mw) ((oh5.n) this.f106511u).getValue();
        if (mwVar != null) {
            mwVar.a();
        }
        kotlinx.coroutines.y0.e(this.f106506p, null, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void h1(com.tencent.mm.modelbase.n1 n1Var, boolean z16) throws JSONException, Resources.NotFoundException {
        za0 za0Var;
        oj1 oj1Var = ((zd2.f2) P0(zd2.f2.class)).f443767g;
        if (oj1Var != null && oj1Var.getBoolean(4)) {
            oj1 oj1Var2 = ((zd2.f2) P0(zd2.f2.class)).f443767g;
            if (oj1Var2 != null && oj1Var2.getBoolean(1)) {
                v1();
                com.tencent.mm.plugin.finder.live.widget.n0 n0Var = this.f106507q;
                if (n0Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(n0Var.f112555h, "followSuccess tryFollowing:" + n0Var.f112567w + ",isFollow:" + z16, null);
                    if (z16 && n0Var.f112567w) {
                        n0Var.f112567w = false;
                        i basePlugin = n0Var.getBasePlugin();
                        if (basePlugin != null && (za0Var = (za0) basePlugin.W0(za0.class)) != null) {
                            za0.A1(za0Var, false, 1, null);
                        }
                        n0Var.c();
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0085  */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l1(android.os.Bundle r11, java.lang.Object r12) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto Lc
            java.lang.String r1 = "ACTION_POST_PORTRAIT"
            java.lang.String r2 = ""
            java.lang.String r11 = r11.getString(r1, r2)
            goto Ld
        Lc:
            r11 = r0
        Ld:
            java.lang.String r1 = "PORTRAIT_ACTION_JOIN_FANS_CLUB"
            boolean r11 = kotlin.jvm.internal.o.b(r11, r1)
            if (r11 == 0) goto L99
            boolean r11 = r10.Z0()
            if (r11 == 0) goto L1c
            return
        L1c:
            boolean r11 = r12 instanceof android.os.Bundle
            if (r11 == 0) goto L24
            r11 = r12
            android.os.Bundle r11 = (android.os.Bundle) r11
            goto L25
        L24:
            r11 = r0
        L25:
            java.lang.String r1 = "FinderLiveVisitorFansClubPanelPlugin"
            if (r11 == 0) goto L85
            java.lang.String r2 = "JOIN_FANS_CLUB_NEED_PURCHASE"
            r3 = 0
            boolean r2 = r11.getBoolean(r2, r3)
            com.tencent.mm.plugin.finder.live.plugin.oe0 r4 = com.tencent.mm.plugin.finder.live.plugin.pe0.f107835e
            java.lang.String r5 = "JOIN_FANS_CLUB_FROM_SCENE"
            int r11 = r11.getInt(r5, r3)
            r4.getClass()
            com.tencent.mm.plugin.finder.live.plugin.pe0[] r4 = com.tencent.mm.plugin.finder.live.plugin.pe0.values()
            int r5 = r4.length
            r6 = r3
        L41:
            r7 = 1
            if (r6 >= r5) goto L53
            r8 = r4[r6]
            int r9 = r8.f107842d
            if (r9 != r11) goto L4c
            r9 = r7
            goto L4d
        L4c:
            r9 = r3
        L4d:
            if (r9 == 0) goto L50
            goto L54
        L50:
            int r6 = r6 + 1
            goto L41
        L53:
            r8 = r0
        L54:
            if (r8 != 0) goto L57
            r3 = r7
        L57:
            if (r3 == 0) goto L5b
            com.tencent.mm.plugin.finder.live.plugin.pe0 r8 = com.tencent.mm.plugin.finder.live.plugin.pe0.f107836f
        L5b:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r3 = "onPortraitAction needPurcase:"
            r11.<init>(r3)
            r11.append(r2)
            java.lang.String r3 = ",fromScene:"
            r11.append(r3)
            r11.append(r8)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r0)
            r10.v1()
            com.tencent.mm.plugin.finder.live.widget.n0 r11 = r10.f106507q
            if (r11 == 0) goto L85
            tb2.e r3 = r10.S0()
            r11.e(r3, r2, r8)
            oh5.f0 r11 = oh5.f0.f319900a
            goto L86
        L85:
            r11 = r0
        L86:
            if (r11 != 0) goto L99
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r2 = "onPortraitAction extraData:"
            r11.<init>(r2)
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r0)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.ef0.l1(android.os.Bundle, java.lang.Object):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void u1(pe0 fromScene) {
        kotlin.jvm.internal.o.g(fromScene, "fromScene");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorFansClubPanelPlugin", "checkFansClubState fromScene:" + fromScene + ", isActivate:" + kotlinx.coroutines.y0.h(this.f106506p), null);
        kotlinx.coroutines.l.d(this.f106506p, null, null, new re0(this, fromScene, null), 3, null);
    }

    public final void v1() {
        com.tencent.mm.plugin.finder.live.widget.n0 seVar;
        if (this.f106507q == null) {
            oj1 oj1Var = ((zd2.f2) P0(zd2.f2.class)).f443767g;
            boolean z16 = false;
            if (oj1Var != null && oj1Var.getBoolean(10)) {
                z16 = true;
            }
            boolean z17 = ((zd2.f2) P0(zd2.f2.class)).f443769i;
            ViewGroup viewGroup = this.f3734d;
            if (!z16 || z17) {
                Context context = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                seVar = new com.tencent.mm.plugin.finder.live.widget.se(context);
            } else {
                Context context2 = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                seVar = new com.tencent.mm.plugin.finder.live.widget.ue(context2);
            }
            seVar.setJoinClickListener(new ue0(this));
            seVar.setDirectJoinListener(new ve0(this));
            seVar.setHelpClickListener(new we0(this));
            seVar.setSubscribeSuperFansCallback(new xe0(seVar));
            seVar.a(this);
            this.f106507q = seVar;
        }
    }

    public final void w1() {
        if (this.f106509s == null) {
            Context context = this.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            com.tencent.mm.plugin.finder.live.widget.di diVar = new com.tencent.mm.plugin.finder.live.widget.di(context);
            diVar.setHelpIconClickListener(new af0(this));
            diVar.setFansGroupClickListener(new bf0(this, diVar));
            diVar.a(this);
            this.f106509s = diVar;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        com.tencent.mm.plugin.finder.live.widget.jf jfVar = this.f106508r;
        if (jfVar != null) {
            jfVar.a(this);
        }
        com.tencent.mm.plugin.finder.live.widget.di diVar = this.f106509s;
        if (diVar != null) {
            diVar.a(this);
        }
        com.tencent.mm.plugin.finder.live.widget.eg egVar = this.f106510t;
        if (egVar != null) {
            egVar.a(this);
        }
        com.tencent.mm.plugin.finder.live.widget.n0 n0Var = this.f106507q;
        if (n0Var != null) {
            n0Var.a(this);
        }
        com.tencent.mm.plugin.finder.live.widget.mw mwVar = (com.tencent.mm.plugin.finder.live.widget.mw) ((oh5.n) this.f106511u).getValue();
        mwVar.getClass();
        mwVar.f112545i = this;
        if (kotlinx.coroutines.y0.h(this.f106506p)) {
            return;
        }
        this.f106506p = kotlinx.coroutines.y0.b();
    }
}
