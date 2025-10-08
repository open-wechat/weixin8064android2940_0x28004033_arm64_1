package sf2;

import wq4.yb5;

/* loaded from: classes2.dex */
public final class j4 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final yb5 f355427d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f355428e;

    public j4(yb5 info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f355427d = info;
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
        return j4.class.getName().hashCode();
    }
}
