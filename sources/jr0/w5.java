package jr0;

import com.tencent.maas.camerafun.MJAuditCaptureSettings;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f282999e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f283000f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f283001g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MJAuditCaptureSettings f283002h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(z7 z7Var, di5.l lVar, boolean z16, int i16, MJAuditCaptureSettings mJAuditCaptureSettings, Continuation continuation) {
        super(2, continuation);
        this.f282998d = z7Var;
        this.f282999e = lVar;
        this.f283000f = z16;
        this.f283001g = i16;
        this.f283002h = mJAuditCaptureSettings;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w5(this.f282998d, this.f282999e, this.f283000f, this.f283001g, this.f283002h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean z16;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        switch (this.f282998d.f283111s.ordinal()) {
            case 0:
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "startRecord >> Invalid state: " + this.f282998d.f283111s, null);
                di5.l lVar = this.f282999e;
                if (lVar != null) {
                    lVar.invoke(Boolean.FALSE);
                }
                return oh5.f0.f319900a;
            case 2:
            default:
                ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).sa(System.currentTimeMillis() - this.f282998d.f283114t1);
                this.f282998d.f283114t1 = 0L;
                js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
                kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.n2(m7Var, null), 3, null);
                bv4.m mVarC = bv4.n0.c(w00.e.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                w00.e.i4((w00.e) mVarC, "andr_MJ_Camera_Video_Begin", null, 2, null);
                synchronized (js0.m7.class) {
                    com.tencent.mm.sdk.platformtools.m2.j(m7Var.f283623d, "isFrontFacingCamera: " + m7Var.B, null);
                    z16 = m7Var.B;
                }
                if (z16) {
                    m7Var.Rb(2);
                } else {
                    m7Var.Rb(3);
                }
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                Map mapDa = m7Var.da();
                mapDa.put("view_id", "sc_start_record");
                ((kq1.a) vVar).Qb("sc_start_record", null, mapDa, 6, false);
                this.f282998d.j0(v.f282954s);
                this.f282998d.f283118v1 = false;
                this.f282998d.f283116u1 = System.currentTimeMillis();
                String strD = kk3.h.d(kk3.h.f290933a, null, null, 3, null);
                z7 z7Var = this.f282998d;
                boolean z17 = this.f283000f;
                z7Var.f283125y0 = z17;
                z7Var.f283115u = kotlinx.coroutines.l.d(z7Var.I, null, null, new v5(this.f283001g, z17, z7Var, this.f283002h, strD, this.f282999e, null), 3, null);
                return oh5.f0.f319900a;
        }
    }
}
