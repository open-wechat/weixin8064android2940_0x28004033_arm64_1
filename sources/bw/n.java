package bw;

import android.content.Context;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.storage.i8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f18503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f18504e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f18505f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i8 f18506g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelimage.e0 f18507h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, String str, i8 i8Var, com.tencent.mm.modelimage.e0 e0Var, Continuation continuation) {
        super(2, continuation);
        this.f18504e = context;
        this.f18505f = str;
        this.f18506g = i8Var;
        this.f18507h = e0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f18504e, this.f18505f, this.f18506g, this.f18507h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f18503d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f18503d = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            com.tencent.mm.modelimage.m mVarGa = c2.ga();
            fw.b bVar = new fw.b(rVar);
            rVar.l(new fw.a(mVarGa, bVar));
            com.tencent.mm.modelimage.e0 e0Var = this.f18507h;
            mVarGa.c(e0Var.f66876a, p53.k1.a(this.f18506g), e0Var.f66883h, null, 0, bVar);
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
