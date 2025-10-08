package ko2;

import android.text.Layout;
import com.tencent.mm.plugin.finder.view.notice.NoticeCouponMiniInfoView;

/* loaded from: classes2.dex */
public final class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NoticeCouponMiniInfoView f292620d;

    public f0(NoticeCouponMiniInfoView noticeCouponMiniInfoView) {
        this.f292620d = noticeCouponMiniInfoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NoticeCouponMiniInfoView noticeCouponMiniInfoView = this.f292620d;
        Layout layout = noticeCouponMiniInfoView.f124693e.getLayout();
        boolean z16 = false;
        if (layout != null && layout.getEllipsisCount(0) == noticeCouponMiniInfoView.f124693e.getText().length()) {
            z16 = true;
        }
        if (z16) {
            noticeCouponMiniInfoView.f124693e.setVisibility(8);
        }
    }
}
