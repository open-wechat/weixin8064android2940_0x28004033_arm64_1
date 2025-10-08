package uq1;

import gf5.v3;
import gf5.w3;

/* loaded from: classes4.dex */
public final class e extends com.tencent.mm.ipcinvoker.wx_extension.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f374788d;

    /* renamed from: e, reason: collision with root package name */
    public final String f374789e;

    /* renamed from: f, reason: collision with root package name */
    public final int f374790f;

    public e(String data) {
        kotlin.jvm.internal.o.g(data, "data");
        v3 v3Var = new v3();
        v3Var.f245214d = data;
        v3Var.f245215e[2] = true;
        super(v3Var, new w3());
        this.f374788d = "EdgeSentinelRouter";
        this.f374789e = "/cgi-bin/mmfddataecappsvr/edgesentinelrouter";
        this.f374790f = 28220;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public int a() {
        return this.f374790f;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String b() {
        return this.f374788d;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String c() {
        return this.f374789e;
    }
}
