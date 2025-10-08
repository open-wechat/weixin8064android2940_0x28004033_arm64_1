package rv2;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e2 f349806d = new e2();

    public e2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
