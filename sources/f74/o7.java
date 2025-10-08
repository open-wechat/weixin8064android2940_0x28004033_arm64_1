package f74;

import gf5.nb0;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class o7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f226888d;

    /* renamed from: e, reason: collision with root package name */
    public int f226889e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u7 f226890f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f226891g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ nb0 f226892h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(u7 u7Var, String str, nb0 nb0Var, Continuation continuation) {
        super(2, continuation);
        this.f226890f = u7Var;
        this.f226891g = str;
        this.f226892h = nb0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o7(this.f226890f, this.f226891g, this.f226892h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00df A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e0 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.o7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
