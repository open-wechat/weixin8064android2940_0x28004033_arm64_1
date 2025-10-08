package cy0;

import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class k implements pj0.p {

    /* renamed from: a */
    public final /* synthetic */ m f206787a;

    /* renamed from: b */
    public final /* synthetic */ String f206788b;

    /* renamed from: c */
    public final /* synthetic */ String f206789c;

    /* renamed from: d */
    public final /* synthetic */ String f206790d;

    /* renamed from: e */
    public final /* synthetic */ us4.n f206791e;

    public k(m mVar, String str, String str2, String str3, us4.n nVar) {
        this.f206787a = mVar;
        this.f206788b = str;
        this.f206789c = str2;
        this.f206790d = str3;
        this.f206791e = nVar;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, pj0.u status) {
        dy0.e task = (dy0.e) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        m mVar = this.f206787a;
        String str = mVar.f206793a;
        StringBuilder sb6 = new StringBuilder("[onLoaderFin] finished tag:");
        sb6.append(this.f206788b);
        sb6.append(", url:");
        sb6.append(this.f206789c);
        sb6.append(", path:");
        String str2 = this.f206790d;
        sb6.append(str2);
        sb6.append('}');
        m2.j(str, sb6.toString(), null);
        boolean zE = m.e(mVar, str2);
        us4.n nVar = this.f206791e;
        if (zE) {
            nVar.a(RfxPagFile.Load(str2));
        } else {
            nVar.a(null);
        }
    }
}
