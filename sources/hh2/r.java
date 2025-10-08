package hh2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f261663d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f261664e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f261665f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f261666g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f261667h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f261668i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(z zVar, com.tencent.mm.modelbase.f fVar, boolean z16, long j16, di5.l lVar, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f261663d = zVar;
        this.f261664e = fVar;
        this.f261665f = z16;
        this.f261666g = j16;
        this.f261667h = lVar;
        this.f261668i = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f261663d, this.f261664e, this.f261665f, this.f261666g, this.f261667h, this.f261668i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r rVar = (r) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        rVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0287  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 753
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hh2.r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
