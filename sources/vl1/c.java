package vl1;

import com.tencent.wcdb.support.OperationCanceledException;

/* loaded from: classes10.dex */
public final class c implements n0 {

    /* renamed from: a */
    public final /* synthetic */ long f384215a;

    public c(long j16) {
        this.f384215a = j16;
    }

    @Override // vl1.n0
    public void a(boolean z16, long j16, int i16, int i17) {
        if (System.nanoTime() % 1024 == 0) {
            x.q(z16 ? 1 : 0, System.currentTimeMillis() - this.f384215a, Long.valueOf(j16), Long.valueOf(i16), Long.valueOf(i17));
        }
        if (z16) {
            throw new OperationCanceledException();
        }
    }

    @Override // vl1.n0
    public void onProgress(long j16, long j17) {
    }
}
