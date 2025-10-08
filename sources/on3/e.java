package on3;

import com.tencent.mm.sdk.platformtools.m2;
import nn3.a0;
import nn3.y;

/* loaded from: classes10.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f321119d;

    /* renamed from: e */
    public final /* synthetic */ xm3.q f321120e;

    public e(j jVar, xm3.q qVar) {
        this.f321119d = jVar;
        this.f321120e = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xm3.o oVar;
        f fVar = f.f321121a;
        xm3.q qVar = this.f321120e;
        j jVar = this.f321119d;
        if (jVar == null || (oVar = jVar.f321130a) == null) {
            return;
        }
        long j16 = oVar.f425340a;
        int i16 = oVar.f425346g;
        a0 lVar = (i16 == 3 || i16 == 4) ? new nn3.l() : (i16 == 5 || i16 == 6 || i16 == 7 || i16 == 9) ? new y() : new nn3.p();
        m2.j("MicroMsg.AiImageCDNUploader", "uploadImage-cdn requestType: %s, strategy: %s", Integer.valueOf(i16), lVar.name());
        lVar.a(oVar, new d(j16, oVar, qVar, jVar));
    }
}
