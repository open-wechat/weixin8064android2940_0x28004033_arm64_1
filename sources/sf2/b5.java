package sf2;

import wq4.cu2;

/* loaded from: classes2.dex */
public final class b5 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final cu2 f355273d;

    public b5(cu2 productInfo) {
        kotlin.jvm.internal.o.g(productInfo, "productInfo");
        this.f355273d = productInfo;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        b5 b5Var = obj instanceof b5 ? (b5) obj : null;
        return (b5Var == null || b5Var.f355273d.getLong(0) != this.f355273d.getLong(0)) ? -1 : 0;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return b5.class.hashCode();
    }
}
