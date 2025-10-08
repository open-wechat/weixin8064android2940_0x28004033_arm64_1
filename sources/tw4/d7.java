package tw4;

import com.tencent.mm.ui.base.MMTagPanel;

/* loaded from: classes3.dex */
public class d7 implements Runnable {

    /* renamed from: d */
    public MMTagPanel f367602d;

    public d7(c7 c7Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        MMTagPanel mMTagPanel = this.f367602d;
        if (mMTagPanel != null) {
            mMTagPanel.q();
        }
        this.f367602d = null;
    }
}
