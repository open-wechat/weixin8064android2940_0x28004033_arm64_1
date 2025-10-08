package eh4;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class b implements d4 {

    /* renamed from: d */
    public final /* synthetic */ c f221345d;

    public b(c cVar) {
        this.f221345d = cVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        c cVar = this.f221345d;
        long jL = w6.l(cVar.f221349g) - cVar.f221354o;
        String str = cVar.f221349g;
        int i16 = cVar.f221354o;
        boolean z16 = cVar.f221352m;
        if (jL < 3300 && !cVar.f221352m) {
            return true;
        }
        if ((!cVar.f221352m || jL > 0) && cVar.doScene(cVar.dispatcher(), cVar.f221346d) == -1) {
            cVar.f221346d.onSceneEnd(3, -1, "doScene failed", cVar);
        }
        return false;
    }
}
