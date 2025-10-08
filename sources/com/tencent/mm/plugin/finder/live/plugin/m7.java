package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class m7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f107412d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(q7 q7Var) {
        super(0);
        this.f107412d = q7Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        ya2.f fVar;
        ya2.v vVar;
        q7 q7Var = this.f107412d;
        ya2.y yVarB1 = q7Var.B1();
        if (yVarB1 != null && yVarB1.o()) {
            ya2.y yVarB12 = q7Var.B1();
            if (yVarB12 != null && (vVar = yVarB12.f433445v) != null) {
                ya2.y yVar = vVar.f433430a;
                if (yVar.o()) {
                    ya2.r rVarW = yVar.w();
                    rVarW.getClass();
                    ah0.v.V(new ya2.l(rVarW));
                    yVar.x().r("onTimerUpdateData");
                    yVar.f433446w.c();
                }
            }
        } else {
            ya2.h hVarW1 = q7Var.w1();
            if (hVarW1 != null && hVarW1.C()) {
                ya2.h hVarW12 = q7Var.w1();
                if (hVarW12 != null && (fVar = hVarW12.S) != null) {
                    ya2.h hVar = fVar.f433400a;
                    if (hVar.C()) {
                        ya2.j jVarQ = ya2.h.Q(hVar);
                        jVarQ.getClass();
                        ah0.v.V(new ya2.l(jVarQ));
                        ((xa2.f) ((oh5.n) hVar.N).getValue()).r("onTimerUpdateData");
                    }
                }
            } else {
                if (q7Var.A1().o()) {
                    q7Var.A1().x();
                }
                if (q7Var.v1().o()) {
                    q7Var.v1().x();
                }
                if (q7Var.u0() == 0) {
                    q7Var.K1();
                }
                if (q7Var.z1().o()) {
                    q7Var.z1().F();
                }
                if (q7Var.y1().o()) {
                    q7Var.y1().F();
                }
                if (((zd2.d4) q7Var.P0(zd2.d4.class)).Y == null) {
                    oh5.g gVar = q7Var.K;
                    if (((ba2.n) ((oh5.n) gVar).getValue()).o()) {
                        ((ba2.n) ((oh5.n) gVar).getValue()).a();
                    }
                    oh5.g gVar2 = q7Var.f107931J;
                    if (((ba2.n) ((oh5.n) gVar2).getValue()).o()) {
                        ((ba2.n) ((oh5.n) gVar2).getValue()).a();
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
