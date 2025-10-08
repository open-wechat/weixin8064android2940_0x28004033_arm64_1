package sg1;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f355852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f355853e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f355854f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f355855g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f355856h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ x0 f355857i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f355858m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(int i16, byte[] bArr, byte[] bArr2, String str, x0 x0Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f355853e = i16;
        this.f355854f = bArr;
        this.f355855g = bArr2;
        this.f355856h = str;
        this.f355857i = x0Var;
        this.f355858m = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f355853e, this.f355854f, this.f355855g, this.f355856h, this.f355857i, this.f355858m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg1.k0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
