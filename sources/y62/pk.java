package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class pk extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wk f431487e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk(wk wkVar, Continuation continuation) {
        super(2, continuation);
        this.f431487e = wkVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new pk(this.f431487e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((pk) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017a A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.pk.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
