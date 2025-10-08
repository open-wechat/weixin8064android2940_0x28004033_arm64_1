package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class hs extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ js f430849e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f430850f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f430851g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs(js jsVar, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f430849e = jsVar;
        this.f430850f = str;
        this.f430851g = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new hs(this.f430849e, this.f430850f, this.f430851g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((hs) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0173 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.hs.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
