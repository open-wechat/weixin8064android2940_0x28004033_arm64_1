package hi2;

import sf2.j5;

/* loaded from: classes2.dex */
public final class i1 implements j5 {

    /* renamed from: d */
    public final j5 f261818d;

    /* renamed from: e */
    public final int f261819e;

    public i1(p1 p1Var, j5 data, int i16) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f261818d = data;
        this.f261819e = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f261818d.getItemId();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
