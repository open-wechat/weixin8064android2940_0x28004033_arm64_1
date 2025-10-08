package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class u extends d0 {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f293327c = AtomicIntegerFieldUpdater.newUpdater(u.class, "_resumed");
    private volatile /* synthetic */ int _resumed;

    public u(Continuation continuation, Throwable th6, boolean z16) {
        if (th6 == null) {
            th6 = new CancellationException("Continuation " + continuation + " was cancelled normally");
        }
        super(th6, z16);
        this._resumed = 0;
    }
}
