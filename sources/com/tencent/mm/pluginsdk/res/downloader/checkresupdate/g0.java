package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class g0 extends com.tencent.mm.pluginsdk.res.downloader.model.m {
    public g0(a aVar) {
        super(aVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zInterrupted;
        com.tencent.mm.pluginsdk.res.downloader.model.k kVar = this.f179389d;
        m2.j("MicroMsg.ResDownloader.CheckResUpdate.DecryptTask", "%s: decryptTask, entered", ((a) kVar).f179233a);
        a aVar = (a) kVar;
        int i16 = aVar.f179234b;
        int i17 = aVar.f179235c;
        int i18 = aVar.f179236d;
        if (i16 == 70) {
            return;
        }
        try {
            String strE = i0.e((a) kVar);
            if (!x8.K0(strE)) {
                p.c().h(i16, i17, strE, i18, ((a) kVar).f179244l);
                if (zInterrupted) {
                    return;
                } else {
                    return;
                }
            }
            up4.a.a(((a) kVar).f179238f + ".decrypted");
            up4.a.a(((a) kVar).f179238f + ".decompressed");
            if (Thread.interrupted()) {
                m2.j("MicroMsg.ResDownloader.CheckResUpdate.DecryptTask", "%s: decrypting and interrupted", ((a) kVar).f179233a);
                up4.a.a(((a) kVar).f179238f);
                up4.a.a(((a) kVar).f179238f + ".decrypted");
                up4.a.a(((a) kVar).f179238f + ".decompressed");
            }
            com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a.f179386d.post(new f0(this, (a) kVar));
        } finally {
            if (Thread.interrupted()) {
                m2.j("MicroMsg.ResDownloader.CheckResUpdate.DecryptTask", "%s: decrypting and interrupted", ((a) kVar).f179233a);
                up4.a.a(((a) kVar).f179238f);
                up4.a.a(((a) kVar).f179238f + ".decrypted");
                up4.a.a(((a) kVar).f179238f + ".decompressed");
            }
        }
    }
}
