package sz;

import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public class o0 extends com.tencent.mm.sdk.event.n {
    public o0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        oy1.e eVarHb = oy1.e.Hb();
        eVarHb.getClass();
        ((rd5.t0) rd5.t0.f344539d).k(new oy1.c(eVarHb), 60000L, "manual_get_expt");
        oy1.e.Hb().ic(false);
        eVarHb.Mc(2);
        return false;
    }
}
