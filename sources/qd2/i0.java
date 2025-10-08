package qd2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import wq4.pr0;

/* loaded from: classes3.dex */
public final class i0 extends t {

    /* renamed from: v */
    public final pr0 f335592v;

    public i0(pr0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f335592v = data;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.g a() {
        return this.f335624e;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.f b() {
        return this.f335592v;
    }

    @Override // dz0.sa
    public long c() {
        return this.f335623d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof i0) && ((i0) obj).f335592v.getLong(0) == this.f335592v.getLong(0)) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f335592v.getLong(0);
    }

    @Override // c75.c
    public int h() {
        return 3;
    }
}
