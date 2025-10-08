package sf2;

import wq4.io2;

/* loaded from: classes2.dex */
public final class g4 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final io2 f355372d;

    public g4(io2 divider) {
        kotlin.jvm.internal.o.g(divider, "divider");
        this.f355372d = divider;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f355372d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return this.f355372d.getInteger(2);
    }
}
