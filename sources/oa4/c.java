package oa4;

import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f317546d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f317547e;

    public c(long j16, long j17) {
        this.f317546d = j16;
        this.f317547e = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = x.f317587a;
        x.j(xVar.f(R.string.l88), xVar.f(R.string.k3q) + ((this.f317546d * 100) / this.f317547e) + '%', null);
    }
}
