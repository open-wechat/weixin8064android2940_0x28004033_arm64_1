package np0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f313132d;

    /* renamed from: e */
    public Object f313133e;

    /* renamed from: f */
    public int f313134f;

    /* renamed from: g */
    public final /* synthetic */ j2 f313135g;

    /* renamed from: h */
    public final /* synthetic */ String f313136h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(j2 j2Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f313135g = j2Var;
        this.f313136h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f313135g, this.f313136h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0214 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x022c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x022d A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: np0.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
