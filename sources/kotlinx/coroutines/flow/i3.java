package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i3 extends al5.d {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f292944a = AtomicReferenceFieldUpdater.newUpdater(i3.class, Object.class, "_state");
    volatile /* synthetic */ Object _state = null;

    @Override // al5.d
    public boolean a(Object obj) {
        if (this._state != null) {
            return false;
        }
        this._state = h3.f292929a;
        return true;
    }

    @Override // al5.d
    public Continuation[] b(Object obj) {
        this._state = null;
        return al5.c.f4185a;
    }
}
