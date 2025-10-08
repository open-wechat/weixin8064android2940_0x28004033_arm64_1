package sf2;

import wq4.vb5;

/* loaded from: classes2.dex */
public final class t extends c75.w implements com.tencent.mm.plugin.finder.feed.model.internal.r0 {

    /* renamed from: d, reason: collision with root package name */
    public vb5 f355599d;

    public t(vb5 tags) {
        kotlin.jvm.internal.o.g(tags, "tags");
        this.f355599d = tags;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 2147483646;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return -6;
    }
}
