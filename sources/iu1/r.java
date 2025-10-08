package iu1;

import android.content.res.Resources;

/* loaded from: classes12.dex */
public final class r extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f272513d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f272514e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f272515f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f272516g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(l0 l0Var, di5.l lVar, int i16, int i17) {
        super(2);
        this.f272513d = l0Var;
        this.f272514e = lVar;
        this.f272515f = i16;
        this.f272516g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ((Number) obj2).intValue();
        int i16 = this.f272515f | 1;
        i0.c(this.f272513d, this.f272514e, (j1.o) obj, i16, this.f272516g);
        return oh5.f0.f319900a;
    }
}
