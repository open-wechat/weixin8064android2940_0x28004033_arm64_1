package y62;

import kotlin.coroutines.Continuation;

/* renamed from: y62.do, reason: invalid class name */
/* loaded from: classes.dex */
public final class Cdo extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f430477d;

    /* renamed from: e, reason: collision with root package name */
    public int f430478e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ to f430479f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f430480g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cdo(to toVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f430479f = toVar;
        this.f430480g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new Cdo(this.f430479f, this.f430480g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((Cdo) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00fd  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.Cdo.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
