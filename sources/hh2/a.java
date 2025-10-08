package hh2;

import oh5.f0;

/* loaded from: classes9.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ z f261637d;

    /* renamed from: e */
    public final /* synthetic */ long f261638e;

    /* renamed from: f */
    public final /* synthetic */ boolean f261639f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(z zVar, long j16, boolean z16) {
        super(1);
        this.f261637d = zVar;
        this.f261638e = j16;
        this.f261639f = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f261637d.f261690J = false;
        qh2.o.f337059a.e(5, System.currentTimeMillis() - this.f261638e, this.f261639f);
        return f0.f319900a;
    }
}
