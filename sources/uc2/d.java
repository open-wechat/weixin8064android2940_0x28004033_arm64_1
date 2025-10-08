package uc2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f372070d;

    /* renamed from: e, reason: collision with root package name */
    public Object f372071e;

    /* renamed from: f, reason: collision with root package name */
    public Object f372072f;

    /* renamed from: g, reason: collision with root package name */
    public int f372073g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r f372074h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f372075i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f372076m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.q f372077n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(r rVar, int i16, long j16, di5.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f372074h = rVar;
        this.f372075i = i16;
        this.f372076m = j16;
        this.f372077n = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f372074h, this.f372075i, this.f372076m, this.f372077n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uc2.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
