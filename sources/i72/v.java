package i72;

import kotlin.coroutines.Continuation;
import wq4.fd1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f267963d;

    /* renamed from: e, reason: collision with root package name */
    public Object f267964e;

    /* renamed from: f, reason: collision with root package name */
    public int f267965f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f267966g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ th1 f267967h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ fd1 f267968i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f267969m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ byte[] f267970n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.a f267971o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(r0 r0Var, th1 th1Var, fd1 fd1Var, int i16, byte[] bArr, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f267966g = r0Var;
        this.f267967h = th1Var;
        this.f267968i = fd1Var;
        this.f267969m = i16;
        this.f267970n = bArr;
        this.f267971o = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f267966g, this.f267967h, this.f267968i, this.f267969m, this.f267970n, this.f267971o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0237  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
