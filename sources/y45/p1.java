package y45;

import com.tencent.mm.ui.widget.MMPinProgressBtn;

/* loaded from: classes12.dex */
public class p1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMPinProgressBtn f429908d;

    public p1(MMPinProgressBtn mMPinProgressBtn) {
        this.f429908d = mMPinProgressBtn;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMPinProgressBtn mMPinProgressBtn = this.f429908d;
        if (mMPinProgressBtn.getVisibility() != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPinProgressBtn", "cur progress bar not visiable, stop auto pregress", null);
            return;
        }
        int i16 = mMPinProgressBtn.f197932e + 1;
        mMPinProgressBtn.f197932e = i16;
        if (i16 >= mMPinProgressBtn.f197931d) {
            mMPinProgressBtn.f197932e = i16 - 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPinProgressBtn", "match auto progress max, return", null);
        } else {
            mMPinProgressBtn.invalidate();
            mMPinProgressBtn.postDelayed(mMPinProgressBtn.f197938n, 200L);
        }
    }
}
