package kl0;

import android.os.Handler;

/* loaded from: classes9.dex */
public final class p0 extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f291280b = oh5.h.a(m0.f291274d);

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f291281c = oh5.h.a(o0.f291278d);

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        oh5.g gVar = this.f291280b;
        Handler handler = (Handler) ((oh5.n) gVar).getValue();
        oh5.g gVar2 = this.f291281c;
        handler.removeCallbacks((Runnable) ((oh5.n) gVar2).getValue());
        ((Handler) ((oh5.n) gVar).getValue()).postDelayed((Runnable) ((oh5.n) gVar2).getValue(), 300000L);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        ((Handler) ((oh5.n) this.f291280b).getValue()).removeCallbacks((Runnable) ((oh5.n) this.f291281c).getValue());
    }
}
