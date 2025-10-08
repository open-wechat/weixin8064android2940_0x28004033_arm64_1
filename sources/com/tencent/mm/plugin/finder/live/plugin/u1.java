package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import wq4.jp1;

/* loaded from: classes.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd2.b f108483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f108484e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(xd2.b bVar, l3 l3Var) {
        super(0);
        this.f108483d = bVar;
        this.f108484e = l3Var;
    }

    @Override // di5.a
    public Object invoke() {
        xd2.b bVar = this.f108483d;
        jp1 jp1Var = bVar.f422629t;
        if (jp1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveAnchorAfterPlugin", "handleUserActionForReplayStatusAuditing:liveInfo is null", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "replayStatus:" + Integer.valueOf(jp1Var.getInteger(31)), null);
            jp1 jp1Var2 = bVar.f422629t;
            Integer numValueOf = jp1Var2 != null ? Integer.valueOf(jp1Var2.getInteger(31)) : null;
            l3 l3Var = this.f108484e;
            if (numValueOf != null && numValueOf.intValue() == 3) {
                if (l3Var.W == null) {
                    Context context = l3Var.f3734d.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    l3Var.W = new com.tencent.mm.plugin.finder.live.widget.rt(context, new c3(l3Var));
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "showReplayCancelTipWidget", null);
                com.tencent.mm.plugin.finder.live.widget.rt rtVar = l3Var.W;
                if (rtVar != null) {
                    rtVar.u();
                }
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                l3Var.getClass();
                ld2.u.n(l3Var, null, null, new t1(l3Var, bVar, null), 3, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveAnchorAfterPlugin", "handleUserActionForReplayStatusAuditing,but replay_status is unexpected", null);
            }
        }
        return oh5.f0.f319900a;
    }
}
