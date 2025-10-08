package dt0;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f215939d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
