package b13;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class f0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f11002d;

    public f0(m0 m0Var) {
        this.f11002d = m0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f11002d.a();
        return false;
    }
}
