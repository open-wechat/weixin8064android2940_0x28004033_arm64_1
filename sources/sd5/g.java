package sd5;

import de5.j;
import java.lang.reflect.Field;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class g implements j {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f354962d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f354963e;

    public g(Runnable runnable, boolean z16) {
        o.h(runnable, "runnable");
        this.f354962d = runnable;
        this.f354963e = z16;
    }

    @Override // de5.f
    public boolean a() {
        return this.f354963e;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return toString();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f354962d.run();
    }

    public String toString() {
        Field field;
        Runnable runnable = this.f354962d;
        if (runnable.getClass() == c.f354957b && (field = c.f354958c) != null) {
            return "TPCR-".concat(field.get(runnable).getClass().getName());
        }
        return "TPCR-" + runnable;
    }
}
