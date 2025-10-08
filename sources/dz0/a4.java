package dz0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.vt2;

/* loaded from: classes2.dex */
public final class a4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f217057d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(String str, Continuation continuation) {
        super(2, continuation);
        this.f217057d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a4(this.f217057d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        byte[] bArr;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ad0.g gVar = (ad0.g) ph5.n0.X(ap.p0.a((ap.i) mVarC, this.f217057d, null));
        if (gVar == null || (bArr = gVar.f2494e) == null) {
            return null;
        }
        return new vt2().parseFrom(bArr);
    }
}
