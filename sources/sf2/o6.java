package sf2;

/* loaded from: classes2.dex */
public final class o6 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final n6 f355511d;

    public o6(n6 model) {
        kotlin.jvm.internal.o.g(model, "model");
        this.f355511d = model;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof o6) && ((o6) obj).f355511d.f355496j == this.f355511d.f355496j) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return this.f355511d.f355491e.ordinal();
    }
}
