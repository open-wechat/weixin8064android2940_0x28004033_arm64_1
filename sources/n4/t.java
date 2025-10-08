package n4;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public final class t extends r {

    /* renamed from: s */
    public u f308633s;

    /* renamed from: t */
    public float f308634t;

    public t(Object obj, s sVar) {
        super(obj, sVar);
        this.f308633s = null;
        this.f308634t = Float.MAX_VALUE;
    }

    public void c() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.f308627f) {
            a(true);
        }
        float f16 = this.f308634t;
        if (f16 != Float.MAX_VALUE) {
            u uVar = this.f308633s;
            if (uVar == null) {
                this.f308633s = new u(f16);
            } else {
                uVar.f308643i = f16;
            }
            this.f308634t = Float.MAX_VALUE;
        }
    }

    public void d() {
        u uVar = this.f308633s;
        if (uVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double d16 = (float) uVar.f308643i;
        if (d16 > Float.MAX_VALUE) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        float f16 = this.f308628g;
        if (d16 < f16) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(this.f308630i * 0.75f);
        uVar.f308638d = dAbs;
        uVar.f308639e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z16 = this.f308627f;
        if (z16 || z16) {
            return;
        }
        this.f308627f = true;
        if (!this.f308624c) {
            this.f308623b = this.f308626e.a(this.f308625d);
        }
        float f17 = this.f308623b;
        if (f17 > Float.MAX_VALUE || f17 < f16) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        ThreadLocal threadLocal = f.f308607f;
        if (threadLocal.get() == null) {
            threadLocal.set(new f());
        }
        f fVar = (f) threadLocal.get();
        ArrayList arrayList = fVar.f308609b;
        if (arrayList.size() == 0) {
            if (fVar.f308611d == null) {
                fVar.f308611d = new e(fVar.f308610c);
            }
            e eVar = (e) fVar.f308611d;
            eVar.f308605b.postFrameCallback(eVar.f308606c);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public t(Object obj, s sVar, float f16) {
        super(obj, sVar);
        this.f308633s = null;
        this.f308634t = Float.MAX_VALUE;
        this.f308633s = new u(f16);
    }
}
