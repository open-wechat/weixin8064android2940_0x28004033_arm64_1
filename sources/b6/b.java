package b6;

import androidx.work.impl.WorkDatabase;
import c6.g0;
import c6.w;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WorkDatabase f12730d;

    /* renamed from: e */
    public final /* synthetic */ String f12731e;

    /* renamed from: f */
    public final /* synthetic */ d f12732f;

    public b(d dVar, WorkDatabase workDatabase, String str) {
        this.f12732f = dVar;
        this.f12730d = workDatabase;
        this.f12731e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVarI = ((g0) this.f12730d.n()).i(this.f12731e);
        if (wVarI == null || !wVarI.b()) {
            return;
        }
        synchronized (this.f12732f.f12737g) {
            ((HashMap) this.f12732f.f12740m).put(this.f12731e, wVarI);
            ((HashSet) this.f12732f.f12741n).add(wVarI);
            d dVar = this.f12732f;
            dVar.f12742o.b(dVar.f12741n);
        }
    }
}
