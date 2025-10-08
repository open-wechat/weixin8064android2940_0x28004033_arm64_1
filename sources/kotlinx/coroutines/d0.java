package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes12.dex */
public class d0 {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f292819b = AtomicIntegerFieldUpdater.newUpdater(d0.class, "_handled");
    private volatile /* synthetic */ int _handled;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f292820a;

    public d0(Throwable th6, boolean z16) {
        this.f292820a = th6;
        this._handled = z16 ? 1 : 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean a() {
        return this._handled;
    }

    public String toString() {
        return getClass().getSimpleName() + '[' + this.f292820a + ']';
    }

    public /* synthetic */ d0(Throwable th6, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(th6, (i16 & 2) != 0 ? false : z16);
    }
}
