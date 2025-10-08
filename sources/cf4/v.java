package cf4;

import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.j6;
import com.tencent.mm.plugin.finder.viewmodel.component.nq;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import s00.b1;

/* loaded from: classes6.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f23472d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f23473e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, Continuation continuation) {
        super(2, continuation);
        this.f23473e = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f23473e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f23472d;
        w wVar = this.f23473e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("WeCoinEncashLogic", "getRealNameInfo", null);
            MMActivity mMActivity = wVar.f23474a;
            wVar.f23477d = r3.g(mMActivity, mMActivity.getString(R.string.ggc), false, 3, null);
            b1 b1Var = (b1) bv4.n0.c(b1.class);
            MMActivity mMActivity2 = wVar.f23474a;
            this.f23472d = 1;
            obj = ((j6) b1Var).da(mMActivity2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        r3 r3Var = wVar.f23477d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (zBooleanValue) {
            m2.j("WeCoinEncashLogic", "getRealNameInfo succ.", null);
            af4.p pVar = (af4.p) wVar.f23476c.get();
            if (pVar != null) {
                m2.j("MicroMsg.FinderLiveIncomeListUIC", "realNameDidSuccess callback", null);
                ((nq) pVar).F3();
            }
            wVar.a();
        } else {
            m2.j("WeCoinEncashLogic", "getRealNameInfo failed.", null);
        }
        return oh5.f0.f319900a;
    }
}
