package y62;

import com.tencent.mm.plugin.finder.live.view.FinderLiveMarqueeTextView;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerViewNew;
import wq4.pa1;
import wq4.w32;

/* loaded from: classes.dex */
public final class pa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveTaskBannerViewNew f431470d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ta f431471e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w32 f431472f;

    public pa(FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNew, ta taVar, w32 w32Var) {
        this.f431470d = finderLiveTaskBannerViewNew;
        this.f431471e = taVar;
        this.f431472f = w32Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strO3 = ta.O3(this.f431471e, (pa1) this.f431472f.getCustom(0));
        FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNew = this.f431470d;
        finderLiveTaskBannerViewNew.setMarqueeText(strO3);
        FinderLiveMarqueeTextView finderLiveMarqueeTextView = finderLiveTaskBannerViewNew.f111178e;
        if (finderLiveMarqueeTextView != null) {
            finderLiveMarqueeTextView.e();
        } else {
            kotlin.jvm.internal.o.o("txtView");
            throw null;
        }
    }
}
