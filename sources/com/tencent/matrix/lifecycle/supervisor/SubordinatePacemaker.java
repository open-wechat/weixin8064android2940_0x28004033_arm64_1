package com.tencent.matrix.lifecycle.supervisor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.matrix.lifecycle.IForegroundStatefulOwner;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c0\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/matrix/lifecycle/supervisor/SubordinatePacemaker;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes11.dex */
public final class SubordinatePacemaker extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static String f34209a;

    /* renamed from: c, reason: collision with root package name */
    public static volatile com.tencent.matrix.lifecycle.k f34211c;

    /* renamed from: d, reason: collision with root package name */
    public static di5.a f34212d;

    /* renamed from: e, reason: collision with root package name */
    public static final SubordinatePacemaker f34213e = new SubordinatePacemaker();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f34210b = oh5.h.a(i0.f34256d);

    private SubordinatePacemaker() {
    }

    public final void a(Context context) {
        if (f34211c != null) {
            String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
            IForegroundStatefulOwner iForegroundStatefulOwner = com.tencent.matrix.lifecycle.owners.f0.f34146o;
            com.tencent.matrix.lifecycle.k kVar = f34211c;
            kotlin.jvm.internal.o.d(kVar);
            iForegroundStatefulOwner.removeObserver(kVar);
            f34211c = null;
            String strB = d0.f34247k.b();
            if (context != null) {
                try {
                    context.unregisterReceiver(this);
                } catch (Throwable th6) {
                    vi.j.d(strB, th6, "", new Object[0]);
                }
            }
            vi.j.c(d0.f34247k.b(), "SubordinatePacemaker: uninstalled", new Object[0]);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null && action.hashCode() == 465198915 && action.equals("SUPERVISOR_INSTALLED")) {
            com.tencent.matrix.lifecycle.q0.f34198f.a().post(h0.f34254d);
        }
    }
}
