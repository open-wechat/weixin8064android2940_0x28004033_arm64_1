package cy0;

import com.tencent.mm.sdk.platformtools.m2;
import org.libpag.PAGFile;

/* loaded from: classes9.dex */
public final class i implements pj0.p {

    /* renamed from: a */
    public final /* synthetic */ m f206777a;

    /* renamed from: b */
    public final /* synthetic */ String f206778b;

    /* renamed from: c */
    public final /* synthetic */ String f206779c;

    /* renamed from: d */
    public final /* synthetic */ String f206780d;

    /* renamed from: e */
    public final /* synthetic */ us4.n f206781e;

    public i(m mVar, String str, String str2, String str3, us4.n nVar) {
        this.f206777a = mVar;
        this.f206778b = str;
        this.f206779c = str2;
        this.f206780d = str3;
        this.f206781e = nVar;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, pj0.u status) {
        dy0.e task = (dy0.e) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        m mVar = this.f206777a;
        String str = mVar.f206793a;
        StringBuilder sb6 = new StringBuilder("[onLoaderFin] finished tag:");
        sb6.append(this.f206778b);
        sb6.append(", url:");
        sb6.append(this.f206779c);
        sb6.append(", path:");
        String str2 = this.f206780d;
        sb6.append(str2);
        sb6.append('}');
        m2.j(str, sb6.toString(), null);
        boolean zE = m.e(mVar, str2);
        us4.n nVar = this.f206781e;
        if (zE) {
            nVar.a(PAGFile.Load(str2));
        } else {
            nVar.a(null);
        }
    }
}
