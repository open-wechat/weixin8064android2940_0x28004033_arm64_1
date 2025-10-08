package v4;

import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.os.ResultReceiver;
import java.util.Objects;

/* loaded from: classes11.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f378158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f378159e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f378160f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k0 f378161g;

    public j0(k0 k0Var, l0 l0Var, String str, Bundle bundle, ResultReceiver resultReceiver) {
        this.f378161g = k0Var;
        this.f378158d = l0Var;
        this.f378159e = bundle;
        this.f378160f = resultReceiver;
    }

    @Override // java.lang.Runnable
    public void run() {
        IBinder iBinderA = ((m0) this.f378158d).a();
        k0 k0Var = this.f378161g;
        if (((n) k0Var.f378163a.f7380g.getOrDefault(iBinderA, null)) == null) {
            Objects.toString(this.f378159e);
        } else {
            k0Var.f378163a.getClass();
            this.f378160f.b(-1, null);
        }
    }
}
