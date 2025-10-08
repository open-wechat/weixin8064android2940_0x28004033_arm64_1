package g1;

import f1.u1;

/* loaded from: classes12.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f234793d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f234794e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(boolean z16, long j16) {
        super(1);
        this.f234793d = z16;
        this.f234794e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u2.o0 semantics = (u2.o0) obj;
        kotlin.jvm.internal.o.g(semantics, "$this$semantics");
        ((u2.k) semantics).g(y.f234894c, new x(this.f234793d ? u1.SelectionStart : u1.SelectionEnd, this.f234794e, null));
        return oh5.f0.f319900a;
    }
}
