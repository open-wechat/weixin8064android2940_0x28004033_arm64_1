package qe2;

import android.content.Context;
import kotlin.coroutines.Continuation;
import wq4.ur1;

/* loaded from: classes.dex */
public final class w1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f336303d;

    /* renamed from: e, reason: collision with root package name */
    public int f336304e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a2 f336305f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f336306g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ur1 f336307h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f336308i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(a2 a2Var, Context context, ur1 ur1Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f336305f = a2Var;
        this.f336306g = context;
        this.f336307h = ur1Var;
        this.f336308i = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w1(this.f336305f, this.f336306g, this.f336307h, this.f336308i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe2.w1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
