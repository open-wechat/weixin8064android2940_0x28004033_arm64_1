package g4;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f235974a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f235975b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final Map f235976c = new HashMap();

    public z(Runnable runnable) {
        this.f235974a = runnable;
    }

    public void a(e0 e0Var) {
        this.f235975b.remove(e0Var);
        a0 a0Var = (a0) ((HashMap) this.f235976c).remove(e0Var);
        if (a0Var != null) {
            a0Var.f235871a.c(a0Var.f235872b);
            a0Var.f235872b = null;
        }
        this.f235974a.run();
    }
}
