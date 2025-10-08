package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderContact;
import org.json.JSONException;
import wq4.th1;

/* loaded from: classes3.dex */
public final class ft extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f106665d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft(bu buVar) {
        super(1);
        this.f106665d = buVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        FinderContact finderContact;
        String username;
        FinderContact finderContact2;
        FinderContact finderContact3;
        FinderContact finderContact4;
        FinderContact finderContact5;
        FinderContact finderContact6;
        String username2;
        FinderContact finderContact7;
        th1 th1Var = (th1) obj;
        bu buVar = this.f106665d;
        boolean zY1 = buVar.y1();
        String str = buVar.f106153r;
        String username3 = null;
        if (zY1) {
            String str2 = "";
            if (buVar.f106151q.getLiveRole() == 0) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ad(yc2.m4.f434143r, "", 0);
            }
            buVar.f106167y0 = th1Var;
            boolean zD2 = md2.k4.f304092a.d2((th1Var == null || (finderContact5 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact5.getUsername());
            int integer = th1Var != null ? th1Var.getInteger(7) : 1;
            StringBuilder sb6 = new StringBuilder("itemClick username:");
            th1 th1Var2 = buVar.f106167y0;
            sb6.append((th1Var2 == null || (finderContact4 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact4.getUsername());
            sb6.append(", nickname:");
            th1 th1Var3 = buVar.f106167y0;
            sb6.append((th1Var3 == null || (finderContact3 = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact3.getNickname());
            sb6.append(", disableComment:");
            th1 th1Var4 = buVar.f106167y0;
            sb6.append(th1Var4 != null ? Integer.valueOf(th1Var4.getInteger(2)) : null);
            sb6.append(",isMySelf:");
            sb6.append(zD2);
            sb6.append(",userRoleType:");
            sb6.append(integer);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            if (buVar.y1()) {
                th1 th1Var5 = buVar.f106167y0;
                if (th1Var5 != null && (finderContact2 = (FinderContact) th1Var5.getCustom(0)) != null) {
                    username3 = finderContact2.getUsername();
                }
                if (username3 != null && username3.length() != 0) {
                    z = false;
                }
                if (!z && integer != 4) {
                    th1 th1Var6 = buVar.f106167y0;
                    if (th1Var6 != null && (finderContact = (FinderContact) th1Var6.getCustom(0)) != null && (username = finderContact.getUsername()) != null) {
                        str2 = username;
                    }
                    bu.v1(buVar, str2);
                }
            } else if (!zD2) {
                bu.u1(buVar, integer);
            }
        } else {
            if (md2.k4.f304092a.d2((th1Var == null || (finderContact7 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact7.getUsername())) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "Clicked member is myself. Do not go to profile", null);
            } else {
                if ((th1Var != null && th1Var.getInteger(7) == 3) && (finderContact6 = (FinderContact) th1Var.getCustom(0)) != null && (username2 = finderContact6.getUsername()) != null) {
                    qb2.d4 d4Var = qb2.d4.f334257a;
                    Context context = buVar.R0().getContext();
                    tb2.e eVarS0 = buVar.S0();
                    Context context2 = buVar.R0().getContext();
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context2 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    qb2.d4.k(d4Var, context, eVarS0, false, username2, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar.a((AppCompatActivity) context2).c(pp2.k9.class))).J3(), false, null, 96, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
