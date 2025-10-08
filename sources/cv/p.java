package cv;

import android.content.res.Resources;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.mm.biz.q0 f206298d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f206299e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f206300f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(com.tencent.wechat.mm.biz.q0 q0Var, q qVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f206298d = q0Var;
        this.f206299e = qVar;
        this.f206300f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f206298d, this.f206299e, this.f206300f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        com.tencent.wechat.mm.biz.p0 p0Var;
        com.tencent.wechat.mm.biz.p0 p0Var2;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean zI = w0.f206343a.i().i("biz_time_line_finder_display_breathing_light", false);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zI) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AffBizCppToNativeManagerImpl", "on digest finder live info changed, switch is off", null);
            ((rd5.t0) rd5.t0.f344539d).p(new n(this.f206299e, this.f206300f));
            return f0Var;
        }
        com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
        com.tencent.wechat.mm.biz.q0 q0Var = com.tencent.mm.pluginsdk.model.z.f179187f;
        StringBuilder sb6 = new StringBuilder("update finder live dot, current mode: ");
        sb6.append((q0Var == null || (p0Var2 = q0Var.f203417f) == null) ? null : p0Var2.name());
        sb6.append(", current exportId: ");
        sb6.append(q0Var != null ? q0Var.f203416e : null);
        sb6.append(", current nickname: ");
        sb6.append(q0Var != null ? q0Var.f203415d : null);
        sb6.append(", update mode: ");
        com.tencent.wechat.mm.biz.q0 q0Var2 = this.f206298d;
        sb6.append((q0Var2 == null || (p0Var = q0Var2.f203417f) == null) ? null : p0Var.name());
        sb6.append(", update exportId: ");
        com.tencent.wechat.mm.biz.q0 q0Var3 = this.f206298d;
        sb6.append(q0Var3 != null ? q0Var3.f203416e : null);
        sb6.append(", update nickname: ");
        com.tencent.wechat.mm.biz.q0 q0Var4 = this.f206298d;
        sb6.append(q0Var4 != null ? q0Var4.f203415d : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AffBizCppToNativeManagerImpl", sb6.toString(), null);
        com.tencent.wechat.mm.biz.q0 q0Var5 = this.f206298d;
        if (q0Var5 == null) {
            q0Var5 = com.tencent.wechat.mm.biz.q0.f203414g;
        }
        kotlin.jvm.internal.o.d(q0Var5);
        boolean zJ = zVar.j(q0Var5);
        com.tencent.mm.pluginsdk.model.z.f179187f = this.f206298d;
        if (zJ) {
            f0.f206210a.a();
        }
        ((rd5.t0) rd5.t0.f344539d).p(new o(this.f206299e, this.f206300f));
        return f0Var;
    }
}
