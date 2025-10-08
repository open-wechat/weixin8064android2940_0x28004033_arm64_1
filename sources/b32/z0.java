package b32;

import pp2.l9;

/* loaded from: classes2.dex */
public final class z0 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l9 f11678a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f11679b;

    public z0(l9 l9Var, kotlin.jvm.internal.h0 h0Var) {
        this.f11678a = l9Var;
        this.f11679b = h0Var;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public boolean onDispatch(long j16, String str, Object obj, int i16) {
        return this.f11678a.a(((com.tencent.mm.plugin.lite.s) this.f11679b.f292782d).f135535c, j16, str, obj, i16);
    }
}
