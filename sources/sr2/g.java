package sr2;

import com.tencent.pigeon.flutter_voip.AudioRouteInfo;
import com.tencent.pigeon.flutter_voip.VoIPFlutterApi;
import jt.r0;

/* loaded from: classes12.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AudioRouteInfo f358320d;

    /* renamed from: e */
    public final /* synthetic */ r0 f358321e;

    public g(AudioRouteInfo audioRouteInfo, r0 r0Var) {
        this.f358320d = audioRouteInfo;
        this.f358321e = r0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPFlutterApi voIPFlutterApi = b0.f358302e;
        if (voIPFlutterApi != null) {
            voIPFlutterApi.onAudioOutputDeviceChanged(this.f358320d, new c("callback onAudioOutputDeviceChanged(" + this.f358321e + ')'));
        }
    }
}
