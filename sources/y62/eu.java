package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class eu extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f430573d;

    /* renamed from: e, reason: collision with root package name */
    public Object f430574e;

    /* renamed from: f, reason: collision with root package name */
    public int f430575f;

    /* renamed from: g, reason: collision with root package name */
    public int f430576g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ju f430577h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu(ju juVar, Continuation continuation) {
        super(2, continuation);
        this.f430577h = juVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new eu(this.f430577h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((eu) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0160  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.eu.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
