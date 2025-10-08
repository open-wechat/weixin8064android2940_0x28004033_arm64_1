package bg5;

import com.tencent.xweb.pinus.sdk.PSNotifyChannelListener;
import gg5.t0;
import gg5.w3;

/* loaded from: classes6.dex */
public class i implements PSNotifyChannelListener {
    public i(l lVar) {
    }

    @Override // com.tencent.xweb.pinus.sdk.PSNotifyChannelListener
    public void onNotifyCallBackChannel(int i16, Object[] objArr) {
        try {
            if (i16 == 50001) {
                t0.e(Long.parseLong((String) objArr[0]), Long.parseLong((String) objArr[1]), Integer.parseInt((String) objArr[2]));
            } else if (i16 == 50002) {
                t0.t(Integer.parseInt((String) objArr[0]), (String) objArr[1]);
            } else {
                w3.f("PinusStandAloneChannel", "NotifyChannel called funid = " + i16 + " do not match");
            }
        } catch (RuntimeException e16) {
            w3.d("PinusStandAloneChannel", "NotifyChannel error", e16);
        }
    }
}
