package c72;

import kotlin.coroutines.Continuation;
import wq4.ux3;

/* loaded from: classes13.dex */
public final class h2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f20069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ux3 f20070e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ od2.u1 f20071f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l2 f20072g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(ux3 ux3Var, od2.u1 u1Var, l2 l2Var, Continuation continuation) {
        super(2, continuation);
        this.f20070e = ux3Var;
        this.f20071f = u1Var;
        this.f20072g = l2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h2(this.f20070e, this.f20071f, this.f20072g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0104 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0116  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c72.h2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
