package dv0;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes11.dex */
public class x0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ z0 f216454d;

    /* renamed from: e */
    public final /* synthetic */ a1 f216455e;

    public x0(a1 a1Var, z0 z0Var) {
        this.f216455e = a1Var;
        this.f216454d = z0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f216455e.f216253t = true;
        ql3.f.INSTANCE.idkeyStat(99L, 231L, 1L, false);
        this.f216455e.onGYNetEnd(-1, 0, 0, "", this.f216454d, null);
        return false;
    }
}
