package j25;

import android.content.res.Resources;
import com.tencent.mm.ui.mogic.WxViewPager;

/* loaded from: classes12.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxViewPager f276486d;

    public f(WxViewPager wxViewPager) {
        this.f276486d = wxViewPager;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        WxViewPager wxViewPager = this.f276486d;
        wxViewPager.setScrollState(0);
        wxViewPager.populate();
    }
}
