package qd2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import wq4.db1;

/* loaded from: classes3.dex */
public final class w extends t {

    /* renamed from: v, reason: collision with root package name */
    public final db1 f335644v;

    public w(db1 data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f335644v = data;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.g a() {
        return this.f335624e;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.f b() {
        return this.f335644v;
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
        return this.f335644v.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
