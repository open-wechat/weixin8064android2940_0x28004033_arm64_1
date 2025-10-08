package mf1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import vn.v1;

/* loaded from: classes13.dex */
public class j extends h {
    public final boolean B(boolean z16, boolean z17) {
        int i16;
        int i17;
        int i18;
        int i19;
        c().getMode();
        nf1.e eVar = nf1.f.f310832h;
        if (!eVar.e("music") && !eVar.e("openvoice")) {
            m2.j("MicroMsg.BaseMusicAudioManager", "current not running a type as MUSIC", null);
            return false;
        }
        m2.o("MicroMsg.BaseMusicAudioManager", "dkbt shiftSpeaker:%b -> %b  ", Boolean.valueOf(eVar.k()), Boolean.valueOf(z16));
        if (p5.fa()) {
            return false;
        }
        if (!z17 && (eVar.i() || this.f304744c)) {
            m2.j("MicroMsg.BaseMusicAudioManager", "dkbt shiftSpeaker isBluetoothOn", null);
            h.x(this, 0, null, 2, null);
            return false;
        }
        vn.c cVar = v1.f384935c;
        if (cVar.f384701a) {
            int i26 = cVar.f384713g;
            if (i26 >= 0) {
                int i27 = -1;
                if (z16) {
                    if ((i26 >= 0) && (i26 & 16) > 0) {
                        super.a(true);
                    }
                    int i28 = cVar.f384713g;
                    if (!(i28 >= 0) || (i18 = (i28 & 224) >> 5) == 7) {
                        i18 = -1;
                    }
                    if (i18 >= 0) {
                        if ((i28 >= 0 ? 1 : 0) != 0 && (i19 = (i28 & 224) >> 5) != 7) {
                            i27 = i19;
                        }
                        h.x(this, i27, null, 2, null);
                    }
                } else {
                    if ((i26 >= 0) && (i26 & 1) > 0) {
                        super.a(false);
                    }
                    int i29 = cVar.f384713g;
                    if (!(i29 >= 0) || (i16 = (i29 & 14) >> 1) == 7) {
                        i16 = -1;
                    }
                    if (i16 >= 0) {
                        if ((i29 >= 0 ? 1 : 0) != 0 && (i17 = (i29 & 14) >> 1) != 7) {
                            i27 = i17;
                        }
                        h.x(this, i27, null, 2, null);
                    }
                }
                return z16;
            }
        }
        int i36 = z16 ? 0 : 3;
        if (!eVar.b().k() && !eVar.i()) {
            i = i36;
        }
        h.x(this, i, null, 2, null);
        super.a(z16);
        return z16;
    }

    @Override // mf1.h
    public boolean z(boolean z16) {
        return B(z16, false);
    }
}
