package wg;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import dh.e1;
import xg.f0;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: a */
    public f0 f391847a;

    /* renamed from: b */
    public final Context f391848b;

    public c(Context mContext) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        this.f391848b = mContext;
    }

    public final long a() {
        if (!e() && t.f391876l > 0) {
            return SystemClock.uptimeMillis() - t.f391876l;
        }
        return 0L;
    }

    public final int b() {
        return dh.m.i(this.f391848b);
    }

    public final boolean c() {
        Integer num = dh.m.f211403a;
        Context context = this.f391848b;
        kotlin.jvm.internal.o.d(context);
        return e1.c(context);
    }

    public final boolean d() {
        return dh.m.w(this.f391848b);
    }

    public final boolean e() {
        f0 f0Var = this.f391847a;
        if (f0Var != null) {
            kotlin.jvm.internal.o.d(f0Var);
            if (!f0Var.f423272o) {
                return false;
            }
        }
        return true;
    }

    public final boolean f() {
        Integer num = dh.m.f211403a;
        Context context = this.f391848b;
        kotlin.jvm.internal.o.g(context, "context");
        Intent intentK = dh.m.k(context);
        if (intentK != null) {
            intentK.getBooleanExtra("android.intent.action.BATTERY_LOW", false);
        }
        return false;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("BatteryState{fg=");
        sb6.append(e());
        sb6.append(", charge=");
        sb6.append(d());
        sb6.append(", screen=");
        Context context = this.f391848b;
        sb6.append(dh.m.A(context));
        sb6.append(", sysDoze=");
        sb6.append(dh.m.z(context));
        sb6.append(", appStandby=");
        sb6.append(c());
        sb6.append(", bgMillis=");
        sb6.append(a());
        sb6.append('}');
        return sb6.toString();
    }
}
