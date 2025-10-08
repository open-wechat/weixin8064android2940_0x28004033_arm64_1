package b90;

import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public class o1 extends com.tencent.mm.sdk.event.n {
    public o1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        vn.w0.c();
        if (xc3.r.INSTANCE.kd()) {
            return false;
        }
        a90.q.aa();
        return false;
    }
}
