package fo2;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.view.image.FinderLivePhotoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.pluginsdk.ui.k1;
import kotlin.jvm.internal.q;
import oe2.p4;
import oh5.f0;
import pp2.k4;
import s65.a1;
import xm2.o9;

/* loaded from: classes2.dex */
public final class k extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePhotoLayout f232348d;

    /* renamed from: e */
    public final /* synthetic */ p4 f232349e;

    /* renamed from: f */
    public final /* synthetic */ FeedData f232350f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(FinderLivePhotoLayout finderLivePhotoLayout, p4 p4Var, FeedData feedData) {
        super(1);
        this.f232348d = finderLivePhotoLayout;
        this.f232349e = p4Var;
        this.f232350f = feedData;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o9 o9Var = (o9) obj;
        FinderLivePhotoLayout finderLivePhotoLayout = this.f232348d;
        finderLivePhotoLayout.setVideoView(o9Var);
        ((FinderVideoRecycler) finderLivePhotoLayout.f124386h).K3(o9Var);
        if (o9Var != null) {
            a1.f(new l(finderLivePhotoLayout));
            o9Var.setFullScreenEnjoy(true);
            if (o9Var instanceof FinderThumbPlayerProxy) {
                FinderThumbPlayerProxy finderThumbPlayerProxy = (FinderThumbPlayerProxy) o9Var;
                finderThumbPlayerProxy.setMediaPreloadCore$plugin_finder_release(null);
                finderThumbPlayerProxy.setDownloadCallback(finderLivePhotoLayout);
            }
            o9Var.v(this.f232349e, false, this.f232350f);
            o9Var.setIMMVideoViewCallback(finderLivePhotoLayout);
            o9Var.setScaleType(k1.CONTAIN);
            o9Var.h();
            o9Var.setIsShowBasicControls(false);
            o9Var.setLoop(false);
            o9Var.setVideoPlayLifecycle(finderLivePhotoLayout);
            o9Var.setPreloadedView(false);
            o9 o9Var2 = finderLivePhotoLayout.videoView;
            if (o9Var2 != null) {
                o9Var2.setMute(true);
            }
            o9 o9Var3 = finderLivePhotoLayout.videoView;
            if (o9Var3 != null) {
                o9Var3.setVideoViewFocused(true);
            }
            o9 o9Var4 = finderLivePhotoLayout.videoView;
            if (o9Var4 != null) {
                k4.o(o9Var4, null, 1, null);
            }
        }
        return f0.f319900a;
    }
}
