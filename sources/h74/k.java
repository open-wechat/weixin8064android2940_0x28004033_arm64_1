package h74;

import b94.u3;
import b94.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.WeakPtr;
import java.util.Iterator;

/* loaded from: classes15.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f259698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f259699e;

    public k(o oVar, di5.l lVar) {
        this.f259698d = oVar;
        this.f259699e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u3.a(v3.f13529a, "RecordStart", false, 0L, null, 14, null);
        StringBuilder sb6 = new StringBuilder("start, ");
        o oVar = this.f259698d;
        sb6.append(oVar.f259709i);
        m2.j("MicroMsg.AudioRecorderImpl", sb6.toString(), null);
        wk.w wVar = new wk.w(oVar.f259704d, oVar.f259705e, oVar.f259706f);
        wVar.f392697y = oVar.f259713p;
        oVar.f259714q = wVar;
        if (oVar.f259715r == 0) {
            wk.w wVar2 = oVar.f259714q;
            kotlin.jvm.internal.o.d(wVar2);
            oVar.f259715r = (((wVar2.f392679g * wVar2.f392680h) * wVar2.f392678f) / 1000) * 2;
        }
        boolean z16 = oVar.f259709i;
        di5.l lVar = this.f259699e;
        if (!z16) {
            wk.w wVar3 = oVar.f259714q;
            if (!((wVar3 == null || wVar3.k()) ? false : true)) {
                m2.j("MicroMsg.AudioRecorderImpl", "started", null);
                Iterator it = oVar.f259711n.iterator();
                while (it.hasNext()) {
                    b94.y yVar = (b94.y) ((WeakPtr) it.next()).lock();
                    if (yVar != null) {
                        yVar.G();
                    }
                }
                oVar.f259708h = false;
                oVar.f259709i = true;
                oVar.f259710m = 0L;
                oVar.f259707g = false;
                if (lVar != null) {
                    lVar.invoke("");
                    return;
                }
                return;
            }
        }
        if (lVar != null) {
            lVar.invoke("isRunning or MMPcmRecorder start error");
        }
    }
}
