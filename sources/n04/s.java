package n04;

import android.app.Activity;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewStub;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.InsectLinearLayout;
import pq3.o3;
import pq3.p3;
import pq3.q3;
import pq3.r3;
import pq3.s3;
import pq3.t3;
import pq3.u3;
import pw3.x0;
import wq4.q84;

/* loaded from: classes4.dex */
public final class s implements f {

    /* renamed from: a, reason: collision with root package name */
    public final u3 f308046a = new u3();

    @Override // n04.f
    public int a() {
        SnsMethodCalculate.markStartTimeMs("getVideoMoveMargin", "com.tencent.mm.plugin.sns.ui.video.SnsLegacyVideoSeekBar");
        this.f308046a.getClass();
        SnsMethodCalculate.markStartTimeMs("getVideoVideoMoveMargin", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        SnsMethodCalculate.markEndTimeMs("getVideoVideoMoveMargin", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        SnsMethodCalculate.markEndTimeMs("getVideoMoveMargin", "com.tencent.mm.plugin.sns.ui.video.SnsLegacyVideoSeekBar");
        return 0;
    }

    @Override // n04.f
    public void b(Activity context, ViewStub stub, OnlineVideoView onlineView, q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.video.SnsLegacyVideoSeekBar");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(stub, "stub");
        kotlin.jvm.internal.o.g(onlineView, "onlineView");
        stub.setLayoutResource(R.layout.ech);
        stub.inflate();
        u3 u3Var = this.f308046a;
        u3Var.getClass();
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        WindowInsets rootWindowInsets = context.getWindow().getDecorView().getRootWindowInsets();
        if (rootWindowInsets != null) {
            rootWindowInsets.getSystemWindowInsetBottom();
        }
        u3Var.f330086h = q84Var;
        u3Var.f330084f = onlineView;
        u3Var.f330083e = context;
        KeyEvent.Callback videoView = onlineView.getVideoView();
        u3Var.f330085g = videoView instanceof w3 ? (w3) videoView : null;
        Activity activity = u3Var.f330083e;
        u3Var.f330080b = activity != null ? (ImageView) activity.findViewById(R.id.gzz) : null;
        Activity activity2 = u3Var.f330083e;
        u3Var.f330079a = activity2 != null ? (HeroSeekBarView) activity2.findViewById(R.id.ncv) : null;
        Activity activity3 = u3Var.f330083e;
        u3Var.f330081c = activity3 != null ? activity3.findViewById(R.id.n_0) : null;
        Activity activity4 = u3Var.f330083e;
        if (activity4 != null) {
        }
        Activity activity5 = u3Var.f330083e;
        InsectLinearLayout insectLinearLayout = activity5 != null ? (InsectLinearLayout) activity5.findViewById(R.id.t_i) : null;
        if (insectLinearLayout != null) {
            insectLinearLayout.setInsectCallback(new o3(u3Var));
        }
        Activity activity6 = u3Var.f330083e;
        TextView textView = activity6 != null ? (TextView) activity6.findViewById(R.id.t8s) : null;
        Activity activity7 = u3Var.f330083e;
        TextView textView2 = activity7 != null ? (TextView) activity7.findViewById(R.id.t8t) : null;
        HeroSeekBarView heroSeekBarView = u3Var.f330079a;
        if (heroSeekBarView != null) {
            heroSeekBarView.setIndCurrentTimeTv(textView);
        }
        HeroSeekBarView heroSeekBarView2 = u3Var.f330079a;
        if (heroSeekBarView2 != null) {
            heroSeekBarView2.setIndTotalTimeTv(textView2);
        }
        HeroSeekBarView heroSeekBarView3 = u3Var.f330079a;
        if (heroSeekBarView3 != null) {
            heroSeekBarView3.setVisibleChangeListener(new p3(u3Var));
        }
        HeroSeekBarView heroSeekBarView4 = u3Var.f330079a;
        if (heroSeekBarView4 != null) {
            HeroSeekBarView.h(heroSeekBarView4, onlineView.getVideoSpeedRatio(), false, 2, null);
        }
        HeroSeekBarView heroSeekBarView5 = u3Var.f330079a;
        if (heroSeekBarView5 != null) {
            heroSeekBarView5.setVideoSpeedChangeListener(new q3(onlineView));
        }
        HeroSeekBarView heroSeekBarView6 = u3Var.f330079a;
        if (heroSeekBarView6 != null) {
            heroSeekBarView6.setHeroSeekBarChangeListener(new r3(u3Var, onlineView));
        }
        onlineView.setSeekBarHelperCallback(new s3(u3Var));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.video.SnsLegacyVideoSeekBar");
            return;
        }
        int iB = fi5.d.b(q84Var.R) * 1000;
        SnsMethodCalculate.markStartTimeMs("getSnsVideoShowSeekBarDurationMs", "com.tencent.mm.plugin.sns.ui.SnsVideoPlayConfig");
        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_video_show_seekbar_duration, 16000);
        m2.j("MicroMsg.SnsVideoConfig", "getSnsVideoShowSeekBarDurationMs: " + iSa, null);
        SnsMethodCalculate.markEndTimeMs("getSnsVideoShowSeekBarDurationMs", "com.tencent.mm.plugin.sns.ui.SnsVideoPlayConfig");
        SnsMethodCalculate.markStartTimeMs("showSeekBarIfLessThanLimit", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(iSa);
        w3 w3Var = u3Var.f330085g;
        objArr[1] = w3Var != null ? Integer.valueOf(w3Var.getDuration()) : null;
        objArr[2] = Integer.valueOf(iB);
        m2.j("MicroMsg.SnsOnlineSeekBarHelper", "showSeekBarIfLessThanLimit limit:%d current:%d total:%d", objArr);
        HeroSeekBarView heroSeekBarView7 = u3Var.f330079a;
        if (heroSeekBarView7 != null) {
            heroSeekBarView7.setTotalTimeMs(iB);
        }
        HeroSeekBarView heroSeekBarView8 = u3Var.f330079a;
        if (heroSeekBarView8 != null) {
            heroSeekBarView8.setVisibility(0);
        }
        ImageView imageView = u3Var.f330080b;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        HeroSeekBarView heroSeekBarView9 = u3Var.f330079a;
        if (heroSeekBarView9 != null) {
            heroSeekBarView9.setVideoPlayDurationProvider(new t3(u3Var));
        }
        HeroSeekBarView heroSeekBarView10 = u3Var.f330079a;
        if (heroSeekBarView10 != null) {
            heroSeekBarView10.setInitVisible(x0.i0() || iB >= iSa);
        }
        HeroSeekBarView heroSeekBarView11 = u3Var.f330079a;
        if (heroSeekBarView11 != null) {
            heroSeekBarView11.f();
        }
        HeroSeekBarView heroSeekBarView12 = u3Var.f330079a;
        if (heroSeekBarView12 != null) {
            kotlin.jvm.internal.o.d(u3Var.f330085g);
            heroSeekBarView12.setEnableDrag(!TextUtils.isEmpty(r11.getF164603m()));
        }
        SnsMethodCalculate.markEndTimeMs("showSeekBarIfLessThanLimit", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.video.SnsLegacyVideoSeekBar");
    }

    @Override // n04.f
    public void c(int i16) {
        SnsMethodCalculate.markStartTimeMs("changeSeekBarVisible", "com.tencent.mm.plugin.sns.ui.video.SnsLegacyVideoSeekBar");
        u3 u3Var = this.f308046a;
        u3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("changeSeekBarVisible", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        HeroSeekBarView heroSeekBarView = u3Var.f330079a;
        if (heroSeekBarView != null) {
            heroSeekBarView.setInitVisible(i16 == 0);
        }
        SnsMethodCalculate.markEndTimeMs("changeSeekBarVisible", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        SnsMethodCalculate.markEndTimeMs("changeSeekBarVisible", "com.tencent.mm.plugin.sns.ui.video.SnsLegacyVideoSeekBar");
    }

    @Override // n04.f
    public void destroy() {
        SnsMethodCalculate.markStartTimeMs("destroy", "com.tencent.mm.plugin.sns.ui.video.SnsLegacyVideoSeekBar");
        u3 u3Var = this.f308046a;
        u3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("destroy", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        HeroSeekBarView heroSeekBarView = u3Var.f330079a;
        if (heroSeekBarView != null) {
            heroSeekBarView.isSeekBarActive = false;
            de5.c cVar = heroSeekBarView.hideTask;
            if (cVar != null) {
                cVar.cancel(false);
            }
        }
        u3Var.f330084f = null;
        u3Var.f330083e = null;
        u3Var.f330079a = null;
        SnsMethodCalculate.markEndTimeMs("destroy", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        SnsMethodCalculate.markEndTimeMs("destroy", "com.tencent.mm.plugin.sns.ui.video.SnsLegacyVideoSeekBar");
    }

    @Override // n04.f
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.video.SnsLegacyVideoSeekBar");
        this.f308046a.b(configuration);
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.video.SnsLegacyVideoSeekBar");
    }
}
