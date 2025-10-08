package jr0;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ em0.h f282639e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f282640f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(z7 z7Var, em0.h hVar, List list, Continuation continuation) {
        super(2, continuation);
        this.f282638d = z7Var;
        this.f282639e = hVar;
        this.f282640f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i6(this.f282638d, this.f282639e, this.f282640f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i6 i6Var = (i6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean z16;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        di5.l lVar = this.f282638d.f283109r;
        if (lVar != null) {
            lVar.invoke("kEmptyTemplateId");
        }
        int iOrdinal = this.f282638d.f283111s.ordinal();
        if (iOrdinal != 2) {
            switch (iOrdinal) {
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    kotlinx.coroutines.l.f(null, new g6(this.f282638d, null), 1, null);
                    this.f282638d.j0(v.f282948m);
                    z7 z7Var = this.f282638d;
                    z7Var.f283115u = kotlinx.coroutines.l.d(z7Var.I, null, null, new h6(z7Var, this.f282639e, this.f282640f, null), 3, null);
                    break;
                default:
                    di5.l lVar2 = this.f282638d.f283107q;
                    if (lVar2 != null) {
                        lVar2.invoke("kEmptyTemplateId");
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchEmptyTemplate >> but state is " + this.f282638d.f283111s, null);
                    break;
            }
        } else {
            this.f282638d.j0(v.f282948m);
            z7 z7Var2 = this.f282638d;
            z7Var2.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "reportSwitchToEmptyTemplate", null);
            zj0.k0 k0Var = (zj0.k0) bv4.n0.c(zj0.k0.class);
            if (z7Var2.f283123x1) {
                z7Var2.f283123x1 = false;
                z16 = true;
            } else {
                ((js0.o0) k0Var).sa(System.currentTimeMillis() - z7Var2.f283114t1);
                z7Var2.f283114t1 = 0L;
                z16 = false;
            }
            ((js0.o0) k0Var).ya("kEmptyTemplateId", 0L, 0, null, 4, z16, z7Var2.f283094d.getCurrentCameraIsFront(), !z7Var2.f283094d.getCurrentMicIsMute(), false, false);
            z7Var2.f283114t1 = System.currentTimeMillis();
            bv4.m mVarC = bv4.n0.c(w00.e.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            w00.e.t2((w00.e) mVarC, "SCSwitchTemplate", "MJShootComposing", "kEmptyTemplateId", 0, 8, null);
            zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
            zj0.m0 m0Var = (zj0.m0) bv4.n0.c(zj0.m0.class);
            kotlin.jvm.internal.o.d(m0Var);
            zj0.m0.Hf(m0Var, "mjpublisher_sc_switch_template", null, 2, null);
            js0.m7 m7Var = (js0.m7) l0Var;
            zj0.m0.h2(m0Var, ph5.c1.j(new oh5.l("mj_publisher_session_id", m7Var.sa()), new oh5.l("template_id", "kEmptyTemplateId"), new oh5.l("is_template_downloaded", "1")), "mjpublisher_sc_switch_template", null, 4, null);
            if (z16) {
                zj0.m0.Hf(m0Var, "mjpublisher_first_load_template", null, 2, null);
                oh5.l[] lVarArr = new oh5.l[4];
                lVarArr[0] = new oh5.l("mj_publisher_session_id", m7Var.sa());
                lVarArr[1] = new oh5.l("template_id", "kEmptyTemplateId");
                lVarArr[2] = new oh5.l("is_template_downloaded", "1");
                lVarArr[3] = new oh5.l("is_first_init", m7Var.Fa() ? "1" : "0");
                zj0.m0.h2(m0Var, ph5.c1.j(lVarArr), "mjpublisher_first_load_template", null, 4, null);
            }
            z7 z7Var3 = this.f282638d;
            z7Var3.f283115u = kotlinx.coroutines.l.d(z7Var3.I, null, null, new f6(z7Var3, this.f282639e, this.f282640f, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
