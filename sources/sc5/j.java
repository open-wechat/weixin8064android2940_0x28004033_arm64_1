package sc5;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import java.util.concurrent.atomic.AtomicReference;
import rd5.t0;

/* loaded from: classes8.dex */
public abstract class j implements a {

    /* renamed from: a, reason: collision with root package name */
    public f f354808a;

    @Override // sc5.a
    public f a(Context context) {
        f fVar = this.f354808a;
        if (fVar == null || fVar.f354797b != 0) {
            this.f354808a = d(context);
        }
        return this.f354808a;
    }

    public abstract String b(Context context, IBinder iBinder);

    public final int c(Context context, AtomicReference atomicReference, AtomicReference atomicReference2, AtomicReference atomicReference3) {
        Object obj = new Object();
        AtomicReference atomicReference4 = new AtomicReference(0);
        ((t0) t0.f344539d).p(new i(this, context, atomicReference, atomicReference4, atomicReference3, atomicReference2, obj));
        synchronized (obj) {
            try {
                obj.wait(2000L);
            } catch (Throwable unused) {
            }
        }
        return ((Integer) atomicReference4.get()).intValue();
    }

    public f d(Context context) {
        AtomicReference atomicReference = new AtomicReference();
        atomicReference.set("");
        int iC = -1;
        try {
            AtomicReference atomicReference2 = new AtomicReference();
            AtomicReference atomicReference3 = new AtomicReference();
            Object obj = new Object();
            if (context.bindService(e(), new h(this, atomicReference2, atomicReference3, obj), 1)) {
                if (atomicReference2.get() == null) {
                    synchronized (obj) {
                        try {
                            obj.wait(2000L);
                        } catch (Throwable unused) {
                        }
                    }
                }
                iC = atomicReference2.get() == null ? -105 : 0;
            } else {
                iC = -100;
            }
            if (iC == 0) {
                iC = c(context, atomicReference2, atomicReference3, atomicReference);
            }
        } catch (Throwable unused2) {
        }
        return new f((String) atomicReference.get(), iC);
    }

    public abstract Intent e();
}
