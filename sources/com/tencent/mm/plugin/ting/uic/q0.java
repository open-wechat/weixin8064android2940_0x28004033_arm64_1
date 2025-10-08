package com.tencent.mm.plugin.ting.uic;

import b94.t1;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f164825d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f164826e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f164827f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Continuation f164828g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(boolean z16, r0 r0Var, boolean z17, Continuation continuation) {
        super(0);
        this.f164825d = z16;
        this.f164826e = r0Var;
        this.f164827f = z17;
        this.f164828g = continuation;
    }

    public static final void a(Continuation continuation, boolean z16) {
        try {
            continuation.resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
        } catch (Exception e16) {
            m2.n("MicroMsg.TingRadioChannelFloatBallAnimationUIC", e16, "exitWithAnimation exception", new Object[0]);
        }
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f164825d;
        Continuation continuation = this.f164828g;
        if (z16) {
            h84.l lVar = t1.f13502a;
            h84.a aVar = lVar != null ? lVar.f259920g : null;
            if (aVar == null) {
                a(continuation, false);
            } else if ((aVar instanceof q84.e) && (aVar instanceof o84.e)) {
                q84.e eVar = (q84.e) aVar;
                eVar.Z0(true);
                eVar.f259904s = false;
                eVar.f87720d.f87646s = false;
                boolean zZ2 = eVar.z2(true);
                m2.j("MicroMsg.TingRadioChannelFloatBallAnimationUIC", "exitWithAnimation added: " + zZ2, null);
                if (zZ2) {
                    p0 p0Var = new p0(continuation, aVar);
                    r0 r0Var = this.f164826e;
                    if (!r0Var.B3(p0Var)) {
                        if (this.f164827f) {
                            r0Var.getActivity().finish();
                        }
                        a(continuation, false);
                    }
                } else {
                    a(continuation, false);
                }
            } else {
                m2.e("MicroMsg.TingRadioChannelFloatBallAnimationUIC", "exitWithAnimation floatBallHelper invalid", null);
                a(continuation, false);
            }
        } else {
            a(continuation, false);
        }
        return oh5.f0.f319900a;
    }
}
