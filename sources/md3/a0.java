package md3;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class a0 extends com.tencent.mm.sdk.event.n {
    public a0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        m2.j("OfflineDisasterInfoEventListener", "receive disaster update token", null);
        com.tencent.mm.plugin.offline.c0.da().ya().a(0, 0);
        return false;
    }
}
