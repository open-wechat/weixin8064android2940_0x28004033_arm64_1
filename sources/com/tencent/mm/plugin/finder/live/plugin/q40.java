package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class q40 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v40 f107925d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.t f107926e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q40(v40 v40Var, qd2.t tVar) {
        super(0);
        this.f107925d = v40Var;
        this.f107926e = tVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        v40 v40Var = this.f107925d;
        sf2.j5 j5Var = ((zd2.c6) v40Var.P0(zd2.c6.class)).f443668w;
        qd2.t tVar = j5Var instanceof qd2.t ? (qd2.t) j5Var : null;
        qd2.t tVar2 = this.f107926e;
        boolean z16 = tVar2 instanceof qd2.t;
        qd2.t tVar3 = z16 ? tVar2 : null;
        if (tVar3 != null) {
            qd2.t tVar4 = z16 ? tVar2 : null;
            boolean z17 = false;
            if (tVar4 != null) {
                tVar4.f335627h = 0;
            }
            if (tVar != null && tVar.f335623d == tVar3.f335623d) {
                long j16 = ((zd2.c6) v40Var.P0(zd2.c6.class)).f443644J;
                sf2.j5 j5Var2 = ((zd2.c6) v40Var.P0(zd2.c6.class)).f443668w;
                qd2.t tVar5 = j5Var2 instanceof qd2.t ? (qd2.t) j5Var2 : null;
                String str = tVar5 != null ? tVar5.f335634r : null;
                long j17 = tVar3.f335623d;
                String str2 = v40Var.f108630s;
                if (j16 == j17 && kotlin.jvm.internal.o.b(tVar3.f335634r, str)) {
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "promoteIdHideByVisitor = " + j16 + ", newPromoteInfo.mPromoteId = " + tVar3.f335623d + ", only update data", null);
                    ((zd2.c6) v40Var.P0(zd2.c6.class)).Q3(tVar3);
                } else {
                    StringBuilder sb6 = new StringBuilder("updatePromoteData curPromoteItem:");
                    ul0 ul0Var = v40Var.f108632u;
                    sb6.append(ul0Var != null ? ul0Var.hashCode() : 0);
                    sb6.append(", promoteData = ");
                    sb6.append(tVar2.f335623d);
                    com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
                    StringBuilder sb7 = new StringBuilder("showBubble: reportExtBuff:");
                    com.tencent.mm.protobuf.g gVar = tVar2.f335635s;
                    sb7.append(gVar != null ? new String(gVar.g(), wk5.c.f393260a) : "");
                    sb7.append(", businessExtBuff:");
                    com.tencent.mm.protobuf.g gVar2 = tVar2.f335636t;
                    sb7.append(gVar2 != null ? new String(gVar2.g(), wk5.c.f393260a) : "");
                    com.tencent.mm.sdk.platformtools.m2.j("kenneth_PromoteReport", sb7.toString(), null);
                    v40Var.D1(tVar2);
                    v40Var.w1(tVar2);
                    ul0 ul0Var2 = v40Var.f108632u;
                    if (ul0Var2 == null) {
                        ul0 ul0VarB1 = v40Var.B1(tVar2);
                        if (ul0VarB1 != null) {
                            ul0VarB1.j(tVar2);
                            v40Var.E1(null);
                            v40Var.x1(ul0VarB1);
                            ViewGroup viewGroup = v40Var.f108634w;
                            if (viewGroup == null) {
                                kotlin.jvm.internal.o.o("promoteBubbleContainer");
                                throw null;
                            }
                            viewGroup.removeAllViews();
                            v40Var.u1(null, ul0VarB1);
                        }
                        v40Var.f108632u = ul0VarB1;
                        z17 = true;
                    } else {
                        ul0Var2.c0(tVar2);
                        v40Var.E1(null);
                    }
                    ((zd2.c6) v40Var.P0(zd2.c6.class)).f443644J = 0L;
                    ((zd2.c6) v40Var.P0(zd2.c6.class)).Q3(tVar2);
                    y62.ct ctVar = (y62.ct) v40Var.T0(y62.ct.class);
                    if (ctVar != null) {
                        ctVar.R3(v40Var);
                    }
                    v40Var.F1();
                    if (z17) {
                        i.a1(v40Var, null, v40Var.f108630s, false, 4, null);
                    }
                    ah0.v.T(1000L, new u40(v40Var));
                }
            } else {
                v40.s1(v40Var, tVar2);
            }
            v40.t1(v40Var);
        }
        return oh5.f0.f319900a;
    }
}
