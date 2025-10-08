package qd2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import wq4.h3;
import wq4.w12;

/* loaded from: classes3.dex */
public final class h0 extends t {
    public String A;
    public String B;
    public String C;
    public int D;
    public String E;
    public int F;
    public long G;

    /* renamed from: v, reason: collision with root package name */
    public w12 f335586v;

    /* renamed from: w, reason: collision with root package name */
    public long f335587w;

    /* renamed from: x, reason: collision with root package name */
    public h3 f335588x;

    /* renamed from: y, reason: collision with root package name */
    public String f335589y;

    /* renamed from: z, reason: collision with root package name */
    public String f335590z;

    public h0(w12 data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f335586v = data;
        this.f335587w = data.getLong(0);
        this.f335588x = (h3) this.f335586v.getCustom(1);
        this.f335589y = this.f335586v.getString(2);
        this.f335590z = this.f335586v.getString(3);
        this.A = this.f335586v.getString(4);
        this.B = this.f335586v.getString(5);
        this.C = this.f335586v.getString(6);
        this.D = this.f335586v.getInteger(7);
        String string = this.f335586v.getString(8);
        this.E = string == null ? "" : string;
        this.F = this.f335586v.getInteger(10);
        this.G = this.f335586v.getLong(11);
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.g a() {
        return this.f335624e;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.f b() {
        return this.f335586v;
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
        return this.f335586v.getLong(0);
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
