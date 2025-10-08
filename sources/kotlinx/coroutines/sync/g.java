package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.internal.t;
import kotlinx.coroutines.r1;

/* loaded from: classes12.dex */
public abstract class g extends t implements r1 {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f293297h = AtomicIntegerFieldUpdater.newUpdater(g.class, "isTaken");

    /* renamed from: g, reason: collision with root package name */
    public final Object f293298g;
    private volatile /* synthetic */ int isTaken = 0;

    public g(k kVar, Object obj) {
        this.f293298g = obj;
    }

    public abstract void u();

    public abstract boolean w();
}
