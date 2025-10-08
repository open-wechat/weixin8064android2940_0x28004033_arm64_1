package mo1;

import com.tencent.mm.plugin.voip.model.e;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import mf1.j;
import nf1.f;

/* loaded from: classes13.dex */
public final class a extends j {

    /* renamed from: k, reason: collision with root package name */
    public boolean f306052k;

    /* renamed from: l, reason: collision with root package name */
    public e f306053l;

    /* renamed from: m, reason: collision with root package name */
    public final eo.e f306054m = new eo.e(a3.f181960a);

    public a() {
        nf1.e eVar = f.f310832h;
        eVar.d().f310833d.registerBroadcasts();
        h();
        eVar.h(this, "openvoice");
    }

    public final boolean C(boolean z16) {
        m2.j("MicroMsg.OpenVoiceAudioManager", "setSpeakerPhoneOn, isSpeakerPhoneOn: %b", Boolean.valueOf(z16));
        z(z16);
        e eVar = this.f306053l;
        if (!((eVar == null || eVar.f166357a) ? false : true)) {
            return false;
        }
        o.d(eVar);
        return eVar.j(z16);
    }

    @Override // mf1.h
    public void n(int i16) {
        super.n(i16);
        switch (i16) {
            case 1:
            case 3:
            case 6:
            case 7:
                this.f306052k &= C(true);
                break;
            case 2:
                this.f306052k &= C(false);
                break;
            case 8:
                m2.j("MicroMsg.OpenVoiceAudioManager", " isHeadsetPlug connected, isBluetoothConnected: %s", Boolean.valueOf(l(4)));
                this.f306052k &= C(false);
                break;
            case 9:
                m2.j("MicroMsg.OpenVoiceAudioManager", "isHeadsetPlugged disconnected, isBluetoothConnected: %s", Boolean.valueOf(l(4)));
                this.f306052k = C(!l(4)) & this.f306052k;
                break;
        }
    }
}
