package r73;

import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.sdk.platformtools.m2;
import k83.e4;

/* loaded from: classes13.dex */
public final class a extends f {
    @Override // r73.f, mf1.h
    public void n(int i16) {
        if (e3.sa().f141368s == e4.Init) {
            super.n(i16);
            return;
        }
        switch (i16) {
            case 1:
            case 3:
            case 6:
            case 7:
                C(true);
                break;
            case 2:
                C(false);
                break;
            case 8:
                m2.j("MicroMsg.ILinkAudioManager", " isHeadsetPlug connected, isBluetoothConnected: %s", Boolean.valueOf(l(4)));
                this.f342960l &= C(false);
                break;
            case 9:
                m2.j("MicroMsg.ILinkAudioManager", "isHeadsetPlugged disconnected, isBluetoothConnected: %s", Boolean.valueOf(l(4)));
                this.f342960l = C(!l(4)) & this.f342960l;
                break;
        }
        super.n(i16);
    }
}
