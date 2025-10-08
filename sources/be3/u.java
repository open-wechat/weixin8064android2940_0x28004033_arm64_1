package be3;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public final class u implements d4 {

    /* renamed from: d */
    public final /* synthetic */ y f14799d;

    public u(y yVar) {
        this.f14799d = yVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        y yVar = this.f14799d;
        if (yVar.f14810m.get()) {
            return true;
        }
        kotlinx.coroutines.l.d(yVar.f14804d, null, null, new t(yVar, null), 3, null);
        return true;
    }
}
