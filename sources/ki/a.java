package ki;

import com.tencent.matrix.trace.core.AppMethodBeat;
import com.tencent.matrix.trace.tracer.TouchEventLagTracer;
import li.c;
import ni.o;
import ri.q;

/* loaded from: classes11.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f289567d;

    public a(b bVar) {
        this.f289567d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f289567d;
        c cVar = bVar.f289568h;
        if (cVar.f298245b || cVar.f298246c) {
            AppMethodBeat.getInstance().onStart();
        } else {
            AppMethodBeat.getInstance().forceStop();
        }
        o.f311543n.e();
        c cVar2 = bVar.f289568h;
        if (cVar2.f298247d) {
            bVar.f289572o.g();
        }
        if (cVar2.f298248e) {
            q qVar = new q(cVar2);
            bVar.getClass();
            qVar.g();
        }
        if (cVar2.f298249f) {
            TouchEventLagTracer touchEventLagTracer = new TouchEventLagTracer(cVar2);
            bVar.getClass();
            touchEventLagTracer.g();
        }
        cVar2.getClass();
        cVar2.getClass();
        if (cVar2.f298245b) {
            bVar.f289569i.g();
        }
        if (cVar2.f298246c) {
            bVar.f289570m.g();
        }
        cVar2.getClass();
    }
}
