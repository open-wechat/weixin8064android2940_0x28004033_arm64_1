package sa;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes11.dex */
public final class j0 {

    /* renamed from: e, reason: collision with root package name */
    public static j0 f354146e;

    /* renamed from: a, reason: collision with root package name */
    public final Context f354147a;

    /* renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f354148b;

    /* renamed from: c, reason: collision with root package name */
    public l0 f354149c = new l0(this, null);

    /* renamed from: d, reason: collision with root package name */
    public int f354150d = 1;

    public j0(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f354148b = scheduledExecutorService;
        this.f354147a = context.getApplicationContext();
    }

    public final synchronized Task a(c cVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            new StringBuilder(String.valueOf(cVar).length() + 9);
        }
        if (!this.f354149c.b(cVar)) {
            l0 l0Var = new l0(this, null);
            this.f354149c = l0Var;
            l0Var.b(cVar);
        }
        return cVar.f354122b.getTask();
    }
}
