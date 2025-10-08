package sf2;

import gf5.f7;

/* loaded from: classes2.dex */
public final class n implements bq.a0, j5 {

    /* renamed from: d, reason: collision with root package name */
    public final f7 f355479d;

    public n(f7 data, boolean z16) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f355479d = data;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return n.class.getName().hashCode();
    }
}
