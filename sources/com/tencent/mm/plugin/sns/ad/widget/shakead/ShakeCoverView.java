package com.tencent.mm.plugin.sns.ad.widget.shakead;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ShakeCoverAnimView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxSnsSwitch;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import com.tencent.thumbplayer.api.TPOptionalID;
import pw3.l0;
import qy1.d;
import vz3.r;
import wv3.a;
import wv3.b0;
import wv3.m;
import wv3.s;
import wv3.u;
import wv3.v;
import wv3.w;

/* loaded from: classes4.dex */
public class ShakeCoverView extends FrameLayout implements x {
    public static final /* synthetic */ int C = 0;
    public boolean A;
    public wv3.x B;

    /* renamed from: d, reason: collision with root package name */
    public MMPAGView f154042d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f154043e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f154044f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f154045g;

    /* renamed from: h, reason: collision with root package name */
    public ShakeCoverAnimView f154046h;

    /* renamed from: i, reason: collision with root package name */
    public Context f154047i;

    /* renamed from: m, reason: collision with root package name */
    public SnsInfo f154048m;

    /* renamed from: n, reason: collision with root package name */
    public a f154049n;

    /* renamed from: o, reason: collision with root package name */
    public b0 f154050o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f154051p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f154052q;

    /* renamed from: r, reason: collision with root package name */
    public int f154053r;

    /* renamed from: s, reason: collision with root package name */
    public r f154054s;

    /* renamed from: t, reason: collision with root package name */
    public final Handler f154055t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f154056u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f154057v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f154058w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f154059x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f154060y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f154061z;

    public ShakeCoverView(Context context) {
        super(context);
        this.f154051p = false;
        this.f154052q = false;
        this.f154055t = new s(this);
        this.f154056u = true;
        this.f154057v = false;
        this.f154058w = false;
        this.f154059x = false;
        this.f154060y = false;
        this.f154061z = false;
        this.A = false;
        d(context);
    }

