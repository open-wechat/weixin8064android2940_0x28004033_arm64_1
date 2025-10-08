package com.tencent.mm.plugin.ting.uic;

import b94.t1;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f164813d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f164814e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f164815f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Continuation f164816g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(boolean z16, n nVar, boolean z17, Continuation continuation) {
        super(0);
        this.f164813d = z16;
        this.f164814e = nVar;
        this.f164815f = z17;
        this.f164816g = continuation;
    }

    public static final void a(Continuation continuation, boolean z16) {
        try {
            continuation.resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
        } catch (Exception e16) {
            m2.n("MicroMsg.TingChatRoomFloatBallAnimationUIC", e16, "exitWithAnimation exception", new Object[0]);
        }
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f164813d;
        Continuation continuation = this.f164816g;
        if (z16) {
            h84.l lVar = t1.f13502a;
            h84.a aVar = lVar != null ? lVar.f259920g : null;
            if (aVar == null) {
                a(continuation, false);
            } else if (aVar instanceof m84.l) {
                m84.l lVar2 = (m84.l) aVar;
                lVar2.Z0(true);
                lVar2.f259904s = false;
                lVar2.f87720d.f87646s = false;
                boolean zZ2 = lVar2.z2(true);
                m2.j("MicroMsg.TingChatRoomFloatBallAnimationUIC", "exitWithAnimation added: " + zZ2, null);
                if (zZ2) {
                    l lVar3 = new l(continuation, aVar);
                    n nVar = this.f164814e;
                    if (!nVar.B3(lVar3)) {
                        if (this.f164815f) {
                            nVar.getActivity().finish();
                        }
                        a(continuation, false);
                    }
                } else {
                    a(continuation, false);
                }
            } else {
                m2.e("MicroMsg.TingChatRoomFloatBallAnimationUIC", "exitWithAnimation floatBallHelper invalid", null);
                a(continuation, false);
            }
        } else {
            a(continuation, false);
        }
        return oh5.f0.f319900a;
    }
}
