package x75;

import com.tencent.pigeon.voipmp.ILinkVoIPAudioFlutterFeature;

/* loaded from: classes13.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k85.e f421348d;

    public d(k85.e eVar) {
        this.f421348d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ILinkVoIPAudioFlutterFeature iLinkVoIPAudioFlutterFeature = ((w75.e) this.f421348d).f389606a.f389611d;
        if (iLinkVoIPAudioFlutterFeature != null) {
            iLinkVoIPAudioFlutterFeature.onRecError(w75.d.f389605d);
        }
    }
}
