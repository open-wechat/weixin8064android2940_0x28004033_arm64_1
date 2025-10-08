package mj0;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.x3;
import kotlin.jvm.internal.o;

/* loaded from: classes15.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public final n f305578a;

    public f(n weakHolder) {
        o.g(weakHolder, "weakHolder");
        this.f305578a = weakHolder;
    }

    public final void a(Object obj, b waitUI) {
        o.g(waitUI, "waitUI");
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            waitUI.a(b(obj, this.f305578a));
        } else {
            x3.h(new e(waitUI, this, obj));
        }
    }

    public abstract boolean b(Object obj, n nVar);

    public abstract int c();

    public abstract void d(n nVar, fj0.h hVar);
}
