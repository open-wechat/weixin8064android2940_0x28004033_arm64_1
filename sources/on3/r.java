package on3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f321140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f321141e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f321142f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xm3.p f321143g;

    public r(s sVar, long j16, di5.l lVar, xm3.p pVar) {
        this.f321140d = sVar;
        this.f321141e = j16;
        this.f321142f = lVar;
        this.f321143g = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        s sVar = this.f321140d;
        HashMap map = sVar.f321144d;
        long j16 = this.f321141e;
        j jVar = (j) map.remove(Long.valueOf(j16));
        xm3.p pVar = this.f321143g;
        if (jVar != null) {
            xm3.o oVar = jVar.f321130a;
            if (oVar == null || (str = oVar.f425344e) == null) {
                str = "";
            }
            pVar.f425362g = str;
        } else {
            jVar = null;
        }
        this.f321142f.invoke(jVar);
        xm3.q qVar = (xm3.q) sVar.f321145e.remove(Long.valueOf(j16));
        m2.j("MicroMsg.AiScanImageSceneUploader", "onScanSuccess session: %d, callback: %s", Long.valueOf(j16), qVar);
        if (qVar != null) {
            qVar.a(j16, pVar);
        }
    }
}
