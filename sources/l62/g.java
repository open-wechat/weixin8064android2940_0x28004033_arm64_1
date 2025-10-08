package l62;

import ah0.v;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes3.dex */
public final class g implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f296148d;

    public g(k kVar) {
        this.f296148d = kVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        v.V(new f(this.f296148d));
        return true;
    }
}
