package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w0 f114094d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(w0 w0Var) {
        super(0);
        this.f114094d = w0Var;
    }

    @Override // di5.a
    public Object invoke() {
        q0 q0VarF = this.f114094d.f();
        synchronized (q0VarF) {
            m2.j("MicroMsg.MegaVideoFlutterTabLifeCycle", "onEngineCreateDone isTabShow:" + q0VarF.f114071i + ", queue size:" + ((ArrayList) q0VarF.f114070h).size(), null);
            q0VarF.f114069g = true;
            if (((ArrayList) q0VarF.f114070h).isEmpty()) {
                q0VarF.f114068f.f(androidx.lifecycle.m.ON_CREATE);
            } else {
                Iterator it = ((ArrayList) q0VarF.f114070h).iterator();
                while (it.hasNext()) {
                    ((di5.a) it.next()).invoke();
                }
            }
            synchronized (q0VarF) {
                ((ArrayList) q0VarF.f114070h).clear();
            }
            return oh5.f0.f319900a;
        }
        return oh5.f0.f319900a;
    }
}
