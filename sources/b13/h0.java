package b13;

import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class h0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f11011d;

    public h0(m0 m0Var) {
        this.f11011d = m0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int iE1;
        m0 m0Var = this.f11011d;
        int i16 = m0Var.f11030p;
        short s16 = 0;
        wv0.c cVar = m0Var.f11036v;
        if (i16 == 3) {
            r34.k kVar = ((u34.f0) cVar).f369609u;
            if (kVar != null) {
                try {
                    iE1 = kVar.e1();
                    s16 = (short) iE1;
                } catch (RemoteException e16) {
                    m2.n("MicroMsg.TalkRoomServer", e16, "", new Object[0]);
                }
            }
        } else {
            if (x8.K0(m0Var.f11026i)) {
                return false;
            }
            r34.n nVar = ((u34.f0) cVar).f369608t;
            if (nVar != null) {
                try {
                    iE1 = nVar.e1();
                    s16 = (short) iE1;
                } catch (RemoteException e17) {
                    m2.n("MicroMsg.TalkRoomServer", e17, "", new Object[0]);
                }
            }
        }
        float f16 = s16;
        if (f16 < 10.0f) {
            f16 = 10.0f;
        }
        if (f16 > 100.0f) {
            f16 = 100.0f;
        }
        m0Var.f11023f.setVolume(f16 / 100.0f);
        m0Var.f11023f.invalidate();
        return true;
    }
}
