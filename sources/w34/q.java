package w34;

import android.os.RemoteException;
import com.tencent.mm.plugin.talkroom.ui.TalkRoomUI;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class q implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TalkRoomUI f388859d;

    public q(TalkRoomUI talkRoomUI) {
        this.f388859d = talkRoomUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int iE1;
        short s16;
        TalkRoomUI talkRoomUI = this.f388859d;
        if (talkRoomUI.f162570w == 3) {
            r34.k kVar = u34.l.ga().f369609u;
            if (kVar != null) {
                try {
                    iE1 = kVar.e1();
                    s16 = (short) iE1;
                } catch (RemoteException e16) {
                    m2.n("MicroMsg.TalkRoomServer", e16, "", new Object[0]);
                }
            }
            s16 = 0;
        } else {
            if (x8.K0(talkRoomUI.f162568u)) {
                talkRoomUI.H6();
                return false;
            }
            r34.n nVar = u34.l.ga().f369608t;
            if (nVar != null) {
                try {
                    iE1 = nVar.e1();
                    s16 = (short) iE1;
                } catch (RemoteException e17) {
                    m2.n("MicroMsg.TalkRoomServer", e17, "", new Object[0]);
                }
            }
            s16 = 0;
        }
        if (s16 <= 15) {
            boolean z16 = talkRoomUI.f162573z;
            short s17 = z16 ? (short) 15 : (short) 0;
            int i16 = talkRoomUI.A + 1;
            talkRoomUI.A = i16;
            if (i16 >= 5) {
                talkRoomUI.f162573z = !z16;
                talkRoomUI.A = 0;
            }
            s16 = s17;
        }
        talkRoomUI.H6();
        talkRoomUI.f162563p.setValue(s16);
        return true;
    }
}
