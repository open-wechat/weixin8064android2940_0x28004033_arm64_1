package q65;

import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f333506d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f333506d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        e eVar = this.f333506d;
        long j16 = eVar.f333509c;
        return Long.valueOf(j16 > 0 ? eVar.f333508b / j16 : 0L);
    }
}
