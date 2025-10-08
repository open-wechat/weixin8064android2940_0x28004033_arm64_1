package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class va0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ za0 f108663d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va0(za0 za0Var) {
        super(2);
        this.f108663d = za0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        boolean z16;
        ul2.t tVar;
        ul2.u uVar;
        View it = (View) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bundle bundle = null;
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "fansClubTag click " + zBooleanValue, null);
            za0 za0Var = this.f108663d;
            if (zBooleanValue) {
                aj0.c.e(za0Var.f109245p, aj0.b.f3849z4, null, 2, null);
            } else {
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0.Jc((yc2.p0) mVarC, yc2.y3.f434706f, null, pe0.f107839i, 2, null);
                aj0.c cVar = za0Var.f109245p;
                aj0.b bVar = aj0.b.f3849z4;
                if (md2.k4.f304092a.A1()) {
                    bundle = new Bundle();
                    bundle.putBoolean("PARAM_FINDER_LIVE_SHOW_FANS_MODIFY", true);
                }
                cVar.statusChange(bVar, bundle);
            }
            if (((zd2.v0) za0Var.P0(zd2.v0.class)).C4() && (tVar = (ul2.t) za0Var.W0(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
                uVar.a();
                uVar.c(2022);
            }
        }
        return oh5.f0.f319900a;
    }
}
