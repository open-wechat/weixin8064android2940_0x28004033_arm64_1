package sf2;

import wq4.e54;

/* loaded from: classes2.dex */
public final class d5 extends y {

    /* renamed from: f, reason: collision with root package name */
    public final e54 f355312f;

    public d5(e54 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f355312f = item;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f355312f.f397934d != null ? r0.hashCode() : 0;
    }

    @Override // c75.c
    public int h() {
        return d5.class.hashCode();
    }
}
