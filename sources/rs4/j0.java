package rs4;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes11.dex */
public class j0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ m0 f349297d;

    public j0(m0 m0Var) {
        this.f349297d = m0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f349297d.a(true);
        return true;
    }
}
