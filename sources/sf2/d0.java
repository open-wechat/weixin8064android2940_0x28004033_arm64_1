package sf2;

import wq4.ss0;

/* loaded from: classes2.dex */
public final class d0 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final ss0 f355304d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f355305e;

    public d0(ss0 collectionInfo) {
        kotlin.jvm.internal.o.g(collectionInfo, "collectionInfo");
        this.f355304d = collectionInfo;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof d0) && ((d0) obj).f355304d.getLong(0) == this.f355304d.getLong(0)) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f355304d.getLong(0);
    }

    @Override // c75.c
    public int h() {
        return d0.class.getName().hashCode();
    }
}
