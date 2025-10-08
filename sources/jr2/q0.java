package jr2;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class q0 implements s64.y {

    /* renamed from: a */
    public final /* synthetic */ r0 f283206a;

    /* renamed from: b */
    public final /* synthetic */ di5.a f283207b;

    public q0(r0 r0Var, di5.a aVar) {
        this.f283206a = r0Var;
        this.f283207b = aVar;
    }

    @Override // s64.y
    public void b(int i16, dm.n nVar, dm.g gVar) {
        b74.r rVar;
        r0 r0Var = this.f283206a;
        m2.j(r0Var.f283211c0, "stopCdnDownload()#onStop(), real cancel download task " + r0Var.w() + ' ' + i16, null);
        q64.b bVar = nVar instanceof q64.b ? (q64.b) nVar : null;
        if (bVar != null && (rVar = r0Var.f432471n) != null) {
            rVar.d(new b74.h(bVar.U1, nVar, gVar, SystemClock.uptimeMillis()), ((q64.b) nVar).field_mediaId);
        }
        this.f283207b.invoke();
    }
}
