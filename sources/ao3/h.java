package ao3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import ph5.n0;
import xn3.a0;
import xn3.z;

/* loaded from: classes13.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f8281d;

    /* renamed from: e */
    public final /* synthetic */ j f8282e;

    /* renamed from: f */
    public final /* synthetic */ int f8283f;

    /* renamed from: g */
    public final /* synthetic */ String f8284g;

    public h(int i16, j jVar, int i17, String str) {
        this.f8281d = i16;
        this.f8282e = jVar;
        this.f8283f = i17;
        this.f8284g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.f8282e;
        long j16 = jVar.f8288e;
        xn3.n request = jVar.f8289f;
        int i16 = request.f425483a;
        int i17 = this.f8281d;
        a0 a0Var = new a0(i17, j16, i16);
        a0Var.f425492e = request.f425566f.f425519k;
        ArrayList arrayList = jVar.f8293m;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            ArrayList arrayList2 = a0Var.f425491d;
            z zVar = new z();
            kotlin.jvm.internal.o.g(request, "request");
            zVar.f425599a = request.f425485c;
            zVar.f425600b = request.f425484b;
            zVar.f425601c = request.a();
            zVar.f425602d = request.f425566f;
            zVar.f425606h = iIntValue;
            zVar.f425605g = 5;
            arrayList2.add(zVar);
        }
        m2.e("MicroMsg.AiScanImageRetrievalTask", "onRetrievalFailed source: %d, requestTrackIdList: %s", Integer.valueOf(i17), n0.e0(arrayList, ",", null, null, 0, null, null, 62, null));
        jVar.f8290g.k(a0Var, this.f8281d, jVar.f8288e, this.f8283f, this.f8284g);
    }
}
