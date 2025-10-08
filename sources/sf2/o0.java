package sf2;

import java.util.List;

/* loaded from: classes2.dex */
public final class o0 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public List f355497d;

    public o0(List emojiInfos) {
        kotlin.jvm.internal.o.g(emojiInfos, "emojiInfos");
        this.f355497d = emojiInfos;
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
        return o0.class.getName().hashCode();
    }
}
