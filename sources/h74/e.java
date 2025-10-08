package h74;

import b94.u3;
import b94.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.WeakPtr;
import java.util.Iterator;

/* loaded from: classes15.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f259689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f259690e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f259691f;

    public e(o oVar, c cVar, int i16) {
        this.f259689d = oVar;
        this.f259690e = cVar;
        this.f259691f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f259689d;
        if (oVar.f259707g) {
            m2.s("MicroMsg.AudioRecorderImpl", "already get final", null);
            return;
        }
        boolean z16 = ((double) this.f259691f) < ((double) oVar.f259715r) * 0.8d;
        c cVar = this.f259690e;
        cVar.f13515f = z16;
        cVar.notifyFieldUpdated(2);
        oVar.f259707g = cVar.f13515f;
        di5.l lVar = oVar.f259712o;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf((int) cVar.f13514e));
        }
        m2.j("MicroMsg.AudioRecorderImpl", "run: " + oVar.f259709i + ", pp: " + cVar.f13514e + ", final: " + cVar.f13515f + ", data: " + cVar.f259686g, null);
        if (!oVar.f259708h) {
            oVar.f259708h = true;
            u3.a(v3.f13529a, "RecordFirstBuffer", false, 0L, null, 14, null);
        }
        Iterator it = oVar.f259711n.iterator();
        while (it.hasNext()) {
            b94.y yVar = (b94.y) ((WeakPtr) it.next()).lock();
            if (yVar != null) {
                yVar.d0(cVar);
            }
        }
    }
}
