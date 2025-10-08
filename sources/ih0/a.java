package ih0;

import java.util.Arrays;
import jh0.i;
import org.webrtc.Loggable;
import org.webrtc.Logging;

/* loaded from: classes8.dex */
public final class a implements Loggable {
    @Override // org.webrtc.Loggable
    public void onLogMessage(String str, Logging.Severity severity, String str2) {
        Object[] objArr = new Object[0];
        i.f279912a.e("WebRTCLog:" + str2, str, Arrays.copyOf(objArr, objArr.length));
    }
}
