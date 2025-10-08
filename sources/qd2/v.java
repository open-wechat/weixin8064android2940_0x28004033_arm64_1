package qd2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes3.dex */
public final class v extends t {
    public final String A;

    /* renamed from: v, reason: collision with root package name */
    public final FinderJumpInfo f335639v;

    /* renamed from: w, reason: collision with root package name */
    public final String f335640w;

    /* renamed from: x, reason: collision with root package name */
    public final String f335641x;

    /* renamed from: y, reason: collision with root package name */
    public final String f335642y;

    /* renamed from: z, reason: collision with root package name */
    public final String f335643z;

    public v(FinderJumpInfo data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f335639v = data;
        this.f335640w = data.getRecommend_reason();
        this.f335641x = data.getWording();
        this.f335642y = data.getIcon_url();
        this.f335643z = data.getIcon_name();
        data.getSupport_share();
        String jump_id = data.getJump_id();
        this.A = jump_id == null ? "" : jump_id;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.g a() {
        return this.f335624e;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.f b() {
        return this.f335639v;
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
        return this.f335639v.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
