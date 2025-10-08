package y62;

import wq4.u32;

/* loaded from: classes3.dex */
public final class t extends qb2.y8 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f431741b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, Class cls) {
        super(cls);
        this.f431741b = uVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        u32 result = (u32) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        u uVar = this.f431741b;
        com.tencent.mm.sdk.platformtools.m2.j(uVar.f431868m, "polling success, enable_show_guide_info:" + result.getBoolean(0) + ", guide_wording:" + result.getString(1), null);
        uVar.f431869n = result;
    }
}
