package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONException;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f108931d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(n0 n0Var) {
        super(0);
        this.f108931d = n0Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.s("FinderLiveAdVideoPlugin", "loadStartupVideo come onFirstFrameRendered.", null);
        n0 n0Var = this.f108931d;
        n0Var.getClass();
        n0Var.z1(zd2.f.f443762i);
        y72.r rVarF = y72.m.f432745a.f(n0Var.U0().f422690d.f64551s);
        h90 h90Var = (h90) n0Var.W0(h90.class);
        if (h90Var != null) {
            h90Var.u1(rVarF);
        }
        if (rVarF != null) {
            rVarF.g();
        }
        di5.a aVar = n0Var.f107493t;
        if (aVar != null) {
            aVar.invoke();
        }
        n0Var.f107493t = null;
        return oh5.f0.f319900a;
    }
}
