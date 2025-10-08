package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.a50;
import com.tencent.mm.plugin.finder.live.plugin.a60;
import com.tencent.mm.plugin.finder.live.plugin.a80;
import com.tencent.mm.plugin.finder.live.plugin.av;
import com.tencent.mm.plugin.finder.live.plugin.bu;
import com.tencent.mm.plugin.finder.live.plugin.cz;
import com.tencent.mm.plugin.finder.live.plugin.eh;
import com.tencent.mm.plugin.finder.live.plugin.ev;
import com.tencent.mm.plugin.finder.live.plugin.hv;
import com.tencent.mm.plugin.finder.live.plugin.iv;
import com.tencent.mm.plugin.finder.live.plugin.k70;
import com.tencent.mm.plugin.finder.live.plugin.kn;
import com.tencent.mm.plugin.finder.live.plugin.l60;
import com.tencent.mm.plugin.finder.live.plugin.ll;
import com.tencent.mm.plugin.finder.live.plugin.ni;
import com.tencent.mm.plugin.finder.live.plugin.no;
import com.tencent.mm.plugin.finder.live.plugin.oz;
import com.tencent.mm.plugin.finder.live.plugin.pb0;
import com.tencent.mm.plugin.finder.live.plugin.rk;
import com.tencent.mm.plugin.finder.live.plugin.sg;
import com.tencent.mm.plugin.finder.live.plugin.si;
import com.tencent.mm.plugin.finder.live.plugin.ul;
import com.tencent.mm.plugin.finder.live.plugin.ul0;
import com.tencent.mm.plugin.finder.live.plugin.v10;
import com.tencent.mm.plugin.finder.live.plugin.v40;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.live.plugin.x00;
import com.tencent.mm.plugin.finder.live.plugin.yw;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import com.tencent.mm.ui.MMActivity;
import java.util.Set;
import org.json.JSONException;
import qb2.rd;
import wq4.aj1;
import wq4.lx1;
import wq4.mz3;
import wq4.rg1;

/* loaded from: classes3.dex */
public final class y1 extends td2.b implements com.tencent.mm.modelbase.u0 {

    /* renamed from: h */
    public String f110400h;

    /* renamed from: i */
    public di5.a f110401i;

