package vi1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import rg0.j1;
import wq4.tx;
import wq4.wx;

/* loaded from: classes4.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f382162d;

    /* renamed from: e, reason: collision with root package name */
    public int f382163e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BizComSchIntermediateUI f382164f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f382165g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(BizComSchIntermediateUI bizComSchIntermediateUI, String str, Continuation continuation) {
        super(2, continuation);
        this.f382164f = bizComSchIntermediateUI;
        this.f382165g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f382164f, this.f382165g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strJ;
        wi1.b bVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f382163e;
        BizComSchIntermediateUI bizComSchIntermediateUI = this.f382164f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bizComSchIntermediateUI.f88458i = r3.g(bizComSchIntermediateUI.getContext(), bizComSchIntermediateUI.getContext().getString(R.string.ggd), true, 3, new n(bizComSchIntermediateUI));
            r3 r3Var = bizComSchIntermediateUI.f88458i;
            kotlin.jvm.internal.o.d(r3Var);
            r3Var.show();
            wi1.b bVar2 = new wi1.b();
            if (j1.b().n()) {
                strJ = j1.b().j();
                kotlin.jvm.internal.o.f(strJ, "getUinString(...)");
            } else {
                strJ = "";
            }
            bVar2.f392189a = strJ;
            s sVar = bizComSchIntermediateUI.f88455f;
            this.f382162d = bVar2;
            this.f382163e = 1;
            sVar.getClass();
            th5.n nVar = new th5.n(uh5.f.b(this));
            boolean zN = j1.b().n();
            StringBuilder sb6 = new StringBuilder("runCheckCgi, isLogin: ");
            sb6.append(zN);
            sb6.append(", url:");
            String str = this.f382165g;
            sb6.append(str);
            m2.j("BizCommonSchemeUrlCgiServe", sb6.toString(), null);
            if (zN) {
                new t(str).j().K(new q(sVar, nVar));
            } else {
                new u(str).j().K(new r(sVar, nVar));
            }
            Object objA = nVar.a();
            if (objA == aVar) {
                return aVar;
            }
            bVar = bVar2;
            obj = objA;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (wi1.b) this.f382162d;
            ResultKt.throwOnFailure(obj);
        }
        wx wxVar = (wx) obj;
        boolean zIsFinishing = bizComSchIntermediateUI.isFinishing();
        f0 f0Var = f0.f319900a;
        if (zIsFinishing) {
            m2.j(bizComSchIntermediateUI.f88454e, "isFinishing, checkResp illegal!", null);
            return f0Var;
        }
        if (wxVar == null || wxVar.f413801e == null) {
            m2.j(bizComSchIntermediateUI.f88454e, "empty resp!", null);
            bizComSchIntermediateUI.Q6();
            return f0Var;
        }
        String str2 = bizComSchIntermediateUI.f88454e;
        StringBuilder sb7 = new StringBuilder("antispam_type = ");
        tx txVar = wxVar.f413804h;
        sb7.append(txVar != null ? new Integer(txVar.f411133e) : null);
        m2.j(str2, sb7.toString(), null);
        tx txVar2 = wxVar.f413804h;
        Integer num = txVar2 != null ? new Integer(txVar2.f411133e) : null;
        a[] aVarArr = a.f382126d;
        if (num != null && num.intValue() == 1) {
            BizComSchIntermediateUI.K6(bizComSchIntermediateUI, wxVar, bVar);
        } else {
            a[] aVarArr2 = a.f382126d;
            if (num != null && num.intValue() == 2) {
                BizComSchIntermediateUI.L6(bizComSchIntermediateUI, wxVar, bVar);
            } else {
                a[] aVarArr3 = a.f382126d;
                if (num != null && num.intValue() == 3) {
                    BizComSchIntermediateUI.L6(bizComSchIntermediateUI, wxVar, bVar);
                } else {
                    bizComSchIntermediateUI.Q6();
                }
            }
        }
        return f0Var;
    }
}
