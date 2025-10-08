package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f348296d;

    /* renamed from: e */
    public Object f348297e;

    /* renamed from: f */
    public Object f348298f;

    /* renamed from: g */
    public int f348299g;

    /* renamed from: h */
    public final /* synthetic */ c5 f348300h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f348300h = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r1(this.f348300h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00e0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0131  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.r1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
