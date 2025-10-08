package pw1;

import android.util.Base64;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f331229d;

    public e(n nVar) {
        this.f331229d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        n nVar = this.f331229d;
        for (ww1.b bVar : ((HashMap) nVar.f331242d).values()) {
            if (ym5.l.e(bVar.f417770k) && !ym5.l.e(bVar.f417771l)) {
                String strC = kw1.i.c(bVar.f417771l);
                if (ym5.l.e(strC)) {
                    xw1.a.g(false);
                } else {
                    try {
                        bVar.f417770k = new String(Base64.decode(strC, 0), rv.f32703b);
                        n.aa(nVar);
                        xw1.a.g(true);
                    } catch (Exception e16) {
                        m2.e("EdgeComputingConfigService", "EdgeComputingConfigService [tryToDownloadScript] throw Exception : " + e16.getMessage(), null);
                        xw1.a.g(false);
                    }
                }
            }
        }
        for (ww1.c cVar : ((HashMap) nVar.f331243e).values()) {
            if (ym5.l.e(cVar.f417776c) && !ym5.l.e(cVar.f417777d)) {
                String strC2 = kw1.i.c(cVar.f417777d);
                if (ym5.l.e(strC2)) {
                    xw1.a.g(false);
                } else {
                    try {
                        cVar.f417776c = new String(Base64.decode(strC2, 0), rv.f32703b);
                        nVar.sa();
                        xw1.a.g(true);
                    } catch (Exception e17) {
                        m2.e("EdgeComputingConfigService", "EdgeComputingConfigService [tryToDownloadScript] throw Exception : " + e17.getMessage(), null);
                        xw1.a.g(false);
                    }
                }
            }
        }
    }
}
