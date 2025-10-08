package sf2;

import gf5.f7;

/* loaded from: classes2.dex */
public final class m0 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final f7 f355462d;

    public m0(f7 emojiInfo) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        this.f355462d = emojiInfo;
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
        return m0.class.getName().hashCode();
    }
}
