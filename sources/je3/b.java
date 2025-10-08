package je3;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.tencent.mm.app.l2;
import com.tencent.mm.app.z3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import rg0.j1;

/* loaded from: classes6.dex */
public class b implements Application.ActivityLifecycleCallbacks, l2, z3 {

    /* renamed from: g */
    public static b f279577g;

    /* renamed from: d */
    public volatile int f279578d = 0;

    /* renamed from: e */
    public final r4 f279579e;

    /* renamed from: f */
    public final String f279580f;

    public b(String str) {
        this.f279580f = str;
        this.f279579e = r4.M("fg_killed_state_" + str);
    }

    public static b c(String str) {
        if (f279577g == null) {
            f279577g = new b(str.replace(":", "_"));
        }
        return f279577g;
    }

    @Override // com.tencent.mm.app.z3
    public void a(Thread thread, String str, Throwable th6) {
        int i16 = this.f279578d;
        if (!((this.f279578d & 4) == 4)) {
            this.f279578d |= 4;
            d();
        }
        Integer.toBinaryString(i16);
        Integer.toBinaryString(this.f279578d);
    }

    public void b() {
        this.f279578d = this.f279579e.n("state", 0);
        Integer.toBinaryString(this.f279578d);
        if ((this.f279578d & 1) == 1) {
            if ((this.f279578d & 2) == 2) {
                if (!((this.f279578d & 4) == 4)) {
                    m2.e("MicroMsg.ForegroundKilledDetect", "%s: LAST STATE ERROR: %s", this.f279580f, Integer.toBinaryString(this.f279578d));
                    j1.i().c(new a(this));
                }
            }
        }
        this.f279578d &= -2;
        this.f279578d &= -3;
        this.f279578d &= -5;
        d();
    }

    public final void d() {
        this.f279579e.x("state", this.f279578d);
    }

    @Override // com.tencent.mm.app.z3
    public void e(int i16, String str) {
        int i17 = this.f279578d;
        if (!((this.f279578d & 4) == 4)) {
            this.f279578d |= 4;
            d();
        }
        Integer.toBinaryString(i17);
        Integer.toBinaryString(this.f279578d);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        int i16 = this.f279578d;
        if ((this.f279578d & 2) == 2) {
            this.f279578d &= -3;
            d();
        }
        Integer.toBinaryString(i16);
        Integer.toBinaryString(this.f279578d);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        int i16 = this.f279578d;
        if (!((this.f279578d & 2) == 2)) {
            this.f279578d |= 2;
            d();
        }
        Integer.toBinaryString(i16);
        Integer.toBinaryString(this.f279578d);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        int i16 = this.f279578d;
        if ((this.f279578d & 1) == 1) {
            this.f279578d &= -2;
            d();
        }
        Integer.toBinaryString(i16);
        Integer.toBinaryString(this.f279578d);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        int i16 = this.f279578d;
        if (!((this.f279578d & 1) == 1)) {
            this.f279578d |= 1;
            d();
        }
        Integer.toBinaryString(i16);
        Integer.toBinaryString(this.f279578d);
    }
}
