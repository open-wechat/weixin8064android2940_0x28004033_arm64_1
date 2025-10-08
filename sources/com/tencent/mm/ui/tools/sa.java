package com.tencent.mm.ui.tools;

import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation;

/* loaded from: classes3.dex */
public class sa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197409d;

    public sa(ShowVideoUI showVideoUI) {
        this.f197409d = showVideoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ShowVideoUI showVideoUI = this.f197409d;
        showVideoUI.I = false;
        boolean z16 = showVideoUI.G;
        if (z16) {
            if (z16) {
                View viewFindViewById = showVideoUI.findViewById(R.id.ght);
                View viewFindViewById2 = showVideoUI.findViewById(R.id.tvk);
                viewFindViewById2.setBackgroundColor(showVideoUI.getResources().getColor(R.color.f35550f3));
                RelativeLayout relativeLayout = showVideoUI.K;
                if (relativeLayout != null) {
                    gw4.b.b(showVideoUI.K).j(new ja(showVideoUI, relativeLayout.getHeight(), viewFindViewById)).n(new ia(showVideoUI, viewFindViewById, viewFindViewById2)).f(150L).k();
                }
                RedesignVideoPlayerSeekBarWithAnimation redesignVideoPlayerSeekBarWithAnimation = showVideoUI.C;
                if (redesignVideoPlayerSeekBarWithAnimation != null) {
                    redesignVideoPlayerSeekBarWithAnimation.setVisibility(8);
                    showVideoUI.K6();
                }
            }
            showVideoUI.P6(false);
            return;
        }
        if (!z16) {
            View viewFindViewById3 = showVideoUI.findViewById(R.id.ght);
            showVideoUI.setNavigationbarColor(showVideoUI.getResources().getColor(R.color.f35393an));
            showVideoUI.findViewById(R.id.tvk).setBackgroundColor(showVideoUI.getResources().getColor(R.color.BW_0_Alpha_0_5));
            RelativeLayout relativeLayout2 = showVideoUI.K;
            if (relativeLayout2 != null) {
                gw4.b.b(showVideoUI.K).j(new ga(showVideoUI, relativeLayout2.getHeight(), viewFindViewById3)).n(new fa(showVideoUI, viewFindViewById3)).f(150L).k();
            }
            RedesignVideoPlayerSeekBarWithAnimation redesignVideoPlayerSeekBarWithAnimation2 = showVideoUI.C;
            if (redesignVideoPlayerSeekBarWithAnimation2 != null) {
                redesignVideoPlayerSeekBarWithAnimation2.setVisibility(0);
                showVideoUI.K6();
            }
        }
        showVideoUI.P6(true);
    }
}
