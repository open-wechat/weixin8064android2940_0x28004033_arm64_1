package wr;

import com.tencent.mm.app.n7;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes9.dex */
public class r4 extends com.tencent.mm.sdk.event.n {
    public r4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        n7 n7Var = n7.f50963f;
        com.tencent.mm.booter.notification.h0.d(0);
        com.tencent.mm.booter.notification.h0.c(true);
        return false;
    }
}
