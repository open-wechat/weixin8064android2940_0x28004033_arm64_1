package qb2;

/* loaded from: classes3.dex */
public final class u implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ f0 f334964d;

    public u(f0 f0Var) {
        this.f334964d = f0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        f0 f0Var = this.f334964d;
        int i16 = f0Var.f334329f - 1;
        f0Var.f334329f = i16;
        if (i16 >= 0) {
            if (f0Var.f334326c == 5) {
                int i17 = f0Var.f334331h;
                if (i17 >= 0) {
                    ah0.v.V(new c0(f0Var, i17, f0Var.f334330g));
                    f0Var.f334331h--;
                }
                int i18 = f0Var.f334334k;
                if (i18 > 0 && f0Var.f334329f <= i18) {
                    ah0.v.V(new d0(f0Var));
                }
            } else {
                ah0.v.V(new d0(f0Var));
            }
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorVerifyManager", "backupTimer onTimerExpired: currentVerifyMode:" + f0Var.f334326c + ", currentVerifyId:" + f0Var.f334327d, null);
        int i19 = f0Var.f334326c;
        if (i19 == 1 || i19 == 2 || i19 == 3 || i19 == 5) {
            f0.c(f0Var, false);
        }
        return false;
    }
}
