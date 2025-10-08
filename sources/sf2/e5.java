package sf2;

import wq4.l54;

/* loaded from: classes2.dex */
public final class e5 extends y {

    /* renamed from: f, reason: collision with root package name */
    public final l54 f355333f;

    public e5(l54 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f355333f = item;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f355333f.f403761d != null ? r0.hashCode() : 0;
    }

    @Override // c75.c
    public int h() {
        return e5.class.hashCode();
    }
}
