package com.tencent.mm.plugin.sns.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sight.decode.ui.SnsAdNativeLandingPagesVideoPlayerLoadingBar;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.VideoSightView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tmassistantsdk.downloadservice.Downloads;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class SnsAdNativeLandingTestUI extends MMActivity {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f157025i = 0;

    /* renamed from: e, reason: collision with root package name */
    public VideoSightView f157026e;

    /* renamed from: f, reason: collision with root package name */
    public SnsAdNativeLandingPagesVideoPlayerLoadingBar f157027f;

    /* renamed from: g, reason: collision with root package name */
    public double f157028g = 0.0d;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f157029h = new com.tencent.mm.sdk.platformtools.q3();

    public static /* synthetic */ VideoSightView K6(SnsAdNativeLandingTestUI snsAdNativeLandingTestUI) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        VideoSightView videoSightView = snsAdNativeLandingTestUI.f157026e;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        return videoSightView;
    }

    public static void L6(SnsAdNativeLandingTestUI snsAdNativeLandingTestUI) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        snsAdNativeLandingTestUI.getClass();
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        snsAdNativeLandingTestUI.f157026e.f(snsAdNativeLandingTestUI.f157028g);
        snsAdNativeLandingTestUI.f157026e.start();
        snsAdNativeLandingTestUI.f157029h.post(new fd(snsAdNativeLandingTestUI));
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        return R.layout.f45495cq4;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        super.onCreate(bundle);
        this.mController.K();
        getWindow().setFlags(1024, 1024);
        ((Button) findViewById(R.id.n59)).setOnClickListener(new wc(this));
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.n58);
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        int width = windowManager.getDefaultDisplay().getWidth();
        int height = windowManager.getDefaultDisplay().getHeight();
        String str = vj0.b.D() + "/sns_ad_landingpages";
        StringBuilder sb6 = new StringBuilder("adId_image_");
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        sb6.append(com.tencent.mm.sdk.platformtools.z2.b("http://mmsns.qpic.cn/mmsns/pUBe8EmICSCsszwvTNz7XO46mx3SDurmV95hHIeQvib0AEVBGYU02Mg/150".getBytes()));
        String string = sb6.toString();
        String str2 = "adId_stream_" + com.tencent.mm.sdk.platformtools.z2.b("http://wxsnsdy.tc.qq.com/105/20210/snsdyvideodownload?filekey=30280201010421301f0201690402534804105d999cf2831eae6ca6e65b177800230f0204009297fd0400&amp;bizid=1023&amp;hy=SH&amp;fileparam=302c020101042530230204136ffd9302045719f85d02024ef202031e8d7f02030f42400204045a320a0201000400".getBytes());
        View viewInflate = layoutInflater.inflate(R.layout.cpx, (ViewGroup) null);
        viewInflate.setMinimumHeight(height);
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.n4r);
        VideoSightView videoSightView = new VideoSightView(getContext());
        this.f157026e = videoSightView;
        videoSightView.setLoop(false);
        viewGroup2.addView(this.f157026e, 0, new LinearLayout.LayoutParams(-1, -1));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.bottomMargin = com.tencent.mm.sdk.platformtools.j.d(getContext(), getContext().getResources().getDimension(R.dimen.f36699i1));
        SnsAdNativeLandingPagesVideoPlayerLoadingBar snsAdNativeLandingPagesVideoPlayerLoadingBar = new SnsAdNativeLandingPagesVideoPlayerLoadingBar(getContext());
        this.f157027f = snsAdNativeLandingPagesVideoPlayerLoadingBar;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(snsAdNativeLandingPagesVideoPlayerLoadingBar, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingTestUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        snsAdNativeLandingPagesVideoPlayerLoadingBar.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(snsAdNativeLandingPagesVideoPlayerLoadingBar, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingTestUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f157026e.setPlayProgressCallback(true);
        ((ViewGroup) viewInflate).addView(this.f157027f, layoutParams);
        this.f157027f.setIplaySeekCallback(new xc(this));
        this.f157027f.setOnPlayButtonClickListener(new yc(this));
        this.f157027f.setIsPlay(this.f157026e.isPlaying());
        SnsAdNativeLandingPagesVideoPlayerLoadingBar snsAdNativeLandingPagesVideoPlayerLoadingBar2 = this.f157027f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(snsAdNativeLandingPagesVideoPlayerLoadingBar2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingTestUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        snsAdNativeLandingPagesVideoPlayerLoadingBar2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(snsAdNativeLandingPagesVideoPlayerLoadingBar2, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingTestUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f157027f.a(0);
        this.f157026e.setVideoCallback(new ad(this));
        this.f157026e.setEnableConfigChanged(false);
        this.f157026e.setOnClickListener(new bd(this));
        viewGroup.addView(viewInflate, new LinearLayout.LayoutParams(width, height));
        this.f157026e.post(new cd(this));
        new ld(str, string, com.tencent.mm.plugin.sns.model.l4.sd(), new dd(this), 0).execute("http://mmsns.qpic.cn/mmsns/pUBe8EmICSCsszwvTNz7XO46mx3SDurmV95hHIeQvib0AEVBGYU02Mg/150");
        new ld(str, str2, com.tencent.mm.plugin.sns.model.l4.sd(), new ed(this), Downloads.SPLIT_RANGE_SIZE_WAP).execute("http://wxsnsdy.tc.qq.com/105/20210/snsdyvideodownload?filekey=30280201010421301f0201690402534804105d999cf2831eae6ca6e65b177800230f0204009297fd0400&amp;bizid=1023&amp;hy=SH&amp;fileparam=302c020101042530230204136ffd9302045719f85d02024ef202031e8d7f02030f42400204045a320a0201000400");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
    }
}
