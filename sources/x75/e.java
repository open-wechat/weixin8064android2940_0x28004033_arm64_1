package x75;

import android.content.DialogInterface;
import com.tencent.pigeon.voipmp.ILinkVoIPAudioFlutterFeature;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k85.e f421349d;

    public e(k85.e eVar) {
        this.f421349d = eVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialog1, int i16) {
        o.g(dialog1, "dialog1");
        ILinkVoIPAudioFlutterFeature iLinkVoIPAudioFlutterFeature = ((w75.e) this.f421349d).f389606a.f389611d;
        if (iLinkVoIPAudioFlutterFeature != null) {
            iLinkVoIPAudioFlutterFeature.onRecError(w75.d.f389605d);
        }
        dialog1.dismiss();
    }
}
