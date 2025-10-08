package uk2;

import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.d4;
import zd2.c6;

/* loaded from: classes3.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f373790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f373791e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f373792f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(MMActivity mMActivity, h1 h1Var, Continuation continuation) {
        super(2, continuation);
        this.f373791e = mMActivity;
        this.f373792f = h1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f373791e, this.f373792f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h1 h1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f373790d;
        h1 h1Var2 = this.f373792f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d4 d4Var = d4.f334257a;
            MMActivity mMActivity = this.f373791e;
            tb2.e eVar = h1Var2.f373698f;
            boolean zV = h1Var2.v();
            boolean z16 = ((c6) h1Var2.f373698f.a(c6.class)).f443646g;
            long j16 = ((zd2.x0) h1Var2.f373698f.a(zd2.x0.class)).f444317q.getLong(0);
            long j17 = ((zd2.x0) h1Var2.f373698f.a(zd2.x0.class)).f444313m;
            String str = ((zd2.v0) h1Var2.f373698f.a(zd2.v0.class)).f444185n;
            byte[] bArr = ((zd2.x0) h1Var2.f373698f.a(zd2.x0.class)).f444314n;
            String str2 = ((zd2.v0) h1Var2.f373698f.a(zd2.v0.class)).E3;
            String str3 = ((zd2.v0) h1Var2.f373698f.a(zd2.v0.class)).f444126b5;
            this.f373790d = 1;
            h1Var = h1Var2;
            if (d4Var.h(mMActivity, eVar, zV, z16, j16, j17, str, bArr, str2, null, 3, str3, (4096 & 4096) != 0 ? Boolean.TRUE : null, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            h1Var = h1Var2;
        }
        h1Var.P();
        return oh5.f0.f319900a;
    }
}
