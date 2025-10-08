package sf2;

import com.tencent.mm.plugin.finder.storage.id0;

/* loaded from: classes2.dex */
public final class z extends c75.w implements com.tencent.mm.plugin.finder.feed.model.internal.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final id0 f355698d;

    public z(id0 config) {
        kotlin.jvm.internal.o.g(config, "config");
        this.f355698d = config;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return Integer.MAX_VALUE;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return -8;
    }
}
