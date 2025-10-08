package ao3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.n0;
import xn3.a0;
import xn3.z;

/* loaded from: classes13.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8294d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f8295e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f8296f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f8297g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f8298h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f8299i;

    public n(int i16, p pVar, List list, int i17, int i18, String str) {
        this.f8294d = i16;
        this.f8295e = pVar;
        this.f8296f = list;
        this.f8297g = i17;
        this.f8298h = i18;
        this.f8299i = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f8295e;
        long j16 = pVar.f8305e;
        int i16 = pVar.f8306f.f425572g;
        int i17 = this.f8294d;
        a0 a0Var = new a0(i17, j16, i16);
        a0Var.f425492e = pVar.f8306f.f425571f.f425519k;
        Iterator it = this.f8296f.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            ArrayList arrayList = a0Var.f425491d;
            z zVar = new z();
            pVar.a(pVar.f8306f, zVar);
            zVar.f425606h = iIntValue;
            zVar.f425605g = 3;
            arrayList.add(zVar);
        }
        m2.e("MicroMsg.AiScanImageUploadTask", "onUploadFailed source: %d, scanImageType: %s, requestTrackIdList: %s", Integer.valueOf(i17), Integer.valueOf(pVar.f8306f.f425572g), n0.e0(this.f8296f, ",", null, null, 0, null, null, 62, null));
        pVar.f8307g.b(a0Var, this.f8294d, pVar.f8305e, this.f8297g, this.f8298h, this.f8299i);
    }
}
