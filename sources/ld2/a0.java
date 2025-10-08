package ld2;

import com.tencent.mm.plugin.finder.live.util.FinderLivePushReplaceLayout;

/* loaded from: classes.dex */
public final class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePushReplaceLayout f297549d;

    public a0(FinderLivePushReplaceLayout finderLivePushReplaceLayout) {
        this.f297549d = finderLivePushReplaceLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLivePushReplaceLayout finderLivePushReplaceLayout = this.f297549d;
        if (finderLivePushReplaceLayout.getChildCount() > 1) {
            finderLivePushReplaceLayout.removeViewAt(0);
        }
    }
}
