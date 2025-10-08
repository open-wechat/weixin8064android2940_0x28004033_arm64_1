package sf2;

import wq4.af0;

/* loaded from: classes9.dex */
public final class n0 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final af0 f355480d;

    public n0(af0 emojiInfo) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        this.f355480d = emojiInfo;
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
        return n0.class.getName().hashCode();
    }
}
