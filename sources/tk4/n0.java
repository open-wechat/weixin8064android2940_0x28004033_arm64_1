package tk4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365263d;

    public n0(z0 z0Var) {
        this.f365263d = z0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar;
        z0 z0Var = this.f365263d;
        if (!z0Var.I) {
            m2.j(z0Var.x(), "onMediaPlayerCompletion, mp released", null);
            return;
        }
        m2.j(z0Var.x(), "onCompletion", null);
        if (z0Var.J() && (qVar = z0Var.U) != null) {
            try {
                qVar.a("onVideoEnded", qVar.c());
            } catch (JSONException e16) {
                m2.e(qVar.f365272a, "OnXWebVideoEnded fail", e16);
            }
            qVar.i();
            x3.h(new p(qVar));
        }
        m71.e eVar = z0Var.f365315n;
        if (eVar != null) {
            b1 b1Var = z0Var.X;
            ze.f fVar = z0Var.F;
            b1Var.getClass();
            a1 a1Var = b1Var.f365230a;
            if (!x8.K0(a1Var.f365228p) && a1Var.f365216d > 0) {
                a1Var.f365224l = System.currentTimeMillis();
                b1Var.b(fVar, eVar, "onMediaPlayerVideoEnd");
            }
        }
        if (!z0Var.f365309J) {
            m2.j(z0Var.x(), "onCompletion, video end playing", null);
            z0Var.L = true;
        } else {
            m2.j(z0Var.x(), "onCompletion, video loop playing", null);
            z0Var.f365317p = true;
            z0Var.H(0L);
        }
    }
}
