package nx3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.ViewGroup;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Objects;

/* loaded from: classes4.dex */
public abstract class b extends a2 {

    /* renamed from: s, reason: collision with root package name */
    public boolean f315110s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f315111t;

    /* renamed from: u, reason: collision with root package name */
    public ys3.a f315112u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f315113v;

    /* renamed from: w, reason: collision with root package name */
    public final BroadcastReceiver f315114w;

    public b(Context context, d0 d0Var, ViewGroup viewGroup) {
        ys3.a aVar;
        super(context, d0Var, viewGroup);
        this.f315111t = true;
        a aVar2 = new a(this);
        this.f315114w = aVar2;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        try {
            SnsMethodCalculate.markStartTimeMs("newInstance", "com.tencent.mm.plugin.sns.ad.landingpage.helper.video.VideoCompletionMessageHelper");
            try {
                aVar = new ys3.a(this);
                SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.ad.landingpage.helper.video.VideoCompletionMessageHelper");
            } catch (Throwable unused) {
                SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.ad.landingpage.helper.video.VideoCompletionMessageHelper");
                aVar = null;
            }
            this.f315112u = aVar;
            u4.d dVarA = u4.d.a(this.f155306d);
            IntentFilter intentFilter = new IntentFilter("com.tencent.mm.adlanding.close_exposure_voice");
            intentFilter.addAction("com.tencent.mm.adlanding.video.action.PAUSE_OR_RESUME");
            dVarA.b(aVar2, intentFilter);
            Objects.toString(aVar2);
        } catch (Throwable unused2) {
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void G() {
        SnsMethodCalculate.markStartTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        super.G();
        if (this.f315111t) {
            boolean z16 = false;
            this.f315111t = false;
            SnsMethodCalculate.markStartTimeMs("initVoiceStatus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
            if (s().t() && !Q()) {
                z16 = true;
            }
            if (z16) {
                T();
            } else {
                N();
            }
            SnsMethodCalculate.markEndTimeMs("initVoiceStatus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        }
        SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        super.H();
        this.f315113v = true;
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        super.I();
        u4.d dVarA = u4.d.a(this.f155306d);
        BroadcastReceiver broadcastReceiver = this.f315114w;
        dVarA.d(broadcastReceiver);
        this.f315113v = true;
        Objects.toString(broadcastReceiver);
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        super.K();
        this.f315113v = false;
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
    }

    public void L() {
        SnsMethodCalculate.markStartTimeMs("closeOtherExposureVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        Intent intent = new Intent("com.tencent.mm.adlanding.close_exposure_voice");
        intent.putExtra("para_id", m().f315124d);
        u4.d.a(this.f155306d).c(intent);
        SnsMethodCalculate.markEndTimeMs("closeOtherExposureVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
    }

    public abstract void N();

    public int O() {
        SnsMethodCalculate.markStartTimeMs("getContextHashCode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        Context context = this.f155306d;
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("getContextHashCode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
            return 0;
        }
        int iHashCode = context.hashCode();
        SnsMethodCalculate.markEndTimeMs("getContextHashCode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        return iHashCode;
    }

    public boolean P() {
        SnsMethodCalculate.markStartTimeMs("isForceHideFullScreenIcon", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        boolean zS = s().s();
        SnsMethodCalculate.markEndTimeMs("isForceHideFullScreenIcon", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        return zS;
    }

    public boolean Q() {
        SnsMethodCalculate.markStartTimeMs("isForceHideVoiceIcon", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        boolean zS = s().s();
        SnsMethodCalculate.markEndTimeMs("isForceHideVoiceIcon", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        return zS;
    }

    public abstract boolean S();

    public abstract void T();

    public abstract void U();

    public abstract void V();
}
