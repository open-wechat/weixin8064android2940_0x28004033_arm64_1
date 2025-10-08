package m83;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public final class i1 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ j1 f303442d;

    public i1(j1 j1Var) {
        this.f303442d = j1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        j1 j1Var = this.f303442d;
        int i16 = j1Var.f303454i;
        if (i16 > j1Var.f303450e) {
            j1Var.f303454i = i16 - 1;
            j1Var.a();
            return true;
        }
        b.c(j1Var.f303447b, a.f303359s, null, 2, null);
        return false;
    }
}
