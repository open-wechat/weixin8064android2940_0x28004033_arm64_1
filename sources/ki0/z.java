package ki0;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.trtc.TRTCCloudListener;

/* loaded from: classes3.dex */
public class z extends TRTCCloudListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f289685a;

    public z(c0 c0Var) {
        this.f289685a = c0Var;
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onStartPublishMediaStream(String str, int i16, String str2, Bundle bundle) {
        super.onStartPublishMediaStream(str, i16, str2, bundle);
        q qVar = this.f289685a.f289604w;
        qVar.getClass();
        ah0.v.V(new n(str, i16, str2, qVar));
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onStopPublishMediaStream(String str, int i16, String str2, Bundle bundle) {
        super.onStopPublishMediaStream(str, i16, str2, bundle);
        q qVar = this.f289685a.f289604w;
        qVar.getClass();
        m2.j("FinderLivePublishMediaStream", "handleStopPublishMediaStreamResult, taskId: " + str + ", code: " + i16 + ", message: " + str2, null);
        if (i16 == 0) {
            return;
        }
        ah0.v.V(new o(qVar, str, i16, str2));
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onUpdatePublishMediaStream(String str, int i16, String str2, Bundle bundle) {
        super.onUpdatePublishMediaStream(str, i16, str2, bundle);
        q qVar = this.f289685a.f289604w;
        qVar.getClass();
        ah0.v.V(new p(str, i16, str2, qVar));
    }
}
