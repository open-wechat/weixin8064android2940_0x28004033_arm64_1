package qd2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import wq4.hr1;

/* loaded from: classes.dex */
public final class g0 extends t {

    /* renamed from: v, reason: collision with root package name */
    public final hr1 f335584v;

    public g0(hr1 data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f335584v = data;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.g a() {
        return this.f335624e;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.f b() {
        return this.f335584v;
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

    public final hr1 g() {
        return this.f335584v;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f335584v.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
