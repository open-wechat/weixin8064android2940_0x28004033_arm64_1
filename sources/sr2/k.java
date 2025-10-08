package sr2;

import com.tencent.pigeon.flutter_voip.VoIPFlutterApi;
import java.util.List;

/* loaded from: classes12.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f358327d;

    public k(List list) {
        this.f358327d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPFlutterApi voIPFlutterApi = b0.f358302e;
        if (voIPFlutterApi != null) {
            voIPFlutterApi.onExternalAudioOutputDeviceChanged(this.f358327d, new c("callback onExternalAudioOutputDeviceChanged"));
        }
    }
}
