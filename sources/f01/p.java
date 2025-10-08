package f01;

import android.os.Build;
import com.tencent.mm.autogen.events.GetSafeDeviceTypeEvent;
import com.tencent.mm.sdk.event.IEvent;
import vn.w0;

/* loaded from: classes7.dex */
public class p extends com.tencent.mm.sdk.event.n {
    public p() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ((GetSafeDeviceTypeEvent) iEvent).f51756g.f213509a = Build.MANUFACTURER + "-" + w0.m();
        return false;
    }
}
