package lj5;

import java.util.ArrayList;
import ti5.x1;

/* loaded from: classes14.dex */
public final class k implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f298450a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f298451b;

    public k(l lVar, ArrayList arrayList) {
        this.f298450a = lVar;
        this.f298451b = arrayList;
    }

    @Override // lj5.o0
    public void a() {
    }

    @Override // lj5.o0
    public m0 b(sj5.b classId, x1 source) {
        kotlin.jvm.internal.o.g(classId, "classId");
        kotlin.jvm.internal.o.g(source, "source");
        return this.f298450a.r(classId, source, this.f298451b);
    }
}
