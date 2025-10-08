package be3;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public final class w implements d4 {

    /* renamed from: d */
    public final /* synthetic */ y f14802d;

    public w(y yVar) {
        this.f14802d = yVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        y yVar = this.f14802d;
        if (yVar.f14810m.get()) {
            return true;
        }
        kotlinx.coroutines.l.d(yVar.f14804d, null, null, new v(yVar, null), 3, null);
        return true;
    }
}
