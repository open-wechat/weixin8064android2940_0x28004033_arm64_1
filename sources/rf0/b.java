package rf0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f344874d;

    public b(c cVar) {
        this.f344874d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        synchronized (this.f344874d.f344875d) {
            e eVar = e.f344876f;
            synchronized (eVar) {
                z16 = eVar.f344880d;
            }
            if (z16) {
                m2.j("Kara.DiscoveryReddotEnv", "clear res", null);
                eVar.a();
            }
        }
    }
}
