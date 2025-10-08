package y62;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.rg1;

/* loaded from: classes3.dex */
public final class pb extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f431473d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f431474e;

    /* renamed from: f */
    public final /* synthetic */ rg1 f431475f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb(Bitmap bitmap, Bitmap bitmap2, rg1 rg1Var, Continuation continuation) {
        super(2, continuation);
        this.f431473d = bitmap;
        this.f431474e = bitmap2;
        this.f431475f = rg1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new pb(this.f431473d, this.f431474e, this.f431475f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((pb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        rg1 rg1Var = this.f431475f;
        Bitmap bitmap = this.f431473d;
        if (bitmap != null) {
            qb2.nc ncVar = qb2.nc.f334681a;
            qb2.nc.f334710v.put(rg1Var.getInteger(0) + "_white", bitmap);
        }
        Bitmap bitmap2 = this.f431474e;
        if (bitmap2 == null) {
            return null;
        }
        qb2.nc ncVar2 = qb2.nc.f334681a;
        qb2.nc.f334710v.put(rg1Var.getInteger(0) + "_#DEE9FF", bitmap2);
        return oh5.f0.f319900a;
    }
}
