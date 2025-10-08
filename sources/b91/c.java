package b91;

import java.util.LinkedList;
import ki5.v;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.u;

/* loaded from: classes8.dex */
public abstract class c {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ v[] f13178c = {i0.d(new u(c.class, "qualitySession", "getQualitySession()Lcom/tencent/mm/plugin/appbrand/report/quality/QualitySession;", 0))};

    /* renamed from: a, reason: collision with root package name */
    public final d91.a f13179a = new d91.a("qualitySession", false, new b(this));

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f13180b = new LinkedList();

    public void a(ql3.a struct) {
        boolean z16;
        kotlin.jvm.internal.o.g(struct, "struct");
        d91.a aVar = this.f13179a;
        synchronized (aVar) {
            z16 = aVar.f209188d != null;
        }
        if (z16) {
            struct.k();
        } else {
            synchronized (this.f13180b) {
                this.f13180b.add(struct);
            }
        }
    }
}
