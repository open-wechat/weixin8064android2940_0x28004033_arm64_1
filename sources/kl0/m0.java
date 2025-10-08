package kl0;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final m0 f291274d = new m0();

    public m0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
