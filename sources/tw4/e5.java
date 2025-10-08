package tw4;

import com.tencent.mm.ui.base.MMProgressBar;

/* loaded from: classes11.dex */
public class e5 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ MMProgressBar f367616d;

    public e5(MMProgressBar mMProgressBar) {
        this.f367616d = mMProgressBar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        MMProgressBar mMProgressBar = this.f367616d;
        int i16 = mMProgressBar.f185922f;
        int i17 = mMProgressBar.f185921e;
        int i18 = i16 - i17;
        if (i18 <= 0) {
            return false;
        }
        int i19 = (int) (i18 * 0.6d);
        if (i19 <= 0) {
            i19 = 1;
        }
        int i26 = i17 + i19;
        mMProgressBar.f185921e = i26;
        MMProgressBar.a(mMProgressBar, i26);
        com.tencent.mm.sdk.platformtools.e4 e4Var = mMProgressBar.f185926m;
        int i27 = mMProgressBar.f185920d;
        long j16 = ((i27 - i18) * 40) / i27;
        e4Var.c(j16, j16);
        return false;
    }
}
