package com.tencent.mm.plugin.sns.ad.widget.adpag;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.l0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SnsAdInteractionEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import com.tencent.tav.core.AssetExtension;
import dl.zu;
import pw3.x0;
import s65.u1;
import s65.v1;

/* loaded from: classes4.dex */
public class AdPAGFrameContainer extends FrameLayout implements androidx.lifecycle.x {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f153550p = 0;

    /* renamed from: d, reason: collision with root package name */
    public MMPAGView f153551d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f153552e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f153553f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f153554g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f153555h;

    /* renamed from: i, reason: collision with root package name */
    public long f153556i;

    /* renamed from: m, reason: collision with root package name */
    public final u1 f153557m;

    /* renamed from: n, reason: collision with root package name */
    public final v1 f153558n;

    /* renamed from: o, reason: collision with root package name */
    public final IListener f153559o;

    public AdPAGFrameContainer(Context context) {
        this(context, null);
    }

    public static /* synthetic */ ImageView a(AdPAGFrameContainer adPAGFrameContainer) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        ImageView imageView = adPAGFrameContainer.f153552e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        return imageView;
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("resetPAGViewStatus", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        try {
        } catch (Throwable th6) {
            m2.e("AdPAGFrameContainer", "resetPAGViewStatus exp is " + th6, null);
        }
        if (this.f153553f) {
            m2.j("AdPAGFrameContainer", "resetPAGViewStatus, mIsReset is true so return", null);
            SnsMethodCalculate.markEndTimeMs("resetPAGViewStatus", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
            return;
        }
        ImageView imageView = this.f153552e;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        MMPAGView mMPAGView = this.f153551d;
        if (mMPAGView != null) {
            mMPAGView.setVisibility(8);
            d();
            SnsMethodCalculate.markStartTimeMs("stopListenPAGView", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
            MMPAGView mMPAGView2 = this.f153551d;
            if (mMPAGView2 == null) {
                SnsMethodCalculate.markEndTimeMs("stopListenPAGView", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
            } else {
                try {
                    if (this.f153554g) {
                        this.f153554g = false;
                        mMPAGView2.i(this.f153558n);
                        m2.j("AdPAGFrameContainer", "stopListenPagView", null);
                    }
                } catch (Throwable unused) {
                }
                SnsMethodCalculate.markEndTimeMs("stopListenPAGView", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
            }
            SnsMethodCalculate.markStartTimeMs("stopListenFlushListener", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
            MMPAGView mMPAGView3 = this.f153551d;
            if (mMPAGView3 == null) {
                SnsMethodCalculate.markEndTimeMs("stopListenFlushListener", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
            } else {
                try {
                    if (this.f153555h) {
                        this.f153555h = false;
                        mMPAGView3.j(this.f153557m);
                        m2.j("AdPAGFrameContainer", "stopListenFlushListener", null);
                    }
                } catch (Throwable unused2) {
                }
                SnsMethodCalculate.markEndTimeMs("stopListenFlushListener", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
            }
            this.f153553f = true;
            m2.j("AdPAGFrameContainer", "resetPAGViewStatus", null);
        }
        SnsMethodCalculate.markEndTimeMs("resetPAGViewStatus", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        if (this.f153551d != null) {
            setProgress(0.0d);
            this.f153551d.setVisibility(0);
            SnsMethodCalculate.markStartTimeMs("startListenPAGView", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
            MMPAGView mMPAGView = this.f153551d;
            if (mMPAGView == null) {
                SnsMethodCalculate.markEndTimeMs("startListenPAGView", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
            } else {
                try {
                    if (!this.f153554g) {
                        this.f153554g = true;
                        mMPAGView.a(this.f153558n);
                        m2.j("AdPAGFrameContainer", "startListenPagView", null);
                    }
                } catch (Throwable unused) {
                }
                SnsMethodCalculate.markEndTimeMs("startListenPAGView", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
            }
            this.f153551d.post(new f(this));
            this.f153553f = false;
            m2.j("AdPAGFrameContainer", AssetExtension.SCENE_PLAY, null);
        }
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        MMPAGView mMPAGView = this.f153551d;
        if (mMPAGView != null) {
            mMPAGView.post(new h(this));
            m2.j("AdPAGFrameContainer", "stop", null);
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        b();
        setEventListenerEnabled(false);
        super.onDetachedFromWindow();
        m2.j("AdPAGFrameContainer", "onDetachedFromWindow", null);
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
    }

    @l0(androidx.lifecycle.m.ON_PAUSE)
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        try {
            m2.j("AdPAGFrameContainer", "onPause", null);
            b();
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        SnsMethodCalculate.markStartTimeMs("onStartTemporaryDetach", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        super.onStartTemporaryDetach();
        SnsMethodCalculate.markEndTimeMs("onStartTemporaryDetach", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
    }

    public void setEventListenerEnabled(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEventListenerEnabled", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        m2.j("AdPAGFrameContainer", "setEventListenerEnabled: " + z16, null);
        IListener iListener = this.f153559o;
        try {
            if (z16) {
                iListener.alive();
            } else {
                iListener.dead();
            }
        } catch (Throwable th6) {
            m2.e("AdPAGFrameContainer", "setEventListenerEnabled, exp is" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("setEventListenerEnabled", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
    }

    public void setProgress(double d16) {
        SnsMethodCalculate.markStartTimeMs("setProgress", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        MMPAGView mMPAGView = this.f153551d;
        if (mMPAGView != null) {
            mMPAGView.setProgress(d16);
        }
        SnsMethodCalculate.markEndTimeMs("setProgress", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
    }

    public void setSnsId(long j16) {
        SnsMethodCalculate.markStartTimeMs("setSnsId", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        this.f153556i = j16;
        SnsMethodCalculate.markEndTimeMs("setSnsId", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
    }

    public AdPAGFrameContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdPAGFrameContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f153553f = false;
        this.f153557m = new d(this);
        this.f153558n = new e(this);
        this.f153559o = new IListener<SnsAdInteractionEvent>(b0.f50648d) { // from class: com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer.6
            {
                this.__eventId = 783234387;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$6");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$6");
                zu zuVar = ((SnsAdInteractionEvent) iEvent).f52133g;
                int i17 = zuVar.f214781a;
                long j16 = zuVar.f214782b;
                StringBuilder sb6 = new StringBuilder("snsAdInteractionEvent callback, visibility is ");
                sb6.append(i17);
                sb6.append(", snsId is ");
                sb6.append(x0.t0(j16));
                sb6.append(", curSnsId is ");
                int i18 = AdPAGFrameContainer.f153550p;
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
                AdPAGFrameContainer adPAGFrameContainer = AdPAGFrameContainer.this;
                long j17 = adPAGFrameContainer.f153556i;
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
                sb6.append(x0.t0(j17));
                sb6.append(", adPAGFrameContainer hashCode is ");
                sb6.append(adPAGFrameContainer.hashCode());
                m2.j("AdPAGFrameContainer", sb6.toString(), null);
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
                long j18 = adPAGFrameContainer.f153556i;
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
                if (j18 != j16) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$6");
                } else {
                    adPAGFrameContainer.setVisibility(i17);
                    if (i17 == 8) {
                        adPAGFrameContainer.setEventListenerEnabled(false);
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$6");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$6");
                return false;
            }
        };
        if (context instanceof androidx.lifecycle.y) {
            ((androidx.lifecycle.y) context).getLifecycle().a(this);
        }
    }
}
