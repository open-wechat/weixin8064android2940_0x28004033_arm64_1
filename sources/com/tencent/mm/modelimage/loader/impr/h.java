package com.tencent.mm.modelimage.loader.impr;

import com.tencent.mm.sdk.platformtools.m2;
import xu0.p;

/* loaded from: classes9.dex */
public class h implements p {

    /* renamed from: a, reason: collision with root package name */
    public final yu0.a f66978a = new yu0.a(10);

    public synchronized boolean a(String str) {
        boolean zK;
        yu0.a aVar = this.f66978a;
        synchronized (aVar) {
            rj.j jVar = aVar.f439711a;
            if (jVar == null) {
                throw new NullPointerException("mData == null");
            }
            zK = ((on0.f) jVar).k(str);
        }
        if (zK) {
            rj.j jVar2 = this.f66978a.f439711a;
            if (jVar2 == null) {
                throw new NullPointerException("mData == null");
            }
            int iIntValue = ((Integer) ((on0.f) jVar2).get(str)).intValue();
            this.f66978a.a(str, Integer.valueOf(iIntValue + 1));
            if (iIntValue >= 50) {
                if (iIntValue == 50 || iIntValue % 500 == 0) {
                    m2.j("MicroMsg.imageloader.DefaultImageRetryDownloadListener", "Url %s retry over time %d current time:%d, then stop retry download", str, 50, Integer.valueOf(iIntValue));
                }
                return false;
            }
        } else {
            this.f66978a.a(str, 1);
        }
        return true;
    }
}
