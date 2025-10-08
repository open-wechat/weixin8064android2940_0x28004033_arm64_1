package sa;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes11.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f354121a;

    /* renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f354122b = new TaskCompletionSource();

    /* renamed from: c, reason: collision with root package name */
    public final int f354123c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f354124d;

    public c(int i16, int i17, Bundle bundle) {
        this.f354121a = i16;
        this.f354123c = i17;
        this.f354124d = bundle;
    }

    public final void a(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            new StringBuilder(String.valueOf(this).length() + 16 + String.valueOf(obj).length());
        }
        this.f354122b.setResult(obj);
    }

    public final void b(d dVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            new StringBuilder(String.valueOf(this).length() + 14 + String.valueOf(dVar).length());
        }
        this.f354122b.setException(dVar);
    }

    public abstract void c(Bundle bundle);

    public abstract boolean d();

    public String toString() {
        boolean zD = d();
        StringBuilder sb6 = new StringBuilder(55);
        sb6.append("Request { what=");
        sb6.append(this.f354123c);
        sb6.append(" id=");
        sb6.append(this.f354121a);
        sb6.append(" oneWay=");
        sb6.append(zD);
        sb6.append("}");
        return sb6.toString();
    }
}
