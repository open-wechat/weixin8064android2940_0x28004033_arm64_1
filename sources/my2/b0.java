package my2;

import com.tencent.ilink.CloudSession;
import com.tencent.ilink.network.CloudCgiRequest;
import com.tencent.ilink.network.CloudCgiType;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;

/* loaded from: classes14.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f307720d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CloudCgiRequest f307721e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(CloudCgiRequest cloudCgiRequest, Continuation continuation) {
        super(2, continuation);
        this.f307721e = cloudCgiRequest;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f307721e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.l lVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f307720d;
        CloudCgiRequest cloudCgiRequest = this.f307721e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f0 f0Var = f0.f307728a;
            m2.j("MicroMsg.ILinkInitMgr", "onSendCloudCgiRequestEvent: taskid " + cloudCgiRequest.getCloudTaskid() + ", type " + cloudCgiRequest.getCgiType() + ", timeout " + cloudCgiRequest.getTimeoutMs() + ", longPolling " + cloudCgiRequest.getLongPolling(), null);
            CloudCgiType cgiType = cloudCgiRequest.getCgiType();
            int i17 = cgiType == null ? -1 : a0.f307719a[cgiType.ordinal()];
            o oVar = o.f307752a;
            if (i17 == 1) {
                byte[] bArrG = cloudCgiRequest.getRequestBody().g();
                com.tencent.mm.protobuf.g gVar = new com.tencent.mm.protobuf.g(bArrG, 0, bArrG.length);
                int timeoutMs = cloudCgiRequest.getTimeoutMs();
                this.f307720d = 1;
                obj = oVar.a(gVar, timeoutMs, this);
                if (obj == aVar) {
                    return aVar;
                }
                lVar = (oh5.l) obj;
            } else if (i17 != 2) {
                lVar = null;
            } else {
                byte[] bArrG2 = cloudCgiRequest.getRequestBody().g();
                com.tencent.mm.protobuf.g gVar2 = new com.tencent.mm.protobuf.g(bArrG2, 0, bArrG2.length);
                int timeoutMs2 = cloudCgiRequest.getTimeoutMs();
                boolean longPolling = cloudCgiRequest.getLongPolling();
                this.f307720d = 2;
                obj = oVar.b(gVar2, timeoutMs2, longPolling, this);
                if (obj == aVar) {
                    return aVar;
                }
                lVar = (oh5.l) obj;
            }
        } else if (i16 == 1) {
            ResultKt.throwOnFailure(obj);
            lVar = (oh5.l) obj;
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            lVar = (oh5.l) obj;
        }
        if (lVar != null) {
            q2 q2Var = (q2) f0.f307732e.get(new Integer(cloudCgiRequest.getCloudTaskid()));
            int iIntValue = ((Number) lVar.f319907d).intValue();
            com.tencent.mm.protobuf.g gVar3 = (com.tencent.mm.protobuf.g) lVar.f319908e;
            m2.j("MicroMsg.ILinkInitMgr", "onSendCloudCgiRequestEvent: resp taskid " + cloudCgiRequest.getCloudTaskid() + ", errcode " + iIntValue, null);
            if (q2Var == null) {
                m2.e("MicroMsg.ILinkInitMgr", "job already been canceled", null);
            } else {
                f0 f0Var2 = f0.f307728a;
                CloudSession cloudSession = f0.f307733f;
                if (cloudSession != null) {
                    cloudSession.receiveCloudCgiResponse(cloudCgiRequest.getCloudTaskid(), iIntValue, gVar3.g());
                }
            }
        }
        f0.f307732e.remove(new Integer(cloudCgiRequest.getCloudTaskid()));
        return oh5.f0.f319900a;
    }
}
