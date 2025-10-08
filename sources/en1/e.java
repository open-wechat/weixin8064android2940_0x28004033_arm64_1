package en1;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public final class e implements d4 {

    /* renamed from: d */
    public final /* synthetic */ h f222193d;

    public e(h hVar) {
        this.f222193d = hVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        h hVar = this.f222193d;
        hVar.b(new d(hVar));
        return true;
    }
}
