package ik4;

import android.os.Looper;
import android.os.MessageQueue;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

/* loaded from: classes6.dex */
public final class d0 implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f270620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f270621e;

    public d0(String str, int i16) {
        this.f270620d = str;
        this.f270621e = i16;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Looper.myQueue().removeIdleHandler(this);
        m2.j("MicroMsg.WebSearch.WebSearchPreloadLogic", "idleWebSearchPreload", null);
        t0 t0Var = new t0(this.f270620d, this.f270621e);
        f0 f0Var = f0.f270625a;
        int i16 = t0Var.f270681b;
        if (f0Var.a(i16) != null) {
            m2.j("MicroMsg.WebSearch.WebSearchPreloadLogic", "already exist preload obj", null);
            return false;
        }
        StringBuilder sb6 = new StringBuilder("start to preload obj url:");
        String url = t0Var.f270680a;
        sb6.append(url);
        m2.j("MicroMsg.WebSearch.WebSearchPreloadLogic", sb6.toString(), null);
        t0Var.f270682c = kc.c();
        kotlin.jvm.internal.o.g(url, "url");
        g0 g0Var = new g0(url, i16);
        f0.f270626b.put(Integer.valueOf(i16), g0Var);
        new s0(t0Var, g0Var).invoke();
        return false;
    }
}
