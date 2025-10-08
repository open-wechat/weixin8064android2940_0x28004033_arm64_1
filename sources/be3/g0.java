package be3;

import com.tencent.mm.sdk.platformtools.z5;

/* loaded from: classes13.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f14745d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f14746e;

    public g0(q0 q0Var, int i16) {
        this.f14745d = q0Var;
        this.f14746e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z5.b(this.f14745d.getContext(), this.f14746e);
    }
}
