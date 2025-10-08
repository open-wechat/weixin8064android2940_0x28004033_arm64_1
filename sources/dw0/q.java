package dw0;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class q implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f216711d;

    public q(p pVar) {
        this.f216711d = pVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        String str;
        p pVar = this.f216711d;
        w0 w0VarJ = x0.j(pVar.f216692f);
        String str2 = pVar.f216692f;
        if (w0VarJ != null) {
            int i16 = w0VarJ.f216741i;
            if ((i16 > 1 && i16 <= 3) || i16 == 8) {
                if (pVar.f216699p || 3 == i16 || 8 == i16) {
                    str = "doScene failed";
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if ((jCurrentTimeMillis / 1000) - w0VarJ.f216743k > 30) {
                        m2.e("MicroMsg.NetSceneUploadVoice", "Error ModifyTime in Read file:" + str2, null);
                        pVar.f216697n = eo.k.a() + 10000;
                        pVar.f216690d.onSceneEnd(3, -1, "doScene failed", pVar);
                        return false;
                    }
                    str = "doScene failed";
                    if (jCurrentTimeMillis - pVar.f216696m < 2000 || x0.h(null, str2).d(w0VarJ.f216738f, 6000).f216720b < 2000) {
                        return true;
                    }
                }
                if (pVar.doScene(pVar.dispatcher(), pVar.f216690d) != -1) {
                    return false;
                }
                pVar.f216697n = eo.k.a() + 10000;
                pVar.f216690d.onSceneEnd(3, -1, str, pVar);
                return false;
            }
        }
        m2.e("MicroMsg.NetSceneUploadVoice", "Get info Failed file:" + str2, null);
        pVar.f216697n = eo.k.a() + 10000;
        pVar.f216690d.onSceneEnd(3, -1, "doScene failed", pVar);
        return false;
    }
}
