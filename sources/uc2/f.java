package uc2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f372081d;

    /* renamed from: e, reason: collision with root package name */
    public Object f372082e;

    /* renamed from: f, reason: collision with root package name */
    public Object f372083f;

    /* renamed from: g, reason: collision with root package name */
    public int f372084g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r f372085h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f372086i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.q f372087m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(r rVar, long j16, di5.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f372085h = rVar;
        this.f372086i = j16;
        this.f372087m = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f372085h, this.f372086i, this.f372087m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0121  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uc2.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
