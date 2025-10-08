package il1;

import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ jl1.d f270797d;

    /* renamed from: e */
    public final /* synthetic */ jl1.b f270798e;

    /* renamed from: f */
    public final /* synthetic */ long f270799f;

    public a(jl1.d dVar, jl1.b bVar, long j16) {
        this.f270797d = dVar;
        this.f270798e = bVar;
        this.f270799f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = d.f270810a;
        jl1.d dVar = this.f270797d;
        ArrayList arrayList = (ArrayList) map.get(dVar.f280858a);
        jl1.b bVar = this.f270798e;
        if (arrayList != null && !arrayList.isEmpty()) {
            String str = dVar.f280858a;
            arrayList.add(bVar);
            return;
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        arrayList.add(bVar);
        map.put(dVar.f280858a, arrayList);
        d.b(this.f270799f, dVar, bVar, false);
    }
}
