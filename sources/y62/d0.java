package y62;

import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f430430e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f430431f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f430432g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(k0 k0Var, boolean z16, MMSwitchBtn mMSwitchBtn, Continuation continuation) {
        super(2, continuation);
        this.f430430e = k0Var;
        this.f430431f = z16;
        this.f430432g = mMSwitchBtn;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f430430e, this.f430431f, this.f430432g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        Object objI;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f430429d;
        boolean z16 = this.f430431f;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f430429d = 1;
            k0 k0Var = this.f430430e;
            k0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorSkinSegSettingDialogController", "#toggleBeautySkinTurnOn " + z16, null);
            k0Var.O3(z16 ? 5 : 6, k0Var.f431069r);
            if (z16) {
                int i18 = ((zd2.v0) k0Var.business(zd2.v0.class)).f444195p;
                Pattern pattern = ah0.v.f3296a;
                i16 = i18 | 1048576;
            } else {
                int i19 = ((zd2.v0) k0Var.business(zd2.v0.class)).f444195p;
                Pattern pattern2 = ah0.v.f3296a;
                i16 = i19 & (-1048577);
            }
            int i26 = i16;
            if (((zd2.v0) k0Var.business(zd2.v0.class)).W4()) {
                kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
                rVar.j();
                us4.n nVar = new us4.n(rVar);
                qb2.dd ddVarC3 = k0Var.C3();
                if (ddVarC3 != null) {
                    qb2.dd.a(ddVarC3, ((zd2.x0) k0Var.business(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) k0Var.business(zd2.x0.class)).f444313m, i26, 1048576L, 0, new j0(k0Var, i26, nVar), 16, null);
                }
                objI = rVar.i();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorSkinSegSettingDialogController", "#toggleBeautySkinTurnOn live is not started", null);
                ((zd2.v0) k0Var.business(zd2.v0.class)).n5(i26);
                ((zd2.v0) k0Var.business(zd2.v0.class)).F3();
                objI = Boolean.TRUE;
            }
            if (objI == aVar) {
                return aVar;
            }
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        if (!((Boolean) objI).booleanValue()) {
            this.f430432g.setCheck(!z16);
        }
        return oh5.f0.f319900a;
    }
}
