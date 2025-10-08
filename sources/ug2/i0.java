package ug2;

import wq4.cu2;

/* loaded from: classes2.dex */
public final class i0 implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final long f372852d;

    /* renamed from: e, reason: collision with root package name */
    public final cu2 f372853e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f372854f;

    public i0(long j16, cu2 data, boolean z16) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f372852d = j16;
        this.f372853e = data;
        this.f372854f = z16;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f372852d;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
