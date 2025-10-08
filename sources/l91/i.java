package l91;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final int f296800d;

    /* renamed from: e, reason: collision with root package name */
    public final String f296801e;

    public i(int i16, String TAG) {
        o.g(TAG, "TAG");
        this.f296800d = i16;
        this.f296801e = TAG;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (h.f296797a.a(this.f296800d)) {
            m2.s(this.f296801e, "timeout, fallback to legacy logic", null);
        }
    }
}
