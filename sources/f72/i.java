package f72;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f226271d;

    /* renamed from: e */
    public int f226272e;

    /* renamed from: f */
    public final /* synthetic */ Object f226273f;

    /* renamed from: g */
    public final /* synthetic */ j f226274g;

    /* renamed from: h */
    public final /* synthetic */ long f226275h;

    /* renamed from: i */
    public final /* synthetic */ int f226276i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Object obj, j jVar, long j16, int i16, Continuation continuation) {
        super(2, continuation);
        this.f226273f = obj;
        this.f226274g = jVar;
        this.f226275h = j16;
        this.f226276i = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f226273f, this.f226274g, this.f226275h, this.f226276i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00ca  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f72.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
