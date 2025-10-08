package n84;

import android.content.Context;
import android.os.Bundle;
import b94.t2;
import bv4.n0;
import cf1.e0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.bc0;
import gf5.vc0;
import yt.d3;
import yt.j2;
import yt.k2;

/* loaded from: classes9.dex */
public final class b implements g84.c {

    /* renamed from: a, reason: collision with root package name */
    public static final b f309405a = new b();

    @Override // g84.c
    public void k() {
        if (((d3) n0.c(d3.class)) != null) {
            m2.j("MicroMsg.BizAudioFloatBallController", "onAudiHistoryEnterCurrentTask play: false", null);
            k2 k2Var = (k2) n0.c(k2.class);
            Bundle bundle = new Bundle();
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            xh1.m.d(context, bundle, true);
            vc0 vc0Var = vc0.TingScene_UnDefined;
            x74.e eVar = new x74.e(null, 0, 1002, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
            eVar.f421316v = null;
            if (k2Var != null) {
                j2 j2VarFa = ((e0) k2Var).fa();
                Context context2 = a3.f181960a;
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                j2.a(j2VarFa, context2, bundle, vc0.TingScene_FloatingWindowLowerScreen, null, eVar, null, null, 104, null);
            }
        }
    }

    @Override // g84.c
    public int l() {
        return 65;
    }

    @Override // g84.c
    public g74.a m() {
        return g74.a.f236591h;
    }

    @Override // g84.c
    public String n() {
        return "BizAudioFloatBall";
    }

    @Override // g84.c
    public boolean o() {
        return true;
    }

    @Override // g84.c
    public t2 p() {
        return t2.f13504f;
    }

    @Override // g84.c
    public bc0 q() {
        return bc0.BizAudio;
    }

    @Override // g84.c
    public void r() {
        if (((d3) n0.c(d3.class)) != null) {
            k2 k2Var = (k2) n0.c(k2.class);
            vc0 vc0Var = vc0.TingScene_SystemControl;
            x74.e eVar = new x74.e(null, 0, 1003, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
            eVar.f421316v = null;
            if (k2Var != null) {
                j2 j2VarFa = ((e0) k2Var).fa();
                Context context = a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                j2.a(j2VarFa, context, null, vc0Var, null, eVar, null, null, 104, null);
            }
        }
    }
}
