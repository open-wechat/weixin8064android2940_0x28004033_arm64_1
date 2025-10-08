package sf2;

import wq4.kr0;

/* loaded from: classes2.dex */
public final class h4 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final kr0 f355385d;

    /* renamed from: e, reason: collision with root package name */
    public final int f355386e;

    /* renamed from: f, reason: collision with root package name */
    public int f355387f;

    public h4(kr0 info, int i16, int i17) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f355385d = info;
        this.f355386e = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        h4 h4Var = obj instanceof h4 ? (h4) obj : null;
        return (h4Var == null || !kotlin.jvm.internal.o.b(h4Var.f355385d.getString(1), this.f355385d.getString(1))) ? -1 : 0;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return this.f355386e;
    }
}
