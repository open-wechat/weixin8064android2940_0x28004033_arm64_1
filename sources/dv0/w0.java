package dv0;

import com.tencent.mm.sdk.platformtools.d4;
import tq4.nh;

/* loaded from: classes11.dex */
public class w0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ nh f216451d;

    /* renamed from: e */
    public final /* synthetic */ a1 f216452e;

    public w0(a1 a1Var, nh nhVar) {
        this.f216452e = a1Var;
        this.f216451d = nhVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f216452e.f216253t = true;
        z0 z0Var = new z0(this.f216451d);
        ql3.f.INSTANCE.idkeyStat(99L, 230L, 1L, false);
        this.f216452e.onGYNetEnd(-1, 0, 0, "", z0Var, null);
        return false;
    }
}
