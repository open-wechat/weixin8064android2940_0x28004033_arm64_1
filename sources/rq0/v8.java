package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f348429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y8 f348430e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJTime f348431f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f348432g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MJTimeRange f348433h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f348434i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(boolean z16, y8 y8Var, MJTime mJTime, int i16, MJTimeRange mJTimeRange, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f348429d = z16;
        this.f348430e = y8Var;
        this.f348431f = mJTime;
        this.f348432g = i16;
        this.f348433h = mJTimeRange;
        this.f348434i = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v8(this.f348429d, this.f348430e, this.f348431f, this.f348432g, this.f348433h, this.f348434i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f348429d;
        y8 y8Var = this.f348430e;
        if (z16 && !y8Var.e4()) {
            return Boolean.FALSE;
        }
        y8 y8Var2 = this.f348430e;
        boolean zBooleanValue = ((Boolean) kotlinx.coroutines.l.e(y8Var2.f348522x, new u8(y8Var2, this.f348431f, this.f348432g, this.f348433h, this.f348434i, null))).booleanValue();
        if (zBooleanValue) {
            b7 b7Var = b7.f347809h;
            y8Var.B = b7Var;
            y8Var.f348524z.postValue(b7Var);
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
