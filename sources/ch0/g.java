package ch0;

import com.tencent.mm.modelbase.o;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f23787d;

    /* renamed from: e, reason: collision with root package name */
    public Object f23788e;

    /* renamed from: f, reason: collision with root package name */
    public Object f23789f;

    /* renamed from: g, reason: collision with root package name */
    public int f23790g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.i f23791h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f65.d f23792i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.f f23793m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(com.tencent.mm.modelbase.i iVar, f65.d dVar, com.tencent.mm.protobuf.f fVar, Continuation continuation) {
        super(2, continuation);
        this.f23791h = iVar;
        this.f23792i = dVar;
        this.f23793m = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f23791h, this.f23792i, this.f23793m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f23790g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.modelbase.i iVar = this.f23791h;
            this.f23787d = iVar;
            f65.d dVar = this.f23792i;
            this.f23788e = dVar;
            com.tencent.mm.protobuf.f fVar = this.f23793m;
            this.f23789f = fVar;
            this.f23790g = 1;
            r rVar = new r(uh5.f.b(this), 1);
            rVar.j();
            o oVar = iVar.f66557f;
            int i17 = oVar != null ? oVar.f66623d : 0;
            ma5.g gVarJ = iVar.j();
            gVarJ.L(dVar, new e(i17, fVar, gVarJ, rVar));
            rVar.l(new f(gVarJ));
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
