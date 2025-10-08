package vk1;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import rd5.t0;
import sj1.z;

/* loaded from: classes4.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TransferRequestInfo f383687d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f383688e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(TransferRequestInfo transferRequestInfo, z zVar, Continuation continuation) {
        super(2, continuation);
        this.f383687d = transferRequestInfo;
        this.f383688e = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f383687d, this.f383688e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder("[transferRequestInMM] type: ");
        TransferRequestInfo transferRequestInfo = this.f383687d;
        sb6.append(transferRequestInfo.f88494d);
        m2.j("MicroMsg.TransferRequestServiceImpl", sb6.toString(), null);
        s sVar = s.f383698a;
        ((t0) t0.f344539d).h(new o(transferRequestInfo, new g(transferRequestInfo, this.f383688e, jCurrentTimeMillis)), "TransferRequestTokenManager");
        return f0.f319900a;
    }
}
