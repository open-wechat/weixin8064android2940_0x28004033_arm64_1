package tw4;

import com.tencent.mm.ui.base.MMGridPaper;

/* loaded from: classes13.dex */
public class n2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMGridPaper f367732d;

    public n2(MMGridPaper mMGridPaper) {
        this.f367732d = mMGridPaper;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMGridPaper", "post do setDotView", null);
        int i16 = MMGridPaper.N;
        this.f367732d.f();
    }
}