    public static /* synthetic */ MMPAGView a(ShakeCoverView shakeCoverView) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        MMPAGView mMPAGView = shakeCoverView.f154042d;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        return mMPAGView;
    }

    public void b(long j16) {
        SnsMethodCalculate.markStartTimeMs("checkShow", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.arg1 = (int) j16;
        Handler handler = this.f154055t;
        handler.removeMessages(1);
        handler.sendMessageDelayed(messageObtain, 50L);
        SnsMethodCalculate.markEndTimeMs("checkShow", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("doOnPause", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        m2.j("ShakeCoverView", "doOnPause", null);
        f();
        g();
        SnsMethodCalculate.markEndTimeMs("doOnPause", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        this.f154047i = context;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        LayoutInflater.from(context).inflate(R.layout.cq8, (ViewGroup) this, true);
        MMPAGView mMPAGView = (MMPAGView) findViewById(R.id.ko6);
        this.f154042d = mMPAGView;
        mMPAGView.o(d.g().c(new RepairerConfigRfxSnsSwitch()) == 1);
        this.f154043e = (TextView) findViewById(R.id.o_o);
        this.f154044f = (TextView) findViewById(R.id.o_e);
        this.f154045g = (ViewGroup) findViewById(R.id.o_s);
        this.f154046h = (ShakeCoverAnimView) findViewById(R.id.f39781v4);
        l0.p0(this.f154043e, R.dimen.a_x);
        l0.p0(this.f154044f, R.dimen.a_w);
        this.f154042d.post(new wv3.r(this));
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        if (context instanceof y) {
            ((y) context).getLifecycle().a(this);
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
    }

    public void e() {
        SnsMethodCalculate.markStartTimeMs("startShakeAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        m2.j("ShakeCoverView", "startShakeAnim, isUIPaused=" + this.f154052q + ", isDestroy=" + this.f154051p, null);
        if (this.f154051p || this.f154052q) {
            SnsMethodCalculate.markEndTimeMs("startShakeAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
            return;
        }
        this.f154061z = true;
        this.f154042d.post(new v(this));
        SnsMethodCalculate.markEndTimeMs("startShakeAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("stopListenShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        b0 b0Var = this.f154050o;
        if (b0Var != null) {
            if (b0Var.b()) {
                m2.j("ShakeCoverView", "stopListenShake", null);
            }
            this.f154050o.e();
        }
        SnsMethodCalculate.markEndTimeMs("stopListenShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
    }

    public void g() {
        SnsMethodCalculate.markStartTimeMs("stopShakeAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        if (this.f154061z) {
            m2.j("ShakeCoverView", "stopShakeAnim", null);
        }
        this.f154061z = false;
        this.f154042d.post(new w(this));
        SnsMethodCalculate.markEndTimeMs("stopShakeAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
    }

    public final void h(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("unSpreadUp", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        if (!this.f154060y) {
            SnsMethodCalculate.markEndTimeMs("unSpreadUp", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
            return;
        }
        m2.j("ShakeCoverView", "unSpreadUp, isForDestroy=" + z16, null);
        this.f154060y = false;
        this.A = false;
        if (z16) {
            this.f154045g.setVisibility(4);
            this.f154046h.setVisibility(4);
        } else {
            ShakeCoverAnimView shakeCoverAnimView = this.f154046h;
            shakeCoverAnimView.getClass();
            SnsMethodCalculate.markStartTimeMs("unSpreadUp", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ShakeCoverAnimView");
            m2.j("ShakeCoverAnimView", "unSpreadUp, scale=" + shakeCoverAnimView.f153801e, null);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(shakeCoverAnimView.f153800d, "alpha", 0.7f, 0.7f);
            long j16 = (long) TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE;
            objectAnimatorOfFloat.setDuration(j16);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(shakeCoverAnimView.f153800d, "scaleX", shakeCoverAnimView.f153801e, 1.0f);
            objectAnimatorOfFloat2.setDuration(j16);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(shakeCoverAnimView.f153800d, "scaleY", shakeCoverAnimView.f153801e, 1.0f);
            objectAnimatorOfFloat3.setDuration(j16);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
            animatorSet.start();
            SnsMethodCalculate.markEndTimeMs("unSpreadUp", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ShakeCoverAnimView");
            SnsMethodCalculate.markStartTimeMs("hideTipLayout", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f154045g, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat4.setDuration(500L);
            objectAnimatorOfFloat4.addListener(new u(this));
            objectAnimatorOfFloat4.start();
            SnsMethodCalculate.markEndTimeMs("hideTipLayout", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        }
        SnsMethodCalculate.markEndTimeMs("unSpreadUp", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        super.onDetachedFromWindow();
        m2.j("ShakeCoverView", "onDetachedFromWindow", null);
        if (this.f154058w && !this.f154059x) {
            m.b(this.f154048m, 2, this.f154053r);
        }
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        this.f154051p = true;
        this.f154055t.removeCallbacksAndMessages(null);
        c();
        h(true);
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        this.f154056u = true;
        this.f154057v = false;
        this.f154059x = false;
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        SnsMethodCalculate.markStartTimeMs("onStartTemporaryDetach", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        super.onStartTemporaryDetach();
        SnsMethodCalculate.markEndTimeMs("onStartTemporaryDetach", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
    public void onUIPause() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        m2.j("ShakeCoverView", "onUIPause", null);
        this.f154052q = true;
        c();
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
    public void onUIResume() {
        SnsMethodCalculate.markStartTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        m2.j("ShakeCoverView", "onUIResume", null);
        this.f154052q = false;
        SnsMethodCalculate.markEndTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
    }

    public void setOnShakeListener(wv3.x xVar) {
        SnsMethodCalculate.markStartTimeMs("setOnShakeListener", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        this.B = xVar;
        SnsMethodCalculate.markEndTimeMs("setOnShakeListener", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
    }

    public ShakeCoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f154051p = false;
        this.f154052q = false;
        this.f154055t = new s(this);
        this.f154056u = true;
        this.f154057v = false;
        this.f154058w = false;
        this.f154059x = false;
        this.f154060y = false;
        this.f154061z = false;
        this.A = false;
        d(context);
    }
}
