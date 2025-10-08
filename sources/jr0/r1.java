package jr0;

import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zj0.p0 f282863e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z7 f282864f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(zj0.p0 p0Var, z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282863e = p0Var;
        this.f282864f = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r1(this.f282863e, this.f282864f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282862d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc = this.f282864f.S;
            this.f282862d = 1;
            obj = this.f282863e.R(mJBeautyAdjustmentDesc, this);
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
