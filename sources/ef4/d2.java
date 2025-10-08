package ef4;

import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f220951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeCoinIncomeDetailView f220952e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(WeCoinIncomeDetailView weCoinIncomeDetailView, Continuation continuation) {
        super(2, continuation);
        this.f220952e = weCoinIncomeDetailView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d2(this.f220952e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f220951d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            WeCoinIncomeDetailView weCoinIncomeDetailView = this.f220952e;
            df4.s sVar = weCoinIncomeDetailView.f169160t;
            if (sVar == null) {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
            this.f220951d = 1;
            if (sVar.A3(weCoinIncomeDetailView, this) == aVar) {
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
