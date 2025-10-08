package i41;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a extends k41.c {
    @Override // k41.c
    public void l() {
        if (this.f286112a.f258907e == null) {
            m2.e("MicroMsg.Ble.Action", "connection is not open.", new Object[0]);
            p(k41.m.f286151l);
            m();
        } else {
            this.f286112a.k(true);
            p(k41.m.f286144e);
            m();
        }
    }

    @Override // k41.c
    public String n() {
        return "CloseAction";
    }
}
