package be3;

import com.tencent.mm.sdk.platformtools.d4;
import rd5.t0;

/* loaded from: classes13.dex */
public final class s implements d4 {

    /* renamed from: d */
    public final /* synthetic */ y f14794d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.f0 f14795e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.f0 f14796f;

    public s(y yVar, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2) {
        this.f14794d = yVar;
        this.f14795e = f0Var;
        this.f14796f = f0Var2;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        ((t0) t0.f344539d).B(new r(this.f14794d, this.f14795e, this.f14796f));
        return true;
    }
}
