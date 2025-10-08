package sf2;

import wq4.qv3;

/* loaded from: classes.dex */
public final class b2 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final qv3 f355271d;

    public b2(qv3 lbsLife) {
        kotlin.jvm.internal.o.g(lbsLife, "lbsLife");
        this.f355271d = lbsLife;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof qv3) && kotlin.jvm.internal.o.b(((qv3) obj).f408526d, this.f355271d.f408526d)) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
