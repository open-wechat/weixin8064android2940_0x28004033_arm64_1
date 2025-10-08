package x72;

import ah0.v;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes3.dex */
public final class g implements d4 {

    /* renamed from: d */
    public final /* synthetic */ h f421205d;

    public g(h hVar) {
        this.f421205d = hVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        h hVar = this.f421205d;
        hVar.getClass();
        v.V(new d(hVar));
        return true;
    }
}
