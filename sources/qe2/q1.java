package qe2;

import android.content.Context;
import kotlin.coroutines.Continuation;
import wq4.ur1;

/* loaded from: classes.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f336236d;

    /* renamed from: e, reason: collision with root package name */
    public Object f336237e;

    /* renamed from: f, reason: collision with root package name */
    public int f336238f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ur1 f336239g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a2 f336240h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f336241i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ j1 f336242m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(ur1 ur1Var, a2 a2Var, Context context, j1 j1Var, Continuation continuation) {
        super(2, continuation);
        this.f336239g = ur1Var;
        this.f336240h = a2Var;
        this.f336241i = context;
        this.f336242m = j1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q1(this.f336239g, this.f336240h, this.f336241i, this.f336242m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe2.q1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
