package tw4;

import com.tencent.mm.ui.base.MMGridPaper;

/* loaded from: classes13.dex */
public class o2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMGridPaper f367741d;

    public o2(MMGridPaper mMGridPaper) {
        this.f367741d = mMGridPaper;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMGridPaper", "post do setDotView", null);
        int i16 = MMGridPaper.N;
        this.f367741d.f();
    }
}
