package vn5;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes14.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f385142a;

    /* renamed from: b, reason: collision with root package name */
    public final l[] f385143b;

    /* renamed from: c, reason: collision with root package name */
    public long f385144c;

    public k(ThreadFactory threadFactory, int i16) {
        this.f385142a = i16;
        this.f385143b = new l[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            this.f385143b[i17] = new l(threadFactory);
        }
    }
}
