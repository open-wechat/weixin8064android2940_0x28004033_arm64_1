package tw4;

import com.tencent.mm.ui.base.MMGridPaper;

/* loaded from: classes13.dex */
public class p2 implements y1 {

    /* renamed from: a */
    public final /* synthetic */ MMGridPaper f367751a;

    public p2(MMGridPaper mMGridPaper) {
        this.f367751a = mMGridPaper;
    }

    @Override // tw4.y1
    public void a(int i16, int i17) {
        MMGridPaper mMGridPaper = this.f367751a;
        int i18 = mMGridPaper.f185805i;
        if ((Math.abs(mMGridPaper.f185806m - i17) < 50 && Math.abs(mMGridPaper.f185805i - i16) < 50) || i17 == 0 || i16 == 0) {
            return;
        }
        if (!mMGridPaper.E || mMGridPaper.f185805i <= i16 || mMGridPaper.D) {
            boolean z16 = mMGridPaper.K;
            mMGridPaper.D = false;
            if (!z16) {
                mMGridPaper.f185806m = i17;
                mMGridPaper.f185805i = i16;
            }
            mMGridPaper.f185807n = mMGridPaper.f185808o * mMGridPaper.f185813t * mMGridPaper.f185814u;
            mMGridPaper.d();
        }
    }
}
