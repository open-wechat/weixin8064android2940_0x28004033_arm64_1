package xn3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f425557d;

    /* renamed from: e */
    public final /* synthetic */ m f425558e;

    public l(p pVar, m mVar) {
        this.f425557d = pVar;
        this.f425558e = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f425557d;
        m2.j("MicroMsg.AiScanImageGetProductManager", "requestGetProduct trackId: %s, session: %s", Integer.valueOf(pVar.f425571f.f425509a.getId()), Long.valueOf(pVar.f425484b));
        m mVar = this.f425558e;
        ArrayList arrayList = mVar.f425562d;
        ao3.f fVar = new ao3.f(pVar, mVar);
        mVar.c(fVar);
        arrayList.add(fVar);
        m.l(mVar);
    }
}
