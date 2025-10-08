package dw0;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes7.dex */
public class o implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f216689d;

    public o(l lVar) {
        this.f216689d = lVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        l lVar = this.f216689d;
        if (lVar.doScene(lVar.dispatcher(), lVar.f216662d) != -1) {
            return false;
        }
        lVar.f216662d.onSceneEnd(3, -1, "doScene failed", lVar);
        return false;
    }
}
