package u32;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f369553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f369554e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f369555f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(b1 b1Var, String str, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f369553d = b1Var;
        this.f369554e = str;
        this.f369555f = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f369553d, this.f369554e, this.f369555f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z0 z0Var = (z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = b1.f369294i;
        b1 b1Var = this.f369553d;
        b1Var.a(this.f369554e);
        b1Var.f369297f = this.f369555f;
        b1Var.notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
