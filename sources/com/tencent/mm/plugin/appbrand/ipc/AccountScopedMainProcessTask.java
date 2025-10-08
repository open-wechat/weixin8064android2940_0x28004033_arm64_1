package com.tencent.mm.plugin.appbrand.ipc;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.autogen.events.CoreAccountInitializationNotifiedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import rg0.j1;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0004\u001a\u00020\u0002H'J\b\u0010\u0005\u001a\u00020\u0002H\u0017J\u0006\u0010\u0006\u001a\u00020\u0002\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ipc/AccountScopedMainProcessTask;", "Lcom/tencent/mm/plugin/appbrand/ipc/MainProcessTask;", "Loh5/f0;", "w", "B", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "z", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public abstract class AccountScopedMainProcessTask extends MainProcessTask {
    public static final Object x(AccountScopedMainProcessTask accountScopedMainProcessTask, Continuation continuation) {
        accountScopedMainProcessTask.getClass();
        boolean z16 = j1.b().f345558p;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            return f0Var;
        }
        boolean zN = j1.b().n();
        boolean zS = rg0.m.s();
        if (!zN || zS) {
            throw new nt0.c();
        }
        final th5.n nVar = new th5.n(uh5.f.b(continuation));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<CoreAccountInitializationNotifiedEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.ipc.AccountScopedMainProcessTask$waitForAccount$2$1
            {
                this.__eventId = 19430116;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                CoreAccountInitializationNotifiedEvent event = (CoreAccountInitializationNotifiedEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dead();
                Result.Companion companion = Result.INSTANCE;
                nVar.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
                return false;
            }
        }.alive();
        Object objA = nVar.a();
        return objA == uh5.a.f373049d ? objA : f0Var;
    }

    public static final Object y(AccountScopedMainProcessTask accountScopedMainProcessTask, Continuation continuation) {
        accountScopedMainProcessTask.getClass();
        boolean z16 = j1.i().f345513a.f345603d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            return f0Var;
        }
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        j1.i().m(new c(nVar));
        Object objA = nVar.a();
        return objA == uh5.a.f373049d ? objA : f0Var;
    }

    public void A() {
        z();
    }

    public abstract void B();

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public final void w() {
        x0 x0VarB = y0.b();
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0VarB, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new b(this, null), 2, null);
    }

    public final void z() {
        ah0.v.V(a.f73980d);
    }
}
