package dt0;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h f215944d = new h();

    public h() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
