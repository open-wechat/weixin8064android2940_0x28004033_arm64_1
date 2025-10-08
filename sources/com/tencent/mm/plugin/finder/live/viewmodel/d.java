package com.tencent.mm.plugin.finder.live.viewmodel;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderGameLiveAuthUI;
import wq4.fo1;
import wq4.m86;
import wq4.mh5;
import wq4.vr5;
import wq4.yk1;

/* loaded from: classes.dex */
public final class d implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ boolean f110560a;

    /* renamed from: b */
    public final /* synthetic */ g f110561b;

    public d(boolean z16, g gVar) {
        this.f110560a = z16;
        this.f110561b = gVar;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        mh5 mh5Var;
        String string;
        String string2;
        String string3;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        g gVar = this.f110561b;
        if (i16 == 0 && fVar.f66521b == 0) {
            yk1 yk1Var = (yk1) fVar.f66523d;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(yk1Var != null ? yk1Var.getString(1) : null)) {
                String str = "";
                if (!this.f110560a) {
                    if (!gVar.f110654h) {
                        if (gVar.f110655i != null) {
                            ds.r0 r0Var = (ds.r0) bv4.n0.c(ds.r0.class);
                            vr5 vr5Var = gVar.f110655i;
                            String str2 = (vr5Var == null || (mh5Var = (mh5) vr5Var.getCustom(1)) == null || (string = mh5Var.getString(0)) == null) ? "" : string;
                            String str3 = gVar.f110652f;
                            ((cs.s0) r0Var).da(str2, "", str3 == null ? "" : str3, -1, "");
                        } else {
                            m86 m86Var = gVar.f110656m;
                            String string4 = m86Var != null ? m86Var.getString(0) : null;
                            if (string4 != null) {
                                ah0.z.a(np2.b.f313277b, "AUTH_ERROR_2", false, null, null, false, false, null, 124, null);
                                com.tencent.mm.plugin.finder.assist.a8.f96521a.e(-2, string4);
                            }
                        }
                    }
                    gVar.getActivity().finish();
                    return f0Var;
                }
                yk1 yk1Var2 = (yk1) fVar.f66523d;
                String string5 = yk1Var2 != null ? yk1Var2.getString(1) : null;
                if (string5 == null) {
                    string5 = "";
                }
                gVar.getClass();
                gVar.f110652f = string5;
                yk1 yk1Var3 = (yk1) fVar.f66523d;
                if (yk1Var3 == null || (string2 = yk1Var3.getString(4)) == null) {
                    string2 = "";
                }
                m86 m86Var2 = gVar.f110656m;
                if (m86Var2 != null) {
                    m86Var2.set(4, string2);
                }
                StringBuilder sb6 = new StringBuilder("thirdAppInfo authCode:");
                m86 m86Var3 = gVar.f110656m;
                sb6.append(m86Var3 != null ? m86Var3.getString(4) : null);
                String string6 = sb6.toString();
                String str4 = gVar.f110650d;
                com.tencent.mm.sdk.platformtools.m2.j(str4, string6, null);
                StringBuilder sb7 = new StringBuilder("thirdAppInfo platformId:");
                m86 m86Var4 = gVar.f110656m;
                sb7.append(m86Var4 != null ? Integer.valueOf(m86Var4.getInteger(2)) : null);
                sb7.append(", gameUserId:");
                m86 m86Var5 = gVar.f110656m;
                sb7.append(m86Var5 != null ? m86Var5.getString(3) : null);
                com.tencent.mm.sdk.platformtools.m2.j(str4, sb7.toString(), null);
                boolean z16 = gVar.f110654h;
                i62.v vVar = new i62.v(gVar.f110652f, z16 ? 1 : 0, false, null, false, null, 60, null);
                fo1 fo1Var = vVar.f267362u;
                fo1Var.set(6, string2);
                m86 m86Var6 = gVar.f110656m;
                fo1Var.set(8, Integer.valueOf(m86Var6 != null ? m86Var6.getInteger(2) : 0));
                m86 m86Var7 = gVar.f110656m;
                if (m86Var7 != null && (string3 = m86Var7.getString(3)) != null) {
                    str = string3;
                }
                fo1Var.set(9, str);
                if (gVar.f110656m != null) {
                    fo1Var.set(7, 1);
                }
                vVar.q(gVar.getActivity(), gVar.getResources().getString(R.string.f9y), 500L);
                ma5.g gVarJ = vVar.j();
                AppCompatActivity activity = gVar.getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderGameLiveAuthUI");
                gVarJ.m((FinderGameLiveAuthUI) activity);
                gVarJ.K(new c(gVar, z16 ? 1 : 0, string2));
                return gVarJ;
            }
        }
        int i17 = fVar.f66521b;
        String string7 = fVar.f66522c;
        yk1 yk1Var4 = (yk1) fVar.f66523d;
        gVar.getClass();
        StringBuilder sb8 = new StringBuilder("dealError ");
        sb8.append(i17);
        sb8.append(", appid:");
        sb8.append(yk1Var4 != null ? yk1Var4.getString(1) : null);
        com.tencent.mm.sdk.platformtools.m2.j(gVar.f110650d, sb8.toString(), null);
        Activity context = gVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        b bVar = (b) c1VarA;
        switch (i17) {
            case -200118:
                String string8 = gVar.getResources().getString(R.string.l4r);
                kotlin.jvm.internal.o.f(string8, "getString(...)");
                if (string7 == null) {
                    string7 = gVar.getResources().getString(R.string.l4q);
                    kotlin.jvm.internal.o.f(string7, "getString(...)");
                }
                bVar.D3(false, string8, string7);
                break;
            case -200096:
                String string9 = gVar.getResources().getString(R.string.l4p);
                kotlin.jvm.internal.o.f(string9, "getString(...)");
                String string10 = gVar.getResources().getString(R.string.l4o);
                kotlin.jvm.internal.o.f(string10, "getString(...)");
                bVar.D3(false, string9, string10);
                break;
            case -200095:
                String string11 = gVar.getResources().getString(R.string.l4n);
                kotlin.jvm.internal.o.f(string11, "getString(...)");
                String string12 = gVar.getResources().getString(R.string.l4m);
                kotlin.jvm.internal.o.f(string12, "getString(...)");
                bVar.D3(false, string11, string12);
                break;
            case -200093:
                String string13 = gVar.getResources().getString(R.string.gcu);
                kotlin.jvm.internal.o.f(string13, "getString(...)");
                String string14 = com.tencent.mm.plugin.finder.assist.b3.f96532a.h(gVar.getContext(), R.string.l4w, false).toString();
                kotlin.jvm.internal.o.f(string14, "toString(...)");
                bVar.D3(false, string13, string14);
                break;
            case -200091:
                String string15 = gVar.getResources().getString(R.string.l4k);
                kotlin.jvm.internal.o.f(string15, "getString(...)");
                String string16 = gVar.getResources().getString(R.string.l4q);
                kotlin.jvm.internal.o.f(string16, "getString(...)");
                bVar.D3(false, string15, string16);
                break;
            case -200035:
                String string17 = gVar.getResources().getString(R.string.l4l);
                kotlin.jvm.internal.o.f(string17, "getString(...)");
                String string18 = gVar.getResources().getString(R.string.l4q);
                kotlin.jvm.internal.o.f(string18, "getString(...)");
                bVar.D3(false, string17, string18);
                break;
            default:
                String string19 = gVar.getResources().getString(R.string.l4r);
                kotlin.jvm.internal.o.f(string19, "getString(...)");
                String string20 = gVar.getResources().getString(R.string.l4q);
                kotlin.jvm.internal.o.f(string20, "getString(...)");
                bVar.D3(false, string19, string20);
                break;
        }
        gVar.C3();
        bVar.E3();
        if (i17 != -200093) {
            return f0Var;
        }
        View viewFindViewById = bVar.B3().findViewById(R.id.g6a);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((TextView) viewFindViewById).setText(com.tencent.mm.plugin.finder.assist.b3.f96532a.h(gVar.getContext(), R.string.l4w, false));
        return f0Var;
    }
}
