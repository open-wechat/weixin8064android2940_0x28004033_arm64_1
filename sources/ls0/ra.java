package ls0;

import com.tencent.maas.camstudio.MJCamoSession;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class ra extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299972d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJCamoSession f299973e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra(MJCamoSession mJCamoSession, Continuation continuation) {
        super(2, continuation);
        this.f299973e = mJCamoSession;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ra(this.f299973e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ra) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299972d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qa qaVar = new qa(this.f299973e);
            this.f299972d = 1;
            if (j.b("1023", qaVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
