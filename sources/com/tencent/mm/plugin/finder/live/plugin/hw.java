package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import wq4.th1;

/* loaded from: classes3.dex */
public final class hw extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yw f106914d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw(yw ywVar) {
        super(1);
        this.f106914d = ywVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String username;
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        FinderContact finderContact4;
        FinderContact finderContact5;
        String username2;
        FinderContact finderContact6;
        FinderContact finderContact7;
        String username3;
        FinderContact finderContact8;
        th1 th1Var = (th1) obj;
        Object obj2 = null;
        if (this.f106914d.t1()) {
            if (this.f106914d.f109174p.getLiveRole() == 0) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ad(yc2.m4.f434143r, "", 0);
            }
            this.f106914d.V = th1Var;
            boolean zD2 = md2.k4.f304092a.d2((th1Var == null || (finderContact5 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact5.getUsername());
            int integer = th1Var != null ? th1Var.getInteger(7) : 1;
            String str = this.f106914d.f109176q;
            StringBuilder sb6 = new StringBuilder("itemClick username:");
            th1 th1Var2 = this.f106914d.V;
            sb6.append((th1Var2 == null || (finderContact4 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact4.getUsername());
            sb6.append(", nickname:");
            th1 th1Var3 = this.f106914d.V;
            sb6.append((th1Var3 == null || (finderContact3 = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact3.getNickname());
            sb6.append(", disableComment:");
            th1 th1Var4 = this.f106914d.V;
            sb6.append(th1Var4 != null ? Integer.valueOf(th1Var4.getInteger(2)) : null);
            sb6.append(",isMySelf:");
            sb6.append(zD2);
            sb6.append(",userRoleType:");
            sb6.append(integer);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            if (this.f106914d.t1()) {
                th1 th1Var5 = this.f106914d.V;
                String username4 = (th1Var5 == null || (finderContact2 = (FinderContact) th1Var5.getCustom(0)) == null) ? null : finderContact2.getUsername();
                if ((username4 == null || username4.length() == 0) == false && integer != 4) {
                    this.f106914d.v1(2, th1Var != null ? Integer.valueOf(th1Var.getInteger(7)) : null);
                    yw ywVar = this.f106914d;
                    th1 th1Var6 = ywVar.V;
                    if (th1Var6 == null || (finderContact = (FinderContact) th1Var6.getCustom(0)) == null || (username = finderContact.getUsername()) == null) {
                        username = "";
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("PARAM_MEMBERS_PROFILE_USERNAME", username);
                    bundle.putBoolean("PARAM_MEMBERS_PROFILE_NEED_NOTIFY_CLOSE", false);
                    bundle.putInt("PARAM_MEMBERS_PROFILE_SOURCE_TYPE", 1);
                    aj0.b bVar = aj0.b.f3794p1;
                    aj0.c cVar = ywVar.f109174p;
                    cVar.statusChange(bVar, bundle);
                    LiveBottomSheetPanel.b(ywVar.H, null, 1, null);
                    if (cVar.getLiveRole() == 1) {
                        ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ad(yc2.i3.f433987f);
                    }
                }
            } else if (!zD2) {
                this.f106914d.v1(2, th1Var != null ? Integer.valueOf(th1Var.getInteger(7)) : null);
                yw ywVar2 = this.f106914d;
                if (ywVar2.W == null) {
                    ywVar2.W = new com.tencent.mm.ui.widget.dialog.i1(ywVar2.R0().getContext(), 1, false);
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var = ywVar2.W;
                if (i1Var != null) {
                    i1Var.s(true);
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var2 = ywVar2.W;
                if (i1Var2 != null) {
                    i1Var2.f198461i = new vw(ywVar2, integer);
                }
                if (i1Var2 != null) {
                    i1Var2.f198469q = ywVar2.Z;
                }
                if (i1Var2 != null) {
                    i1Var2.p(new ww(ywVar2));
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var3 = ywVar2.W;
                if (i1Var3 != null) {
                    i1Var3.u();
                }
                if (integer == 3) {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ad(yc2.m4.f434145t, "", 0);
                }
            }
        } else {
            if (md2.k4.f304092a.d2((th1Var == null || (finderContact8 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact8.getUsername()) || ((zd2.v0) this.f106914d.P0(zd2.v0.class)).f444251y) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f106914d.f109176q, "Clicked member is myself or visitorAnoymous. Do not go to profile", null);
            } else {
                if (th1Var != null && th1Var.getInteger(7) == 3) {
                    FinderContact finderContact9 = (FinderContact) th1Var.getCustom(0);
                    if (finderContact9 != null && (username3 = finderContact9.getUsername()) != null) {
                        yw ywVar3 = this.f106914d;
                        qb2.d4 d4Var = qb2.d4.f334257a;
                        Context context = ywVar3.R0().getContext();
                        tb2.e eVarS0 = ywVar3.S0();
                        Context context2 = ywVar3.R0().getContext();
                        kotlin.jvm.internal.o.f(context2, "getContext(...)");
                        d05.z zVar = d05.z.f207384a;
                        if (!(context2 instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        qb2.d4.k(d4Var, context, eVarS0, false, username3, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar.a((AppCompatActivity) context2).c(pp2.k9.class))).J3(), false, null, 96, null);
                    }
                } else {
                    this.f106914d.v1(2, th1Var != null ? Integer.valueOf(th1Var.getInteger(7)) : null);
                    Bundle bundle2 = new Bundle();
                    bundle2.putByteArray("PARAM_MEMBERS_PROFILE_CONTACT", th1Var != null ? th1Var.toByteArray() : null);
                    bundle2.putBoolean("PARAM_MEMBERS_PROFILE_NEED_NOTIFY_CLOSE", false);
                    if (th1Var == null || (finderContact7 = (FinderContact) th1Var.getCustom(0)) == null || (username2 = finderContact7.getUsername()) == null) {
                        username2 = "";
                    }
                    bundle2.putString("PARAM_MEMBERS_PROFILE_USERNAME", username2);
                    bundle2.putInt("PARAM_MEMBERS_PROFILE_SOURCE_TYPE", 10);
                    List list = ((zd2.d4) this.f106914d.P0(zd2.d4.class)).f443714w;
                    if (list != null) {
                        synchronized (list) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (kotlin.jvm.internal.o.b(((xd2.p) next).f422721c, (th1Var == null || (finderContact6 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact6.getUsername())) {
                                    obj2 = next;
                                    break;
                                }
                            }
                        }
                        xd2.p pVar = (xd2.p) obj2;
                        if (pVar != null) {
                            String str2 = pVar.f422719a;
                            if (str2 == null) {
                                str2 = "";
                            }
                            bundle2.putString("PARAM_MEMBERS_PROFILE_USER_MIC_ID", str2);
                        }
                    }
                    this.f106914d.f106920g.statusChange(aj0.b.f3794p1, bundle2);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
