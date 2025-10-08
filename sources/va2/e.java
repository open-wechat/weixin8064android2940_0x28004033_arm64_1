package va2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.th1;

/* loaded from: classes3.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f380559d;

    /* renamed from: e, reason: collision with root package name */
    public int f380560e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f380561f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ th1 f380562g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f380563h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(p pVar, th1 th1Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f380561f = pVar;
        this.f380562g = th1Var;
        this.f380563h = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f380561f, this.f380562g, this.f380563h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0151  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: va2.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
