package kj0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class i implements jj0.j {

    /* renamed from: a */
    public final rj0.f f290511a = new rj0.f(10);

    public synchronized boolean a(sj0.a aVar) {
        boolean zK;
        rj0.f fVar = this.f290511a;
        String string = aVar.toString();
        synchronized (fVar) {
            rj.j jVar = fVar.f346458a;
            if (jVar == null) {
                throw new NullPointerException("mData == null");
            }
            zK = ((on0.f) jVar).k(string);
        }
        if (zK) {
            rj0.f fVar2 = this.f290511a;
            String string2 = aVar.toString();
            rj.j jVar2 = fVar2.f346458a;
            if (jVar2 == null) {
                throw new NullPointerException("mData == null");
            }
            int iIntValue = ((Integer) ((on0.f) jVar2).get(string2)).intValue();
            this.f290511a.a(aVar.toString(), Integer.valueOf(iIntValue + 1));
            if (iIntValue >= 50) {
                if (iIntValue == 50 || iIntValue % 500 == 0) {
                    m2.j("MicroMsg.Loader.DefaultImageRetryDownloadListener", "Url %s retry over time %d current time:%d, then stop retry download", aVar, 50, Integer.valueOf(iIntValue));
                }
                return false;
            }
        } else {
            this.f290511a.a(aVar.toString(), 1);
        }
        return true;
    }
}
