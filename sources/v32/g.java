package v32;

import ah0.v;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes2.dex */
public final class g implements d4 {

    /* renamed from: d */
    public final /* synthetic */ di5.l f378007d;

    public g(di5.l lVar) {
        this.f378007d = lVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        v.V(new f(this.f378007d));
        return true;
    }
}
