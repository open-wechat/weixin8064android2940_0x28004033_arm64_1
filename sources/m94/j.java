package m94;

import android.view.View;
import bv4.n0;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryViewPager;
import java.util.List;
import wa0.h0;
import xa0.g0;

/* loaded from: classes9.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppCenter.ILiteAppUICallback f303653d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f303654e;

    public j(LiteAppCenter.ILiteAppUICallback iLiteAppUICallback, List list) {
        this.f303653d = iLiteAppUICallback;
        this.f303654e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 g0Var = (g0) n0.c(g0.class);
        View rootView = ((WxaLiteAppBaseView) this.f303653d).getRootView();
        ((h0) g0Var).getClass();
        TopStoryViewPager topStoryViewPager = (TopStoryViewPager) rootView.findViewById(R.id.ogd);
        if (topStoryViewPager != null) {
            topStoryViewPager.setDisableDragArea(this.f303654e);
        }
    }
}
