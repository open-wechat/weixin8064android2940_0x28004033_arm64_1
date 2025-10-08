package tw4;

import com.tencent.mm.ui.base.MMGridPaper;

/* loaded from: classes13.dex */
public class s2 implements z1 {

    /* renamed from: a */
    public final /* synthetic */ MMGridPaper f367788a;

    public s2(MMGridPaper mMGridPaper) {
        this.f367788a = mMGridPaper;
    }

    @Override // tw4.z1
    public void a(int i16, int i17, boolean z16) {
        MMGridPaper mMGridPaper = this.f367788a;
        int i18 = mMGridPaper.f185810q;
        int i19 = mMGridPaper.f185811r;
        int i26 = mMGridPaper.f185812s;
        int i27 = mMGridPaper.f185810q;
        if (i17 > i27 || i27 <= 0) {
            int i28 = mMGridPaper.f185811r;
            if (i17 >= i28 && i28 < mMGridPaper.f185812s - 1) {
                mMGridPaper.f185804h.post(new r2(this, i17));
            }
        } else {
            mMGridPaper.f185804h.post(new q2(this, i17));
        }
        mMGridPaper.f185808o = i17;
        mMGridPaper.f185801e.setSelectedDot(i17);
    }
}
