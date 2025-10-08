package y62;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.view.FinderLiveMarqueeTextView;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerViewNew;

/* loaded from: classes.dex */
public final class fa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ta f430628d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(ta taVar) {
        super(0);
        this.f430628d = taVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context contextB3;
        d05.z zVar;
        ta taVar = this.f430628d;
        taVar.f431774q = false;
        String str = "[checkAndShowBannerOnLiveBefore] getContext():" + taVar.B3();
        String str2 = taVar.f431770m;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        boolean z16 = true;
        try {
            contextB3 = taVar.B3();
            zVar = d05.z.f207384a;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "[checkAndShowBannerOnLiveBefore] e:" + e16.getMessage(), null);
            FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNewP3 = taVar.P3();
            if (finderLiveTaskBannerViewNewP3 != null) {
                FinderLiveMarqueeTextView finderLiveMarqueeTextView = finderLiveTaskBannerViewNewP3.f111178e;
                if (finderLiveMarqueeTextView == null) {
                    kotlin.jvm.internal.o.o("txtView");
                    throw null;
                }
                finderLiveMarqueeTextView.f();
            }
            FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNewP32 = taVar.P3();
            if (finderLiveTaskBannerViewNewP32 != null) {
                finderLiveTaskBannerViewNewP32.setVisibility(8);
            }
        }
        if (!(contextB3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        View view = ((com.tencent.mm.plugin.finder.live.viewmodel.d4) zVar.a((AppCompatActivity) contextB3).a(com.tencent.mm.plugin.finder.live.viewmodel.d4.class)).f110576f;
        if (view == null) {
            kotlin.jvm.internal.o.o("mentionRootView");
            throw null;
        }
        boolean z17 = view.getVisibility() == 0;
        Context contextB32 = taVar.B3();
        if (!(contextB32 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.live.viewmodel.d4) zVar.a((AppCompatActivity) contextB32).a(com.tencent.mm.plugin.finder.live.viewmodel.d4.class)).K3(false);
        if (z17) {
            FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNewP33 = taVar.P3();
            if (finderLiveTaskBannerViewNewP33 != null) {
                FinderLiveMarqueeTextView finderLiveMarqueeTextView2 = finderLiveTaskBannerViewNewP33.f111178e;
                if (finderLiveMarqueeTextView2 == null) {
                    kotlin.jvm.internal.o.o("txtView");
                    throw null;
                }
                finderLiveMarqueeTextView2.f();
            }
            FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNewP34 = taVar.P3();
            if (finderLiveTaskBannerViewNewP34 != null) {
                finderLiveTaskBannerViewNewP34.setVisibility(8);
            }
        }
        z16 = z17;
        return Boolean.valueOf(z16);
    }
}
