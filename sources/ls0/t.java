package ls0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f300000d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f300001e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJTime f300002f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJTimeRange f300003g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f300004h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f300005i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(a0 a0Var, MJTime mJTime, MJTimeRange mJTimeRange, boolean z16, int i16, Continuation continuation) {
        super(2, continuation);
        this.f300001e = a0Var;
        this.f300002f = mJTime;
        this.f300003g = mJTimeRange;
        this.f300004h = z16;
        this.f300005i = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f300001e, this.f300002f, this.f300003g, this.f300004h, this.f300005i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300000d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MJTime mJTime = this.f300002f;
            MJTimeRange mJTimeRange = this.f300003g;
            boolean z16 = this.f300004h;
            int i17 = this.f300005i;
            this.f300000d = 1;
            a0 a0Var = this.f300001e;
            a0Var.getClass();
            obj = pc.f("2005", new k(a0Var, mJTimeRange, mJTime, i17, z16), this);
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
