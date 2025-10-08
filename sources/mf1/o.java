package mf1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import eo.e0;
import kotlin.jvm.internal.f0;
import vn.v1;

/* loaded from: classes13.dex */
public class o extends h {
    public final boolean B(boolean z16, boolean z17) {
        c().getMode();
        nf1.e eVar = nf1.f.f310832h;
        m2.j("MicroMsg.VoIPAudioManager", "dkbt shiftSpeaker:%b -> %b", Boolean.valueOf(eVar.k()), Boolean.valueOf(z16));
        boolean z18 = false;
        if (p5.fa()) {
            return false;
        }
        if (!z17 && (eVar.i() || this.f304744c)) {
            m2.j("MicroMsg.VoIPAudioManager", "dkbt shiftSpeaker isBluetoothOn", null);
            h.x(this, 3, null, 2, null);
            return false;
        }
        vn.c cVar = v1.f384935c;
        if (cVar.f384701a) {
            if (cVar.b()) {
                int i16 = cVar.f384705c;
                if (i16 >= 0) {
                    h.x(this, i16, null, 2, null);
                } else if (cVar.f384707d >= 0) {
                    if (z16) {
                        h.x(this, 0, null, 2, null);
                    } else {
                        h.x(this, 2, null, 2, null);
                    }
                }
                if (cVar.f384709e > 0) {
                    a(z16);
                }
                return z16;
            }
            if (cVar.a()) {
                if (z16) {
                    if (cVar.a() && (cVar.f384711f & 16) > 0) {
                        z18 = true;
                    }
                    if (z18) {
                        a(true);
                    }
                    if (cVar.e() >= 0) {
                        h.x(this, cVar.e(), null, 2, null);
                    }
                } else {
                    if (cVar.a() && (cVar.f384711f & 1) > 0) {
                        a(false);
                    }
                    if (cVar.d() >= 0) {
                        h.x(this, cVar.d(), null, 2, null);
                    }
                }
                return z16;
            }
        }
        if (z16) {
            f0 f0Var = new f0();
            f0Var.f292775d = 3;
            int i17 = cVar.B;
            if (i17 > -1) {
                f0Var.f292775d = i17;
            }
            m2.j("MicroMsg.VoIPAudioManager", "VoIP doShiftSpeaker useSpeakerMode: %s, getMode: %s", Integer.valueOf(f0Var.f292775d), Integer.valueOf(e()));
            if (f0Var.f292775d != e()) {
                w(f0Var.f292775d, new l(f0Var, this));
            }
            m2.j("MicroMsg.VoIPAudioManager", "voip doShiftSpeaker true isSpeakerphoneOn: %s", Boolean.valueOf(c().isSpeakerphoneOn()));
            a(true);
        } else {
            f0 f0Var2 = new f0();
            f0Var2.f292775d = 3;
            if (e0.g() && 2 == v1.f384945m.f384862h) {
                f0Var2.f292775d = 2;
            }
            int i18 = cVar.C;
            if (i18 > -1) {
                f0Var2.f292775d = i18;
            }
            m2.j("MicroMsg.VoIPAudioManager", "VoIP doShiftSpeaker usePhoneMode: %s getMode:%s", Integer.valueOf(f0Var2.f292775d), Integer.valueOf(e()));
            if (f0Var2.f292775d != e()) {
                w(f0Var2.f292775d, new m(f0Var2, this));
            }
            m2.j("MicroMsg.VoIPAudioManager", "VoIP doShiftSpeaker false isSpeakerphoneOn: %s", Boolean.valueOf(c().isSpeakerphoneOn()));
            a(false);
        }
        return z16;
    }

    @Override // mf1.h
    public boolean z(boolean z16) {
        return B(z16, false);
    }
}
