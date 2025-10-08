package com.tencent.mapsdk.internal;

/* loaded from: classes15.dex */
public final class ji extends jl {

    /* renamed from: b, reason: collision with root package name */
    private a f31432b;

    /* renamed from: q, reason: collision with root package name */
    private long f31433q;

    /* loaded from: classes12.dex */
    public interface a {
        void a();
    }

    public ji() {
        super(null);
        this.f31433q = -1L;
    }

    @Override // com.tencent.mapsdk.internal.jl
    public final void a(float f16) {
    }

    @Override // com.tencent.mapsdk.internal.jl
    public final boolean c(long j16) {
        if (this.f31453j == 0) {
            this.f31453j = 1;
            long j17 = this.f31452i;
            if (j17 < 0) {
                this.f31451h = j16;
            } else {
                this.f31451h = j16 - j17;
                this.f31452i = -1L;
            }
        }
        if (this.f31432b == null) {
            return false;
        }
        this.f31433q = j16;
        return false;
    }

    private void a(a aVar) {
        this.f31432b = aVar;
    }
}
