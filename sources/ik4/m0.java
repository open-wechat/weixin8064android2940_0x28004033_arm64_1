package ik4;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;
import nt0.kc;

/* loaded from: classes6.dex */
public final class m0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f270647a;

    public m0(t0 t0Var) {
        this.f270647a = t0Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        AtomicBoolean atomicBoolean;
        long jC = kc.c();
        t0 t0Var = this.f270647a;
        long j16 = jC - t0Var.f270682c;
        g0 g0VarA = f0.f270625a.a(t0Var.f270681b);
        if (g0VarA != null && (atomicBoolean = g0VarA.f270636g) != null) {
            atomicBoolean.set(true);
        }
        m2.j("MicroMsg.WebSearch.WebSearchPreloadLogic", "preload completed cost:" + j16, null);
    }
}
