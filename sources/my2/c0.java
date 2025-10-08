package my2;

import com.tencent.ilink.CloudSession;
import com.tencent.ilink.network.CloudCgiRequest;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class c0 implements CloudSession.SendCloudCgiRequestEvent {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f307723a = new c0();

    @Override // com.tencent.ilink.CloudSession.SendCloudCgiRequestEvent
    public final void event(CloudCgiRequest cloudCgiRequest) {
        f0 f0Var = f0.f307728a;
        m2.j("MicroMsg.ILinkInitMgr", "onSendCloudCgiRequestEvent", null);
        if (cloudCgiRequest == null) {
            m2.e("MicroMsg.ILinkInitMgr", "onSendCloudCgiRequestEvent: req is null", null);
        }
        f0.f307732e.put(Integer.valueOf(cloudCgiRequest.getCloudTaskid()), kotlinx.coroutines.l.d(f0.f307731d, null, null, new b0(cloudCgiRequest, null), 3, null));
    }
}
