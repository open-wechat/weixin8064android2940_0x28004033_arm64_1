package iu1;

import android.content.res.Resources;

/* loaded from: classes12.dex */
public final class q extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f272509d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f272510e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f272511f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f272512g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(l0 l0Var, di5.l lVar, int i16, int i17) {
        super(2);
        this.f272509d = l0Var;
        this.f272510e = lVar;
        this.f272511f = i16;
        this.f272512g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ((Number) obj2).intValue();
        int i16 = this.f272511f | 1;
        i0.c(this.f272509d, this.f272510e, (j1.o) obj, i16, this.f272512g);
        return oh5.f0.f319900a;
    }
}
