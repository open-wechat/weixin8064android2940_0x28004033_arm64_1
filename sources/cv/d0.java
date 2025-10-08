package cv;

import android.content.res.Resources;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.mm.biz.q0 f206198d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(com.tencent.wechat.mm.biz.q0 q0Var, Continuation continuation) {
        super(2, continuation);
        this.f206198d = q0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f206198d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        d0 d0Var = (d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        f0 f0Var = f0.f206210a;
        StringBuilder sb6 = new StringBuilder("init finder live dot mode: ");
        com.tencent.wechat.mm.biz.q0 finderLiveInfo = this.f206198d;
        sb6.append(finderLiveInfo.f203417f.name());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterDigestHelper", sb6.toString(), null);
        com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
        kotlin.jvm.internal.o.f(finderLiveInfo, "$finderLiveInfo");
        boolean zJ = zVar.j(finderLiveInfo);
        com.tencent.mm.pluginsdk.model.z.f179187f = finderLiveInfo;
        if (zJ) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterDigestHelper", "update main session by finder info change", null);
            f0.f206210a.a();
        }
        return oh5.f0.f319900a;
    }
}
