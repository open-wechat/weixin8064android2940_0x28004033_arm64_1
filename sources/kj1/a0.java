package kj1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f290512d;

    public a0(y yVar) {
        this.f290512d = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        y yVar = this.f290512d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                if (yVar.f290560f) {
                    m2.j("MicroMsg.Box.PluginBox", "flight number is loading", null);
                } else {
                    m2.j("MicroMsg.Box.PluginBox", "start to load flight number", null);
                    yVar.f290560f = true;
                    if (!w6.k(y.ga())) {
                        m2.j("MicroMsg.Box.PluginBox", "flight number file not exist", null);
                        return;
                    }
                    String[] strArrSplit = new String(w6.O(y.ga(), 0, -1)).split("\n");
                    com.tencent.mm.pluginsdk.ui.span.m mVar = com.tencent.mm.pluginsdk.ui.span.m.f180794d;
                    mVar.f180797c = null;
                    mVar.f180795a = 0;
                    mVar.f180796b = 0;
                    for (int i16 = 0; i16 < strArrSplit.length; i16++) {
                        if (!x8.K0(strArrSplit[i16])) {
                            mVar.a(strArrSplit[i16]);
                        }
                    }
                    yVar.getClass();
                    m2.j("MicroMsg.Box.PluginBox", "load flight number success NodeCount\uff1a%d CharacterCount\uff1a%d useTime: %d", Integer.valueOf(mVar.f180796b), Integer.valueOf(mVar.f180795a), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                }
            } catch (Exception e16) {
                lj1.a.a(0);
                m2.n("MicroMsg.Box.PluginBox", e16, e16.getMessage(), new Object[0]);
            }
        } finally {
            yVar.f290560f = false;
        }
    }
}
