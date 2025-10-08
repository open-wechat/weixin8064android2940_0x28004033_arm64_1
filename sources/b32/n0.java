package b32;

import pp2.l9;

/* loaded from: classes2.dex */
public final class n0 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l9 f11585a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.s f11586b;

    public n0(l9 l9Var, com.tencent.mm.plugin.lite.s sVar) {
        this.f11585a = l9Var;
        this.f11586b = sVar;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        return this.f11585a.a(this.f11586b.f135535c, j16, str, obj, i16);
    }
}
