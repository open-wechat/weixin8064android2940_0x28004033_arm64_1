package t90;

import android.text.TextUtils;
import com.tencent.mm.autogen.events.SnsPermissionNotifyEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import dl.hw;

/* loaded from: classes7.dex */
public class a6 extends com.tencent.mm.sdk.event.n {
    public a6() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsPermissionNotifyListener");
        SnsPermissionNotifyEvent snsPermissionNotifyEvent = (SnsPermissionNotifyEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsPermissionNotifyListener");
        hw hwVar = snsPermissionNotifyEvent.f52167g;
        if (hwVar == null || !hwVar.f213091a || TextUtils.isEmpty(hwVar.f213092b)) {
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsPermissionNotifyListener");
        } else {
            hw hwVar2 = snsPermissionNotifyEvent.f52167g;
            if (hwVar2.f213093c) {
                rw3.a.f350366a.add(hwVar2.f213092b);
            } else {
                rw3.a.f350366a.remove(hwVar2.f213092b);
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsPermissionNotifyListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsPermissionNotifyListener");
        return false;
    }
}
