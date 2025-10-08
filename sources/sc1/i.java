package sc1;

import com.tencent.mm.plugin.appbrand.ui.privacy.manage.AppBrandPrivacyManagePage;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import ph5.n0;

/* loaded from: classes4.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f354688d;

    /* renamed from: e, reason: collision with root package name */
    public Object f354689e;

    /* renamed from: f, reason: collision with root package name */
    public Object f354690f;

    /* renamed from: g, reason: collision with root package name */
    public Object f354691g;

    /* renamed from: h, reason: collision with root package name */
    public int f354692h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h0 f354693i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ rc1.a f354694m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ w f354695n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ AppBrandPrivacyManagePage f354696o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(h0 h0Var, rc1.a aVar, w wVar, AppBrandPrivacyManagePage appBrandPrivacyManagePage, Continuation continuation) {
        super(2, continuation);
        this.f354693i = h0Var;
        this.f354694m = aVar;
        this.f354695n = wVar;
        this.f354696o = appBrandPrivacyManagePage;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f354693i, this.f354694m, this.f354695n, this.f354696o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h0 h0Var;
        rc1.a aVar;
        w wVar;
        AppBrandPrivacyManagePage appBrandPrivacyManagePage;
        y yVar;
        uh5.a aVar2 = uh5.a.f373049d;
        int i16 = this.f354692h;
        oh5.f0 f0Var = oh5.f0.f319900a;
        Integer numValueOf = null;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h0Var = this.f354693i;
            Integer num = (Integer) h0Var.f292782d;
            if (num == null) {
                m2.j("MicroMsg.AppBrandPrivacyManagePage", "onLoadMore, fetchToken is null, not need", null);
                return f0Var;
            }
            e0 e0Var = e0.f354676a;
            int iIntValue = num.intValue();
            aVar = this.f354694m;
            this.f354688d = aVar;
            this.f354689e = h0Var;
            w wVar2 = this.f354695n;
            this.f354690f = wVar2;
            AppBrandPrivacyManagePage appBrandPrivacyManagePage2 = this.f354696o;
            this.f354691g = appBrandPrivacyManagePage2;
            this.f354692h = 1;
            obj = e0Var.a(iIntValue, this);
            if (obj == aVar2) {
                return aVar2;
            }
            wVar = wVar2;
            appBrandPrivacyManagePage = appBrandPrivacyManagePage2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            appBrandPrivacyManagePage = (AppBrandPrivacyManagePage) this.f354691g;
            wVar = (w) this.f354690f;
            h0Var = (h0) this.f354689e;
            aVar = (rc1.a) this.f354688d;
            ResultKt.throwOnFailure(obj);
        }
        f0 f0Var2 = (f0) obj;
        d dVar = AppBrandPrivacyManagePage.f84712e;
        if (f0Var2 == null) {
            m2.j("MicroMsg.AppBrandPrivacyManagePage", "onSecondTimesFetched, fetchResp is empty", null);
            aVar.a(false);
            h0Var.f292782d = null;
        } else {
            int i17 = f0Var2.f354680a;
            aVar.a(1 == i17);
            if ((1 == i17) && (yVar = (y) n0.i0(f0Var2.f354681b)) != null) {
                numValueOf = Integer.valueOf(yVar.f354740c);
            }
            h0Var.f292782d = numValueOf;
            wVar.v(appBrandPrivacyManagePage.P(f0Var2));
        }
        return f0Var;
    }
}
