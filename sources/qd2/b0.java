package qd2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes.dex */
public final class b0 extends t {

    /* renamed from: v, reason: collision with root package name */
    public FinderJumpInfo f335569v;

    /* renamed from: w, reason: collision with root package name */
    public final int f335570w;

    public b0(FinderJumpInfo data, int i16) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f335569v = data;
        this.f335570w = i16;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.g a() {
        return this.f335624e;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.f b() {
        return this.f335569v;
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

    public final Integer g() {
        return this.f335570w == 15 ? 11 : null;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f335569v.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
