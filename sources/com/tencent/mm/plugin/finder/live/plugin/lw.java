package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.th1;

/* loaded from: classes3.dex */
public final class lw implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yw f107371d;

    public lw(yw ywVar) {
        this.f107371d = ywVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        FinderContact finderContact;
        FinderContact finderContact2;
        String username;
        FinderContact finderContact3;
        String username2;
        qb2.dd ddVarV0;
        FinderContact finderContact4;
        String username3;
        FinderContact finderContact5;
        String username4;
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        yw ywVar = this.f107371d;
        int i17 = ywVar.f109180u;
        String str = "";
        boolean z16 = true;
        if (numValueOf != null && numValueOf.intValue() == i17) {
            yw.s1(ywVar, false);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = ywVar.W;
            if (i1Var != null) {
                i1Var.t();
            }
            if (ywVar.f109174p.getLiveRole() == 1) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                yc2.h4 h4Var = yc2.h0.f433913i;
                h4Var.T.f434266s++;
                JSONObject jSONObject = new JSONObject();
                yc2.u2[] u2VarArr = yc2.u2.f434605d;
                String strValueOf = String.valueOf(2);
                th1 th1Var = ywVar.V;
                if (th1Var != null && (finderContact5 = (FinderContact) th1Var.getCustom(0)) != null && (username4 = finderContact5.getUsername()) != null) {
                    str = username4;
                }
                jSONObject.put(strValueOf, str);
                yc2.i4 i4Var = yc2.i4.f434006i;
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                if (h4Var.W) {
                    i4Var = yc2.i4.f434009n;
                }
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.L6((pp2.qa) mVarC, i4Var, jSONObject.toString(), null, 4, null);
                return;
            }
            return;
        }
        int i18 = ywVar.f109181v;
        if (numValueOf != null && numValueOf.intValue() == i18) {
            yw.s1(ywVar, true);
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = ywVar.W;
            if (i1Var2 != null) {
                i1Var2.t();
            }
            if (ywVar.f109174p.getLiveRole() == 1) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                yc2.h4 h4Var2 = yc2.h0.f433913i;
                h4Var2.T.f434267t++;
                JSONObject jSONObject2 = new JSONObject();
                yc2.u2[] u2VarArr2 = yc2.u2.f434605d;
                String strValueOf2 = String.valueOf(3);
                th1 th1Var2 = ywVar.V;
                if (th1Var2 != null && (finderContact4 = (FinderContact) th1Var2.getCustom(0)) != null && (username3 = finderContact4.getUsername()) != null) {
                    str = username3;
                }
                jSONObject2.put(strValueOf2, str);
                yc2.i4 i4Var2 = yc2.i4.f434006i;
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                if (h4Var2.W) {
                    i4Var2 = yc2.i4.f434009n;
                }
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                pp2.qa.L6((pp2.qa) mVarC2, i4Var2, jSONObject2.toString(), null, 4, null);
                return;
            }
            return;
        }
        int i19 = ywVar.f109182w;
        if (numValueOf != null && numValueOf.intValue() == i19) {
            kw kwVar = new kw(ywVar);
            if (ywVar.X == null) {
                com.tencent.mm.ui.widget.dialog.i1 i1Var3 = new com.tencent.mm.ui.widget.dialog.i1(ywVar.R0().getContext(), 1, true);
                ywVar.X = i1Var3;
                i1Var3.L1 = true;
                ViewGroup viewGroup = ywVar.f3734d;
                View viewInflate = View.inflate(viewGroup.getContext(), R.layout.bqn, null);
                ((TextView) viewInflate.findViewById(R.id.i77)).setText(viewGroup.getContext().getString(R.string.e7m));
                com.tencent.mm.ui.widget.dialog.i1 i1Var4 = ywVar.X;
                if (i1Var4 != null) {
                    i1Var4.r(viewInflate, false);
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var5 = ywVar.X;
                if (i1Var5 != null) {
                    i1Var5.p(vv.f108774d);
                }
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var6 = ywVar.X;
            if (i1Var6 != null) {
                i1Var6.s(true);
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var7 = ywVar.X;
            if (i1Var7 != null) {
                i1Var7.o(null);
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var8 = ywVar.X;
            if (i1Var8 != null) {
                i1Var8.f198461i = new wv(R.color.f36152wd, ywVar, R.string.e7k);
            }
            if (i1Var8 != null) {
                i1Var8.f198469q = new xv(ywVar, kwVar);
            }
            if (i1Var8 != null) {
                i1Var8.p(new yv(ywVar));
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var9 = ywVar.X;
            if (i1Var9 != null) {
                i1Var9.u();
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var10 = ywVar.W;
            if (i1Var10 != null) {
                i1Var10.t();
                return;
            }
            return;
        }
        int i26 = ywVar.f109183x;
        if (numValueOf != null && numValueOf.intValue() == i26) {
            th1 th1Var3 = ywVar.V;
            if (th1Var3 != null && (finderContact3 = (FinderContact) th1Var3.getCustom(0)) != null && (username2 = finderContact3.getUsername()) != null && (ddVarV0 = ywVar.V0()) != null) {
                Context context = ywVar.R0().getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                ((qb2.e4) ddVarV0).G(context, ((zd2.x0) ((zd2.v0) ywVar.P0(zd2.v0.class)).business(zd2.x0.class)).f444317q.getLong(0), username2, 0L, 62);
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var11 = ywVar.W;
            if (i1Var11 != null) {
                i1Var11.t();
            }
            if (ywVar.f109174p.getLiveRole() == 1) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                yc2.h4 h4Var3 = yc2.h0.f433913i;
                h4Var3.T.f434263p++;
                JSONObject jSONObject3 = new JSONObject();
                yc2.u2[] u2VarArr3 = yc2.u2.f434605d;
                String strValueOf3 = String.valueOf(4);
                th1 th1Var4 = ywVar.V;
                if (th1Var4 != null && (finderContact2 = (FinderContact) th1Var4.getCustom(0)) != null && (username = finderContact2.getUsername()) != null) {
                    str = username;
                }
                jSONObject3.put(strValueOf3, str);
                yc2.i4 i4Var3 = yc2.i4.f434006i;
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                if (h4Var3.W) {
                    i4Var3 = yc2.i4.f434009n;
                }
                bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                pp2.qa.L6((pp2.qa) mVarC3, i4Var3, jSONObject3.toString(), null, 4, null);
                return;
            }
            return;
        }
        int i27 = ywVar.f109185y;
        if (numValueOf == null || numValueOf.intValue() != i27) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var12 = ywVar.W;
            if (i1Var12 != null) {
                i1Var12.t();
                return;
            }
            return;
        }
        th1 th1Var5 = ywVar.V;
        String username5 = (th1Var5 == null || (finderContact = (FinderContact) th1Var5.getCustom(0)) == null) ? null : finderContact.getUsername();
        if (username5 != null) {
            ywVar.getClass();
            if (username5.length() != 0) {
                z16 = false;
            }
        }
        String str2 = ywVar.f109176q;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "goToFinderProfile finderUsername:" + username5, null);
            return;
        }
        if (ywVar.f109174p.getLiveRole() == 0) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ad(yc2.m4.f434146u, "", 0);
        }
        boolean zV0 = ywVar.v0();
        com.tencent.mm.sdk.platformtools.m2.j(str2, "goToFinderProfile isLandscape:" + zV0, null);
        if (zV0) {
            Bundle bundle = new Bundle();
            bundle.putString(ywVar.f109178s, username5);
            i.q1(ywVar, ywVar.f109177r, bundle, 0, 4, null);
            return;
        }
        qb2.d4 d4Var = qb2.d4.f334257a;
        Context context2 = ywVar.R0().getContext();
        tb2.e eVarS0 = ywVar.S0();
        Context context3 = ywVar.R0().getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        qb2.d4.k(d4Var, context2, eVarS0, false, username5, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar.a((AppCompatActivity) context3).c(pp2.k9.class))).J3(), false, null, 96, null);
    }
}
