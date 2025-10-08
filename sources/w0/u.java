package w0;

import j1.d5;

/* loaded from: classes12.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f388054d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d5 f388055e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(boolean z16, d5 d5Var) {
        super(1);
        this.f388054d = z16;
        this.f388055e = d5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long j16 = ((z1.e) obj).f441011a;
        if (this.f388054d) {
            ((di5.a) this.f388055e.getValue()).invoke();
        }
        return oh5.f0.f319900a;
    }
}
