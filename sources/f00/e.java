package f00;

import com.tencent.mm.storage.i8;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import sn0.g0;
import vh5.l;

/* loaded from: classes12.dex */
public final class e extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f224750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f224751e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h00.f f224752f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, h00.f fVar, Continuation continuation) {
        super(2, continuation);
        this.f224751e = hVar;
        this.f224752f = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f224751e, this.f224752f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objI3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f224750d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h00.f fVar = this.f224752f;
            String str = fVar.f257209a;
            long j16 = fVar.f257210b;
            h00.b bVar = fVar.f257214f;
            i00.a aVar2 = fVar.f257211c;
            this.f224750d = 1;
            h hVar = this.f224751e;
            hVar.getClass();
            i8 i8VarL = g0.U0.l(str, j16);
            if (i8VarL == null || (objI3 = hVar.I3(i8VarL, hVar.J3(str, j16), bVar, aVar2, this)) != aVar) {
                objI3 = f0Var;
            }
            if (objI3 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
