package j63;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes14.dex */
public final class a implements d4 {

    /* renamed from: d */
    public final /* synthetic */ c f277627d;

    public a(c cVar) {
        this.f277627d = cVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        c cVar = this.f277627d;
        long currentPositionMs = ((k63.a) cVar).getCurrentPositionMs();
        long durationMs = ((k63.a) cVar).getDurationMs();
        c cVar2 = this.f277627d;
        j jVar = cVar2.f277641q;
        if (jVar == null) {
            return true;
        }
        jVar.d(cVar2, currentPositionMs, durationMs);
        return true;
    }
}
