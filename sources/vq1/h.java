package vq1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.at;

/* loaded from: classes12.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final h f385455d = new h();

    @Override // java.lang.Runnable
    public final void run() {
        xq1.g gVar = xq1.g.f426907a;
        at atVarE = gVar.e(16);
        if (atVarE != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - atVarE.f395098e;
            if (jCurrentTimeMillis > 86400000) {
                atVarE.f395098e = System.currentTimeMillis();
                gVar.n(16, atVarE);
                i iVar = i.f385456d;
                ArrayList arrayList = new ArrayList();
                sq1.d dVar = new sq1.d();
                dVar.f357941b = 16;
                dVar.f357943d = false;
                b bVar = new b(dVar);
                bVar.f385442b = 2;
                bVar.f385448h = "live_notify_get_config";
                bVar.f385443c = "live_notify_get_config";
                arrayList.add(bVar);
                iVar.d(16, arrayList, false);
                m2.j("MicroMsg.CgiReportService", "bizId = 16 start get config time " + jCurrentTimeMillis + '!', null);
            }
        }
    }
}
