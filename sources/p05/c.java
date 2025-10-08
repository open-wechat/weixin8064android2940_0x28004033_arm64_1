package p05;

import bu0.x2;
import com.tencent.mm.storage.q3;
import nt0.n8;

/* loaded from: classes7.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d f323591d;

    public c(d dVar) {
        this.f323591d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        cu0.g gVarFa = x2.Fa();
        d dVar = this.f323591d;
        gVarFa.O0(dVar.f323592d.f323602m);
        if (x2.Fa().d1(dVar.f323592d.f323601i) <= 0) {
            ((q3) n8.b().s()).k(dVar.f323592d.f323601i);
        }
    }
}
