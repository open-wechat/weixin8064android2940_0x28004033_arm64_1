package uv0;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.vfs.w6;

/* loaded from: classes11.dex */
public class a implements d4 {

    /* renamed from: d */
    public final /* synthetic */ b f376187d;

    public a(b bVar) {
        this.f376187d = bVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        b bVar = this.f376187d;
        w6.l(bVar.f376192h);
        eo.k.c();
        String str = bVar.f376192h;
        int i16 = bVar.f376196o;
        if (bVar.doScene(bVar.dispatcher(), bVar.f376188d) != -1) {
            return false;
        }
        bVar.f376188d.onSceneEnd(3, -1, "doScene failed", bVar);
        return false;
    }
}
