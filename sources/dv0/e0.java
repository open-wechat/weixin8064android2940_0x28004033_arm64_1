package dv0;

import com.tencent.mm.sdk.platformtools.d4;
import tq4.nh;

/* loaded from: classes11.dex */
public class e0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ nh f216286d;

    /* renamed from: e */
    public final /* synthetic */ i0 f216287e;

    public e0(i0 i0Var, nh nhVar) {
        this.f216287e = i0Var;
        this.f216286d = nhVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f216287e.f216340n = true;
        this.f216287e.onGYNetEnd(-1, 0, 0, "", new g0(this.f216286d), null);
        return false;
    }
}
