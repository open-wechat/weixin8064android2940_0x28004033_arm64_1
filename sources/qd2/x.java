package qd2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import wq4.mx1;

/* loaded from: classes3.dex */
public final class x extends t {

    /* renamed from: v, reason: collision with root package name */
    public mx1 f335645v;

    public x(mx1 promoteBuf) {
        kotlin.jvm.internal.o.g(promoteBuf, "promoteBuf");
        this.f335645v = promoteBuf;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.g a() {
        return this.f335624e;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.f b() {
        return this.f335645v;
    }

    @Override // dz0.sa
    public long c() {
        return this.f335623d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f335645v.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
