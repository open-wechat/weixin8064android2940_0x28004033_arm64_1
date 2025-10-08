package qd2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class y extends t {

    /* renamed from: v, reason: collision with root package name */
    public final rv1 f335646v;

    public y(rv1 data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f335646v = data;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.g a() {
        return this.f335624e;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.f b() {
        return this.f335646v;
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
        return this.f335646v.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
