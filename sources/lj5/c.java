package lj5;

import java.util.ArrayList;
import ti5.x1;

/* loaded from: classes14.dex */
public abstract class c implements o0 {

    /* renamed from: a */
    public final u0 f298413a;

    /* renamed from: b */
    public final ArrayList f298414b;

    /* renamed from: c */
    public final /* synthetic */ d f298415c;

    public c(d dVar, u0 signature) {
        kotlin.jvm.internal.o.g(signature, "signature");
        this.f298415c = dVar;
        this.f298413a = signature;
        this.f298414b = new ArrayList();
    }

    @Override // lj5.o0
    public void a() {
        ArrayList arrayList = this.f298414b;
        if (!arrayList.isEmpty()) {
            this.f298415c.f298419b.put(this.f298413a, arrayList);
        }
    }

    @Override // lj5.o0
    public m0 b(sj5.b classId, x1 source) {
        kotlin.jvm.internal.o.g(classId, "classId");
        kotlin.jvm.internal.o.g(source, "source");
        return this.f298415c.f298418a.r(classId, source, this.f298414b);
    }
}