    /* renamed from: m */
    public di5.a f110402m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(MMActivity context, Fragment fragment, AttributeSet attributeSet) {
        super(context, fragment, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f110400h = "FinderLiveAnchorSecondaryPluginLayout";
        this.f110401i = new w1(this);
        this.f110402m = new x1(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f5  */
    @Override // com.tencent.mm.plugin.finder.live.view.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void activate(xd2.m r9, boolean r10, boolean r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.y1.activate(xd2.m, boolean, boolean):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void applyState(int i16, boolean z16, int i17, boolean z17, Bundle bundle) throws Resources.NotFoundException {
        l60 l60Var;
        oz ozVar;
        ViewGroup viewGroup;
        com.tencent.mm.plugin.finder.live.plugin.l3 l3Var;
        if (((zd2.v0) business(zd2.v0.class)).Q4()) {
            k0.hideLoadingLayer$default(this, false, 1, null);
            getLivePrepareUIC().getClass();
            ee2.r2 liveStartUIC = getLiveStartUIC();
            k70 k70Var = liveStartUIC.f220696j;
            if (k70Var != null) {
                k70Var.K0(8);
            }
            za0 za0Var = liveStartUIC.f220698k;
            if (za0Var != null) {
                za0Var.K0(8);
            }
            sg sgVar = liveStartUIC.f220700l;
            if (sgVar != null) {
                sgVar.K0(8);
            }
            ul2.t tVar = liveStartUIC.f220704n;
            if (tVar != null) {
                tVar.K0(8);
            }
            vf vfVar = liveStartUIC.f220706o;
            if (vfVar != null) {
                vfVar.K0(8);
            }
            a60 a60Var = liveStartUIC.f220708p;
            if (a60Var != null) {
                a60Var.K0(8);
            }
            av avVar = liveStartUIC.f220714u;
            if (avVar != null) {
                avVar.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.n6 n6Var = liveStartUIC.f220718y;
            if (n6Var != null) {
                n6Var.K0(8);
            }
            v40 v40Var = liveStartUIC.f220715v;
            if (v40Var != null) {
                v40Var.K0(8);
            }
            a80 a80Var = liveStartUIC.f220716w;
            if (a80Var != null) {
                a80Var.K0(8);
            }
            if (((zd2.l2) liveStartUIC.c(zd2.l2.class)).f443927n) {
                String str = liveStartUIC.f220690g;
                com.tencent.mm.sdk.platformtools.m2.j(str, "onLiveEnd: isLiveEndByForceQuit = true", null);
                aj1 aj1Var = ((zd2.l2) liveStartUIC.c(zd2.l2.class)).f443928o;
                Integer num = ((zd2.l2) liveStartUIC.c(zd2.l2.class)).f443929p;
                if (aj1Var == null || num == null) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "onLiveEnd: isLiveEndByForceQuit, but no cache errorPage", null);
                    com.tencent.mm.plugin.finder.live.plugin.o5 o5Var = liveStartUIC.f220694i;
                    if (o5Var != null) {
                        o5Var.K0(8);
                    }
                } else {
                    com.tencent.mm.plugin.finder.live.plugin.o5 o5Var2 = liveStartUIC.f220694i;
                    if (o5Var2 != null) {
                        o5Var2.K0(0);
                    }
                    com.tencent.mm.plugin.finder.live.plugin.o5 o5Var3 = liveStartUIC.f220694i;
                    if (o5Var3 != null) {
                        o5Var3.t1(((zd2.v0) liveStartUIC.c(zd2.v0.class)).f444185n, aj1Var, num.intValue());
                    }
                }
            } else {
                com.tencent.mm.plugin.finder.live.plugin.o5 o5Var4 = liveStartUIC.f220694i;
                if (o5Var4 != null) {
                    o5Var4.K0(8);
                }
            }
            cz czVar = liveStartUIC.f220713t;
            if (czVar != null) {
                czVar.K0(8);
            }
            pb0 pb0Var = liveStartUIC.f220717x;
            if (pb0Var != null) {
                pb0Var.K0(8);
            }
            hv hvVar = liveStartUIC.E;
            if (hvVar != null) {
                hvVar.K0(8);
            }
            ev evVar = liveStartUIC.F;
            if (evVar != null) {
                evVar.K0(8);
            }
            ev evVar2 = liveStartUIC.G;
            if (evVar2 != null) {
                evVar2.K0(8);
            }
            re2.f fVar = liveStartUIC.H;
            if (fVar != null) {
                fVar.K0(8);
            }
            se2.n nVar = liveStartUIC.I;
            if (nVar != null) {
                nVar.K0(8);
            }
            cp2.e eVar = liveStartUIC.f220683J;
            if (eVar != null) {
                eVar.K0(8);
            }
            cp2.k0 k0Var = liveStartUIC.K;
            if (k0Var != null) {
                k0Var.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.w0 w0Var = liveStartUIC.L;
            if (w0Var != null) {
                w0Var.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.y0 y0Var = liveStartUIC.M;
            if (y0Var != null) {
                y0Var.K0(8);
            }
            ni niVar = liveStartUIC.U;
            if (niVar != null) {
                niVar.K0(8);
            }
            ll llVar = liveStartUIC.O;
            if (llVar != null) {
                llVar.K0(8);
            }
            ul ulVar = liveStartUIC.P;
            if (ulVar != null) {
                ulVar.K0(8);
            }
            kn knVar = liveStartUIC.S;
            if (knVar != null) {
                knVar.K0(8);
            }
            no noVar = liveStartUIC.T;
            if (noVar != null) {
                noVar.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.s3 s3Var = liveStartUIC.V;
            if (s3Var != null) {
                s3Var.K0(8);
            }
            x00 x00Var = liveStartUIC.W;
            if (x00Var != null) {
                x00Var.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.ka kaVar = liveStartUIC.Y;
            if (kaVar != null) {
                kaVar.K0(8);
            }
            v10 v10Var = liveStartUIC.Z;
            if (v10Var != null) {
                v10Var.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.h8 h8Var = liveStartUIC.f220685b0;
            if (h8Var != null) {
                h8Var.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.v9 v9Var = liveStartUIC.f220691g0;
            if (v9Var != null) {
                v9Var.K0(8);
            }
            a50 a50Var = liveStartUIC.f220701l0;
            if (a50Var != null) {
                a50Var.K0(8);
            }
            iv ivVar = liveStartUIC.X;
            if (ivVar != null) {
                ivVar.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.j5 j5Var = liveStartUIC.f220684a0;
            if (j5Var != null) {
                j5Var.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.q5 q5Var = liveStartUIC.f220686c0;
            if (q5Var != null) {
                q5Var.K0(8);
            }
            eh ehVar = liveStartUIC.f220687d0;
            if (ehVar != null) {
                ehVar.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.j8 j8Var = liveStartUIC.f220697j0;
            if (j8Var != null) {
                j8Var.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.o8 o8Var = liveStartUIC.Q;
            if (o8Var != null) {
                o8Var.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.v5 v5Var = liveStartUIC.R;
            if (v5Var != null) {
                v5Var.K0(8);
            }
            ee2.g liveEndUIC = getLiveEndUIC();
            if ((bundle == null || ((zd2.v0) liveEndUIC.c(zd2.v0.class)).O4 || bundle.getBoolean("PARAM_FINDER_LIVE_LIVE_FINISH_IF_CLOSE_LIVE")) && (l3Var = liveEndUIC.f220618h) != null) {
                l3Var.G1(new ee2.a(liveEndUIC));
            }
        } else if (((zd2.v0) business(zd2.v0.class)).W4()) {
            md2.k4 k4Var = md2.k4.f304092a;
            if (k4Var.B2()) {
                k0.hideLoadingLayer$default(this, false, 1, null);
            }
            getLivePrepareUIC().getClass();
            ee2.r2 liveStartUIC2 = getLiveStartUIC();
            za0 za0Var2 = liveStartUIC2.f220698k;
            if (za0Var2 != null) {
                za0.N1(za0Var2, null, false, 3, null);
            }
            k70 k70Var2 = liveStartUIC2.f220696j;
            if (k70Var2 != null) {
                k70Var2.s1();
            }
            za0 za0Var3 = liveStartUIC2.f220698k;
            if (za0Var3 != null) {
                za0Var3.K0(0);
            }
            sg sgVar2 = liveStartUIC2.f220700l;
            if (sgVar2 != null) {
                sgVar2.K0(0);
            }
            if (((zd2.d4) liveStartUIC2.c(zd2.d4.class)).Y != null) {
                com.tencent.mm.plugin.finder.live.plugin.sa saVar = liveStartUIC2.f220695i0;
                if (saVar != null) {
                    saVar.K0(0);
                }
            } else {
                com.tencent.mm.plugin.finder.live.plugin.sa saVar2 = liveStartUIC2.f220695i0;
                if (saVar2 != null) {
                    saVar2.K0(8);
                }
            }
            vf vfVar2 = liveStartUIC2.f220706o;
            if (vfVar2 != null) {
                vfVar2.K0(0);
            }
            if (ah0.v.y(((zd2.v0) liveStartUIC2.c(zd2.v0.class)).f444195p, 512)) {
                com.tencent.mm.plugin.finder.live.plugin.n6 n6Var2 = liveStartUIC2.f220718y;
                if (n6Var2 != null) {
                    n6Var2.K0(8);
                }
            } else {
                com.tencent.mm.plugin.finder.live.plugin.n6 n6Var3 = liveStartUIC2.f220718y;
                if (n6Var3 != null) {
                    n6Var3.K0(0);
                }
            }
            a60 a60Var2 = liveStartUIC2.f220708p;
            if (a60Var2 != null) {
                a60Var2.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.o5 o5Var5 = liveStartUIC2.f220694i;
            if (o5Var5 != null) {
                o5Var5.K0(8);
            }
            av avVar2 = liveStartUIC2.f220714u;
            if (avVar2 != null) {
                avVar2.K0(0);
            }
            sg sgVar3 = liveStartUIC2.f220700l;
            if (sgVar3 != null && (viewGroup = sgVar3.f3734d) != null) {
                viewGroup.post(new ee2.l2(liveStartUIC2));
            }
            com.tencent.mm.plugin.finder.live.plugin.s3 s3Var2 = liveStartUIC2.V;
            if (s3Var2 != null) {
                s3Var2.D1();
            }
            tb2.e liveData = liveStartUIC2.f389186a;
            kotlin.jvm.internal.o.g(liveData, "liveData");
            if (!(((zd2.x0) liveData.a(zd2.x0.class)).f444317q.getInteger(12) == 5) && (ozVar = liveStartUIC2.A) != null) {
                ozVar.K0(0);
            }
            if (k4Var.g2(liveStartUIC2.f389186a)) {
                Set set = l60.f107283r;
                if (!l60.f107283r.contains(Long.valueOf(((zd2.x0) liveStartUIC2.c(zd2.x0.class)).f444317q.getLong(0))) && (l60Var = liveStartUIC2.f220699k0) != null) {
                    l60Var.K0(0);
                }
            }
            boolean zY = ah0.v.y(((zd2.v0) liveStartUIC2.c(zd2.v0.class)).W1, 524288);
            AppCompatActivity appCompatActivity = liveStartUIC2.f389177b;
            if (zY) {
                td2.b bVar = liveStartUIC2.f389178c;
                if (bVar != null) {
                    bVar.forceScreenToPortrait();
                }
                if (((zd2.v0) liveStartUIC2.c(zd2.v0.class)).O4) {
                    td2.b bVar2 = liveStartUIC2.f389178c;
                    if (bVar2 != null) {
                        String str2 = ((zd2.v0) liveStartUIC2.c(zd2.v0.class)).f444185n;
                        String string = appCompatActivity.getResources().getString(R.string.e3u);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        String string2 = appCompatActivity.getResources().getString(R.string.e3l);
                        kotlin.jvm.internal.o.f(string2, "getString(...)");
                        bVar2.showTipWithBlurBgAction(str2, string, string2, new ee2.p2(liveStartUIC2));
                    }
                } else {
                    td2.b bVar3 = liveStartUIC2.f389178c;
                    if (bVar3 != null) {
                        String str3 = ((zd2.v0) liveStartUIC2.c(zd2.v0.class)).f444185n;
                        String string3 = appCompatActivity.getResources().getString(R.string.d4j);
                        kotlin.jvm.internal.o.f(string3, "getString(...)");
                        bVar3.showBlurBgWithTimeCount(str3, string3);
                    }
                }
            } else if (ah0.v.y(((zd2.v0) liveStartUIC2.c(zd2.v0.class)).W1, 32)) {
                td2.b bVar4 = liveStartUIC2.f389178c;
                if (bVar4 != null) {
                    String str4 = ((zd2.v0) liveStartUIC2.c(zd2.v0.class)).f444185n;
                    String string4 = appCompatActivity.getResources().getString(R.string.dod);
                    kotlin.jvm.internal.o.f(string4, "getString(...)");
                    bVar4.showTipWithBlurBg(str4, string4);
                }
                com.tencent.mm.plugin.finder.live.plugin.n6 n6Var4 = liveStartUIC2.f220718y;
                if (n6Var4 != null) {
                    n6Var4.K0(8);
                }
                a80 a80Var2 = liveStartUIC2.f220716w;
                if (a80Var2 != null) {
                    a80Var2.K0(8);
                }
                v40 v40Var2 = liveStartUIC2.f220715v;
                if (v40Var2 != null) {
                    v40Var2.K0(8);
                }
                av avVar3 = liveStartUIC2.f220714u;
                if (avVar3 != null) {
                    avVar3.K0(8);
                }
                vf vfVar3 = liveStartUIC2.f220706o;
                if (vfVar3 != null) {
                    vfVar3.K0(8);
                }
                cz czVar2 = liveStartUIC2.f220713t;
                if (czVar2 != null) {
                    czVar2.K0(8);
                }
                se2.n nVar2 = liveStartUIC2.I;
                if (nVar2 != null) {
                    nVar2.K0(8);
                }
                cp2.k0 k0Var2 = liveStartUIC2.K;
                if (k0Var2 != null) {
                    k0Var2.K0(8);
                }
                com.tencent.mm.plugin.finder.live.plugin.s3 s3Var3 = liveStartUIC2.V;
                if (s3Var3 != null) {
                    s3Var3.K0(8);
                }
                x00 x00Var2 = liveStartUIC2.W;
                if (x00Var2 != null) {
                    x00Var2.K0(8);
                }
                com.tencent.mm.plugin.finder.live.plugin.ka kaVar2 = liveStartUIC2.Y;
                if (kaVar2 != null) {
                    kaVar2.K0(8);
                }
                v10 v10Var2 = liveStartUIC2.Z;
                if (v10Var2 != null) {
                    v10Var2.K0(8);
                }
                com.tencent.mm.plugin.finder.live.plugin.j5 j5Var2 = liveStartUIC2.f220684a0;
                if (j5Var2 != null) {
                    j5Var2.K0(8);
                }
                com.tencent.mm.plugin.finder.live.plugin.q5 q5Var2 = liveStartUIC2.f220686c0;
                if (q5Var2 != null) {
                    q5Var2.K0(8);
                }
                com.tencent.mm.plugin.finder.live.plugin.h8 h8Var2 = liveStartUIC2.f220685b0;
                if (h8Var2 != null) {
                    h8Var2.K0(8);
                }
                com.tencent.mm.plugin.finder.live.plugin.sa saVar3 = liveStartUIC2.f220695i0;
                if (saVar3 != null) {
                    saVar3.K0(8);
                }
            } else if (ah0.v.y(((zd2.v0) liveStartUIC2.c(zd2.v0.class)).W1, 65536)) {
                com.tencent.mm.plugin.finder.live.plugin.s3 s3Var4 = liveStartUIC2.V;
                String strV1 = s3Var4 != null ? s3Var4.v1(15) : null;
                rg1 rg1Var = (rg1) ((zd2.v0) liveStartUIC2.c(zd2.v0.class)).f444120a4.get(15);
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Cd(yc2.m4.f434133e, "", 0, strV1, rg1Var != null ? rg1Var.getString(2) : null, rg1Var != null ? rg1Var.getString(1) : null);
                String string5 = bundle != null ? bundle.getString("PARAM_FINDER_LIVE_SING_SONG_NAME") : null;
                String string6 = bundle != null ? bundle.getString("PARAM_FINDER_LIVE_LINK_USERNAME") : null;
                String string7 = bundle != null ? bundle.getString("PARAM_FINDER_LIVE_LINK_NICKNAME") : null;
                String string8 = bundle != null ? bundle.getString("PARAM_FINDER_LIVE_LINK_AVATAR") : null;
                com.tencent.mm.sdk.platformtools.m2.j(liveStartUIC2.f220690g, "UI_STATE_GIFT targetUsername:" + string6 + " targetNickname:" + string7 + " targetAvatar:" + string8, null);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(string6)) {
                    si siVar = new si(string6, string7, string8);
                    rk rkVar = liveStartUIC2.N;
                    if (rkVar != null) {
                        rk.H1(rkVar, siVar, string5, null, 4, null);
                    }
                } else if (com.tencent.mm.sdk.platformtools.x8.K0(string5)) {
                    rk rkVar2 = liveStartUIC2.N;
                    if (rkVar2 != null) {
                        rk.H1(rkVar2, null, null, null, 7, null);
                    }
                } else {
                    rk rkVar3 = liveStartUIC2.N;
                    if (rkVar3 != null) {
                        rk.H1(rkVar3, null, string5, null, 5, null);
                    }
                }
            }
            com.tencent.mm.plugin.finder.live.plugin.l3 l3Var2 = getLiveEndUIC().f220618h;
            if (l3Var2 != null) {
                l3Var2.K0(8);
            }
        } else if (((zd2.v0) business(zd2.v0.class)).T4()) {
            k0.hideLoadingLayer$default(this, false, 1, null);
            getLivePrepareUIC().getClass();
            ee2.r2 liveStartUIC3 = getLiveStartUIC();
            k70 k70Var3 = liveStartUIC3.f220696j;
            if (k70Var3 != null) {
                k70Var3.K0(8);
            }
            za0 za0Var4 = liveStartUIC3.f220698k;
            if (za0Var4 != null) {
                za0Var4.K0(8);
            }
            sg sgVar4 = liveStartUIC3.f220700l;
            if (sgVar4 != null) {
                sgVar4.K0(8);
            }
            vf vfVar4 = liveStartUIC3.f220706o;
            if (vfVar4 != null) {
                vfVar4.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.d5 d5Var = liveStartUIC3.f220710q;
            if (d5Var != null) {
                d5Var.K0(8);
            }
            a60 a60Var3 = liveStartUIC3.f220708p;
            if (a60Var3 != null) {
                a60Var3.K0(8);
            }
            yw ywVar = liveStartUIC3.f220711r;
            if (ywVar != null) {
                ywVar.K0(8);
            }
            bu buVar = liveStartUIC3.f220712s;
            if (buVar != null) {
                buVar.K0(8);
            }
            cz czVar3 = liveStartUIC3.f220713t;
            if (czVar3 != null) {
                czVar3.K0(8);
            }
            v40 v40Var3 = liveStartUIC3.f220715v;
            if (v40Var3 != null) {
                v40Var3.K0(8);
            }
            a80 a80Var3 = liveStartUIC3.f220716w;
            if (a80Var3 != null) {
                a80Var3.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.o5 o5Var6 = liveStartUIC3.f220694i;
            if (o5Var6 != null) {
                o5Var6.K0(8);
            }
            av avVar4 = liveStartUIC3.f220714u;
            if (avVar4 != null) {
                avVar4.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.n6 n6Var5 = liveStartUIC3.f220718y;
            if (n6Var5 != null) {
                n6Var5.K0(8);
            }
            pb0 pb0Var2 = liveStartUIC3.f220717x;
            if (pb0Var2 != null) {
                pb0Var2.K0(8);
            }
            hv hvVar2 = liveStartUIC3.E;
            if (hvVar2 != null) {
                hvVar2.K0(8);
            }
            ev evVar3 = liveStartUIC3.F;
            if (evVar3 != null) {
                evVar3.K0(8);
            }
            ev evVar4 = liveStartUIC3.G;
            if (evVar4 != null) {
                evVar4.K0(8);
            }
            re2.f fVar2 = liveStartUIC3.H;
            if (fVar2 != null) {
                fVar2.K0(8);
            }
            se2.n nVar3 = liveStartUIC3.I;
            if (nVar3 != null) {
                nVar3.K0(8);
            }
            cp2.e eVar2 = liveStartUIC3.f220683J;
            if (eVar2 != null) {
                eVar2.K0(8);
            }
            cp2.k0 k0Var3 = liveStartUIC3.K;
            if (k0Var3 != null) {
                k0Var3.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.w0 w0Var2 = liveStartUIC3.L;
            if (w0Var2 != null) {
                w0Var2.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.y0 y0Var2 = liveStartUIC3.M;
            if (y0Var2 != null) {
                y0Var2.K0(8);
            }
            ni niVar2 = liveStartUIC3.U;
            if (niVar2 != null) {
                niVar2.K0(8);
            }
            ll llVar2 = liveStartUIC3.O;
            if (llVar2 != null) {
                llVar2.K0(8);
            }
            ul ulVar2 = liveStartUIC3.P;
            if (ulVar2 != null) {
                ulVar2.K0(8);
            }
            kn knVar2 = liveStartUIC3.S;
            if (knVar2 != null) {
                knVar2.K0(8);
            }
            no noVar2 = liveStartUIC3.T;
            if (noVar2 != null) {
                noVar2.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.s3 s3Var5 = liveStartUIC3.V;
            if (s3Var5 != null) {
                s3Var5.K0(8);
            }
            x00 x00Var3 = liveStartUIC3.W;
            if (x00Var3 != null) {
                x00Var3.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.ka kaVar3 = liveStartUIC3.Y;
            if (kaVar3 != null) {
                kaVar3.K0(8);
            }
            v10 v10Var3 = liveStartUIC3.Z;
            if (v10Var3 != null) {
                v10Var3.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.h8 h8Var3 = liveStartUIC3.f220685b0;
            if (h8Var3 != null) {
                h8Var3.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.v9 v9Var2 = liveStartUIC3.f220691g0;
            if (v9Var2 != null) {
                v9Var2.K0(8);
            }
            a50 a50Var2 = liveStartUIC3.f220701l0;
            if (a50Var2 != null) {
                a50Var2.K0(8);
            }
            iv ivVar2 = liveStartUIC3.X;
            if (ivVar2 != null) {
                ivVar2.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.j5 j5Var3 = liveStartUIC3.f220684a0;
            if (j5Var3 != null) {
                j5Var3.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.q5 q5Var3 = liveStartUIC3.f220686c0;
            if (q5Var3 != null) {
                q5Var3.K0(8);
            }
            eh ehVar2 = liveStartUIC3.f220687d0;
            if (ehVar2 != null) {
                ehVar2.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.l3 l3Var3 = getLiveEndUIC().f220618h;
            if (l3Var3 != null) {
                l3Var3.K0(8);
            }
        }
        super.applyState(i16, z16, i17, z17, bundle);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void bindData(xd2.m data) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        super.bindData(data);
        if (di0.b.T1 == null) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.LiveCoreSecondaryDevice", "createInstance", new Object[0]);
            di0.b.T1 = new di0.b();
        }
        di0.b bVar = di0.b.T1;
        kotlin.jvm.internal.o.d(bVar);
        setLiveCore(bVar);
        ei0.v0 liveCore = getLiveCore();
        if (liveCore != null) {
            liveCore.w0(1);
        }
        getLivePrepareUIC().e(this);
        getLiveStartUIC().e(this);
        getLiveEndUIC().e(this);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void callbackSEIData(int i16, mz3 mz3Var) {
        td2.b bVar;
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        r82.o2 o2Var;
        ee2.r2 liveStartUIC = getLiveStartUIC();
        if (liveStartUIC == null || i16 != 35 || mz3Var == null || (bVar = liveStartUIC.f389178c) == null || (data = bVar.getData()) == null || (liveRoomControllerStore = data.f422692f) == null || (o2Var = (r82.o2) liveRoomControllerStore.controller(r82.o2.class)) == null) {
            return;
        }
        o2Var.p4(mz3Var);
    }

    public final di5.a getLiveMessageCallback() {
        return this.f110401i;
    }

    @Override // td2.b, com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public int getLiveRole() {
        return 1;
    }

    public final di5.a getLiveSlowMessageCallback() {
        return this.f110402m;
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public int getRelativeLayoutId() {
        return R.layout.amz;
    }

    public final String getTAG() {
        return this.f110400h;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public ei0.v0 getTRTCLiveCore() {
        return getLiveCore();
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void mount() {
        super.mount();
        xi0.h hVar = xi0.h.f423953a;
        hVar.c(name(), this.f110401i);
        hVar.d(name(), this.f110402m);
        rg0.j1.n().f345592b.a(3861, this);
        rg0.j1.n().f345592b.a(3603, this);
        ((r62.l) business(r62.l.class)).B3();
    }

    @Override // dj0.a
    public String name() {
        return y1.class.getSimpleName();
    }

    @Override // xi0.g
    public void onAcceptLiveMic(xi0.a info) {
        kotlin.jvm.internal.o.g(info, "info");
        com.tencent.mm.sdk.platformtools.m2.j(this.f110400h, "onAcceptLiveMic acceptInfo:" + info, null);
        com.tencent.mm.plugin.finder.live.plugin.s3 s3Var = getLiveStartUIC().V;
        if (s3Var != null) {
            s3Var.C1();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1005) {
            if (i17 == -1) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                yc2.h0.f433913i.T.f434261n++;
                return;
            }
            return;
        }
        if (i16 == 1006) {
            if (i17 == -1) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                yc2.h0.f433913i.T.f434260m++;
                return;
            }
            return;
        }
        if (i16 != 1012) {
            if (i16 == 1013 && i17 == 1000) {
                String stringExtra = intent != null ? intent.getStringExtra("ACTIVITY_RESULT_REMOVE_NOTICE_KEY") : null;
                aj0.b bVar = aj0.b.B2;
                Bundle bundle = new Bundle();
                bundle.putString("KEY_FINDER_NOTICE_DELED_ID", stringExtra);
                statusChange(bVar, bundle);
                return;
            }
            return;
        }
        if (i17 == -1) {
            aj0.b bVar2 = aj0.b.B2;
            Bundle bundle2 = new Bundle();
            byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("KEY_FINDER_LIVE_NOTICE_INFO") : null;
            lx1 lx1Var = new lx1();
            lx1Var.set(0, 1);
            lx1Var.set(1, 1);
            lx1Var.set(2, new com.tencent.mm.protobuf.g(byteArrayExtra));
            bundle2.putByteArray("KEY_FINDER_NOTICE_ITEM", lx1Var.toByteArray());
            statusChange(bVar2, bundle2);
            aj0.c.e(this, aj0.b.A2, null, 2, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public boolean onBackPress() {
        boolean zOnBackPress = super.onBackPress();
        if (!zOnBackPress) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf(qaVar, 13L, "", null, 4, null);
            yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            h0Var.Sa(yc2.h0.f433913i.f433938J);
        }
        return zOnBackPress;
    }

    @Override // xi0.g
    public void onBattleApply() {
    }

    @Override // xi0.g
    public void onBattleClose() {
    }

    @Override // xi0.g
    public void onBattleDismiss() {
        com.tencent.mm.plugin.finder.live.plugin.sa saVar = getLiveStartUIC().f220695i0;
        if (saVar != null) {
            saVar.A1();
        }
    }

    @Override // xi0.g
    public void onBattleEnd() {
        td2.b bVar = getLiveStartUIC().f389178c;
        if (bVar != null) {
            aj0.c.e(bVar, aj0.b.f3761g4, null, 2, null);
        }
    }

    @Override // xi0.g
    public void onBattleStart() {
        td2.b bVar = getLiveStartUIC().f389178c;
        if (bVar != null) {
            aj0.c.e(bVar, aj0.b.f3757f4, null, 2, null);
        }
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public void onCallStateChanged(int i16, String incomingNumber) {
        vh0.p pVar;
        kotlin.jvm.internal.o.g(incomingNumber, "incomingNumber");
        String str = this.f110400h;
        StringBuilder sb6 = new StringBuilder("onCallStateChanged state:");
        sb6.append(i16);
        sb6.append(", isFloatMode:");
        ei0.v0 liveCore = getLiveCore();
        sb6.append((liveCore == null || (pVar = liveCore.D) == null) ? null : Boolean.valueOf(pVar.f()));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (i16 != 2) {
            return;
        }
        setManualClosed(true);
        aj0.c.e(this, aj0.b.f3788o, null, 2, null);
    }

    @Override // xi0.g
    public void onCloseLiveMic(xi0.f info) {
        kotlin.jvm.internal.o.g(info, "info");
        com.tencent.mm.sdk.platformtools.m2.j(this.f110400h, "onCloseLiveMic closeInfo:" + info + " curLinkMicUser:" + ((zd2.d4) business(zd2.d4.class)).V3() + " audienceLinkMicUserList:" + ((zd2.d4) business(zd2.d4.class)).f443714w, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:1002:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x0087  */
    @Override // com.tencent.mm.plugin.finder.live.view.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLiveEventCallback(int r26, android.os.Bundle r27) {
        /*
            Method dump skipped, instructions count: 2069
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.y1.onLiveEventCallback(int, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f110400h, "onSceneEnd errType:" + i16 + ", errCode:" + i17 + ", scene:" + n1Var, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void pause() {
        super.pause();
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void release() {
        vh0.p pVar;
        vh0.p pVar2;
        com.tencent.mm.sdk.platformtools.m2.j(this.f110400h, "release", null);
        zb2.h.f443361h = null;
        ee2.r2 liveStartUIC = getLiveStartUIC();
        liveStartUIC.h();
        liveStartUIC.f220709p0.d();
        boolean z16 = false;
        liveStartUIC.f220703m0 = false;
        liveStartUIC.f220705n0 = false;
        xi0.h.f423953a.e();
        qb2.sc.f334915a.b();
        rg0.j1.n().f345592b.s(3861, this);
        rg0.j1.n().f345592b.s(3603, this);
        if (!((zd2.v0) business(zd2.v0.class)).O4) {
            ei0.v0 liveCore = getLiveCore();
            if (liveCore != null && (pVar = liveCore.D) != null && !pVar.f()) {
                z16 = true;
            }
            if (!z16 || getMiniWinPermission() || getFinishActivityNotReleaseLive()) {
                return;
            }
            if (!((zd2.v0) business(zd2.v0.class)).f444186n2) {
                qb2.nc.Q(qb2.nc.f334681a, "secRelease_2", false, getMiniWinPermission(), Boolean.FALSE, getFinishActivityNotReleaseLive(), 2, null);
            }
            ei0.v0 liveCore2 = getLiveCore();
            if (liveCore2 != null) {
                liveCore2.m0();
                return;
            }
            return;
        }
        if (((zd2.v0) business(zd2.v0.class)).f444239w1) {
            if (((zd2.v0) business(zd2.v0.class)).S4) {
                qw2.s1 s1Var = (qw2.s1) bv4.n0.c(qw2.s1.class);
                Context context = getContext();
                String string = ((zd2.v0) business(zd2.v0.class)).Q4;
                if (string == null && (string = ((zd2.x0) business(zd2.x0.class)).f444317q.getString(22)) == null) {
                    string = "";
                }
                int i16 = ((zd2.v0) business(zd2.v0.class)).R4;
                Boolean bool = Boolean.FALSE;
                ((qw2.g1) s1Var).ga(context, string, i16, bool, bool, Long.valueOf(((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0)));
            }
            qb2.nc.Q(qb2.nc.f334681a, "secRelease_1", false, getMiniWinPermission(), null, getFinishActivityNotReleaseLive(), 10, null);
            ei0.v0 liveCore3 = getLiveCore();
            if (((liveCore3 == null || (pVar2 = liveCore3.D) == null || pVar2.f()) ? false : true) && !getMiniWinPermission() && !getFinishActivityNotReleaseLive()) {
                xi0.k.f423962a = null;
                ei0.v0 liveCore4 = getLiveCore();
                if (liveCore4 != null) {
                    liveCore4.m0();
                }
            }
        }
        ei0.v0 liveCore5 = getLiveCore();
        ni0.s sVar = liveCore5 instanceof ni0.s ? (ni0.s) liveCore5 : null;
        if (sVar != null) {
            sVar.O0(false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void resume() throws JSONException {
        vh0.p pVar;
        ul0 ul0Var;
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        vh0.p pVar2;
        super.resume();
        ee2.r2 liveStartUIC = getLiveStartUIC();
        ei0.v0 v0Var = liveStartUIC.f389180e;
        if ((v0Var == null || (pVar2 = v0Var.D) == null || pVar2.f381727a) ? false : true) {
            ((rd5.t0) rd5.t0.f344539d).h(rd.f334876d, "Finder.LiveExceptionMonitor");
            ei0.v0 v0Var2 = liveStartUIC.f389180e;
            if (v0Var2 != null) {
                v0Var2.e0();
            }
            td2.b bVar = liveStartUIC.f389178c;
            if (bVar != null && (data = bVar.getData()) != null && (liveRoomControllerStore = data.f422692f) != null) {
                d72.y.f208552a.e(liveRoomControllerStore);
            }
        } else if (v0Var != null && (pVar = v0Var.D) != null) {
            pVar.f381727a = false;
        }
        ni niVar = liveStartUIC.U;
        if (niVar != null) {
            niVar.onResume();
        }
        com.tencent.mm.plugin.finder.live.plugin.v5 v5Var = liveStartUIC.R;
        if (v5Var != null) {
            v5Var.onResume();
        }
        ev evVar = liveStartUIC.F;
        if (evVar != null) {
            evVar.onResume();
        }
        ev evVar2 = liveStartUIC.G;
        if (evVar2 != null) {
            evVar2.onResume();
        }
        ((r62.p) liveStartUIC.c(r62.p.class)).A3();
        v40 v40Var = liveStartUIC.f220715v;
        if (v40Var == null || (ul0Var = v40Var.f108632u) == null) {
            return;
        }
        ul0Var.onResume();
    }

    public final void setLiveMessageCallback(di5.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        this.f110401i = aVar;
    }

    public final void setLiveSlowMessageCallback(di5.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        this.f110402m = aVar;
    }

    public final void setTAG(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f110400h = str;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void start() {
        super.start();
        ee2.r2 liveStartUIC = getLiveStartUIC();
        sg sgVar = liveStartUIC.f220700l;
        if (sgVar != null && sgVar.u0() == 0) {
            com.tencent.mm.sdk.platformtools.e4 e4Var = liveStartUIC.f220709p0;
            e4Var.d();
            e4Var.c(1000L, 1000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:542:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:644:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:670:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:823:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:846:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:848:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:851:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:860:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:863:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:871:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:982:0x07e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r4v18, types: [n82.b] */
    /* JADX WARN: Type inference failed for: r4v27, types: [n82.b] */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v63 */
    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void statusChange(aj0.b r50, android.os.Bundle r51) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.y1.statusChange(aj0.b, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void stop() {
        super.stop();
        getLiveStartUIC().h();
    }
}
