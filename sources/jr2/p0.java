package jr2;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes14.dex */
public final class p0 implements s64.w {

    /* renamed from: a */
    public final /* synthetic */ r0 f283202a;

    /* renamed from: b */
    public final /* synthetic */ y64.h f283203b;

    public p0(r0 r0Var, y64.h hVar) {
        this.f283202a = r0Var;
        this.f283203b = hVar;
    }

    @Override // s64.w
    public void a(int i16, dm.n nVar) {
        b74.r rVar;
        r0 r0Var = this.f283202a;
        m2.j(r0Var.f283211c0, "startCdnDownload()#onStart " + r0Var.w() + ' ' + i16, null);
        if (i16 == 0) {
            r0Var.S(true);
            q64.b bVar = nVar instanceof q64.b ? (q64.b) nVar : null;
            if (bVar == null || (rVar = r0Var.f432471n) == null) {
                return;
            }
            rVar.c(new b74.b(bVar.U1, SystemClock.uptimeMillis()), ((q64.b) nVar).field_mediaId);
            return;
        }
        if (i16 != 1) {
            return;
        }
        y64.h hVar = r0Var.f432463f;
        r0Var.O = w6.l(hVar != null ? hVar.f432427e : null);
        q64.b bVar2 = nVar instanceof q64.b ? (q64.b) nVar : null;
        if (bVar2 != null) {
            y64.h hVar2 = r0Var.f432463f;
            long jL = w6.l(hVar2 != null ? hVar2.f432427e : null);
            bVar2.f333497g2 = jL;
            bVar2.f333498h2 = jL;
        }
        y64.h hVar3 = this.f283203b;
        hVar3.f432429g = true;
        hVar3.f432428f = true;
        di5.p pVar = hVar3.f432432m;
        if (pVar != null) {
            dm.n nVar2 = r0Var.f432464g;
            pVar.invoke(nVar2 != null ? nVar2.field_fileId : null, 0);
        }
        r0Var.y(4);
    }

    @Override // s64.w
    public void b(int i16, dm.n nVar, dm.g gVar) {
        String str = this.f283202a.f283211c0;
        StringBuilder sb6 = new StringBuilder("startCdnDownload() #onStop:");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(nVar != null ? nVar.field_mediaId : null);
        m2.j(str, sb6.toString(), null);
    }
}
