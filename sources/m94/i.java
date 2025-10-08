package m94;

import android.view.View;
import bv4.n0;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryViewPager;
import wa0.h0;
import xa0.g0;

/* loaded from: classes9.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppCenter.ILiteAppUICallback f303651d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f303652e;

    public i(LiteAppCenter.ILiteAppUICallback iLiteAppUICallback, boolean z16) {
        this.f303651d = iLiteAppUICallback;
        this.f303652e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 g0Var = (g0) n0.c(g0.class);
        View rootView = ((WxaLiteAppBaseView) this.f303651d).getRootView();
        ((h0) g0Var).getClass();
        TopStoryViewPager topStoryViewPager = (TopStoryViewPager) rootView.findViewById(R.id.ogd);
        if (topStoryViewPager != null) {
            topStoryViewPager.setEnableDrag(this.f303652e);
        }
    }
}
