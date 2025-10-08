package oe2;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f318957d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f318958e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f318959f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f318960g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ mj0.n f318961h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(kotlin.jvm.internal.h0 h0Var, Bitmap bitmap, mj0.n nVar, Continuation continuation) {
        super(2, continuation);
        this.f318959f = h0Var;
        this.f318960g = bitmap;
        this.f318961h = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h1 h1Var = new h1(this.f318959f, this.f318960g, this.f318961h, continuation);
        h1Var.f318958e = obj;
        return h1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.h0 h0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f318957d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f318958e;
            zk5.w wVarA = zk5.z.a(0, null, null, 7, null);
            o65.p pVar = new o65.p();
            Bitmap bitmap = this.f318960g;
            kotlin.jvm.internal.o.d(bitmap);
            pVar.k(bitmap);
            this.f318961h.getClass();
            int width = bitmap.getWidth();
            pVar.i(width, fi5.d.b(((width * 1.0f) * bitmap.getHeight()) / bitmap.getWidth()));
            pVar.d();
            pVar.f316972q = new e1(pVar);
            pVar.f316957b.d();
            pVar.h(new g1(x0Var, wVarA, bitmap));
            kotlin.jvm.internal.h0 h0Var2 = this.f318959f;
            this.f318958e = h0Var2;
            this.f318957d = 1;
            Object objN = ((zk5.k) wVarA).n(this);
            if (objN == aVar) {
                return aVar;
            }
            h0Var = h0Var2;
            obj = objN;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h0Var = (kotlin.jvm.internal.h0) this.f318958e;
            ResultKt.throwOnFailure(obj);
        }
        h0Var.f292782d = obj;
        return oh5.f0.f319900a;
    }
}
