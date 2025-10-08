package u15;

import android.app.Activity;
import android.content.Intent;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentLinkedQueue;
import oh5.f0;

/* loaded from: classes9.dex */
public abstract class d {

    /* renamed from: c, reason: collision with root package name */
    public static WeakReference f368964c;

    /* renamed from: a, reason: collision with root package name */
    public boolean f368965a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f368966b = new ConcurrentLinkedQueue();

    public d() {
        AppUIForegroundOwner.INSTANCE.addLifecycleCallback(new b(this));
    }

    public void a(Intent intent) throws ClassNotFoundException {
        String strC;
        f0 f0Var;
        Activity activity;
        kotlin.jvm.internal.o.g(intent, "intent");
        try {
            strC = c();
        } catch (Throwable th6) {
            m2.n("MicroMsg.BaseHalfScreenWarningHelper", th6, "", new Object[0]);
            strC = null;
        }
        if (strC == null) {
            m2.e("MicroMsg.BaseHalfScreenWarningHelper", "disabled for release", null);
            return;
        }
        try {
            Class.forName(strC);
            WeakReference weakReference = f368964c;
            if (weakReference == null || (activity = (Activity) weakReference.get()) == null) {
                f0Var = null;
            } else {
                j15.c cVar = new j15.c();
                cVar.f276078a.f276079a = activity;
                cVar.d(intent);
                cVar.a(strC);
                cVar.f();
                m2.j("MicroMsg.BaseHalfScreenWarningHelper", "start half screen warning activity: ".concat(strC), null);
                f0Var = f0.f319900a;
            }
            if (f0Var == null) {
                StringBuilder sb6 = new StringBuilder("no valid src Activity, weak = ");
                sb6.append(f368964c);
                sb6.append(" -> ");
                WeakReference weakReference2 = f368964c;
                sb6.append(weakReference2 != null ? (Activity) weakReference2.get() : null);
                m2.e("MicroMsg.BaseHalfScreenWarningHelper", sb6.toString(), null);
            }
        } catch (ClassNotFoundException e16) {
            m2.n("MicroMsg.BaseHalfScreenWarningHelper", e16, "Target NOT exist, ignore", new Object[0]);
        }
    }

    public final void b(Intent intent) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(intent, "intent");
        if (this.f368965a) {
            m2.e("MicroMsg.BaseHalfScreenWarningHelper", "muted", null);
        } else if (AppUIForegroundOwner.INSTANCE.isForeground()) {
            a(intent);
        } else {
            this.f368966b.offer(intent);
        }
    }

    public abstract String c();
}
