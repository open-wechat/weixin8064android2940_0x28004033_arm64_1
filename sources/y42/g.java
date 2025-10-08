package y42;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final g f429535d = new g();

    public g() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
