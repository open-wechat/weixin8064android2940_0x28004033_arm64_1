package com.tencent.mm.plugin.sns.ui.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h63.j;
import h63.n;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import n04.b0;
import n04.t;
import n04.u;
import n04.v;
import n04.w;
import rd5.t0;
import t64.k;

/* loaded from: classes4.dex */
public class SnsTimelineVideoView extends OnlineVideoView {

    /* renamed from: k2, reason: collision with root package name */
    public static final /* synthetic */ int f160771k2 = 0;

    /* renamed from: b2, reason: collision with root package name */
    public v f160772b2;

    /* renamed from: c2, reason: collision with root package name */
    public b0 f160773c2;

    /* renamed from: d2, reason: collision with root package name */
    public String f160774d2;

    /* renamed from: e2, reason: collision with root package name */
    public long f160775e2;

    /* renamed from: f2, reason: collision with root package name */
    public View f160776f2;

    /* renamed from: g2, reason: collision with root package name */
    public volatile boolean f160777g2;

    /* renamed from: h2, reason: collision with root package name */
    public boolean f160778h2;

    /* renamed from: i2, reason: collision with root package name */
    public volatile boolean f160779i2;

    /* renamed from: j2, reason: collision with root package name */
    public w f160780j2;

    public SnsTimelineVideoView(Context context, boolean z16) {
        super(context, z16);
        this.f160772b2 = v.AVAILABLE;
        this.f160775e2 = 0L;
        this.f160777g2 = false;
        this.f160778h2 = false;
        this.f160779i2 = false;
        this.f160780j2 = null;
        b0();
    }

    private void b0() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        this.f160776f2 = findViewById(R.id.f43707p13);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView
    public void C() {
        Bitmap bitmap;
        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        w3 w3Var = this.B;
        if (w3Var instanceof ThumbPlayerVideoView) {
            ThumbPlayerVideoView thumbPlayerVideoView = (ThumbPlayerVideoView) w3Var;
            try {
                bitmap = thumbPlayerVideoView.getBitmap(thumbPlayerVideoView.getWidth() / 2, thumbPlayerVideoView.getHeight() / 2);
            } catch (OutOfMemoryError unused) {
                m2.e("MicroMsg.Sns.SnsOnlineVideoView", "OOM occurs, ignore bitmap", null);
                bitmap = null;
            }
            if (bitmap != null) {
                this.F.setImageBitmap(bitmap);
            }
        }
        super.C();
        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView
    public void H() {
        SnsMethodCalculate.markStartTimeMs("resumePlay", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        super.H();
        m2.j("MicroMsg.Sns.SnsOnlineVideoView", "%s resumePlay, setState PLAYING", Integer.valueOf(hashCode()));
        this.f160772b2 = v.PLAYING;
        this.f160775e2 = System.currentTimeMillis();
        a0();
        R(true);
        SnsMethodCalculate.markEndTimeMs("resumePlay", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
    }

    public void Y() {
        SnsMethodCalculate.markStartTimeMs("doUICallback", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        try {
            w wVar = this.f160780j2;
            if (wVar != null) {
                wVar.l(this.f160774d2);
                this.f160780j2 = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Sns.SnsOnlineVideoView", e16, "doUICallback", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("doUICallback", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
    }

    public final void Z(String str) {
        SnsMethodCalculate.markStartTimeMs("doUICallbackAsync", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        if (this.f160780j2 != null && !x8.K0(str)) {
            post(new u(this, str));
        }
        SnsMethodCalculate.markEndTimeMs("doUICallbackAsync", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
    }

    public void a0() {
        SnsMethodCalculate.markStartTimeMs("hidePlayBtn", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        View view = this.f160776f2;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/video/SnsTimelineVideoView", "hidePlayBtn", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            a.f(view, "com/tencent/mm/plugin/sns/ui/video/SnsTimelineVideoView", "hidePlayBtn", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            m2.j("MicroMsg.Sns.SnsOnlineVideoView", "%s refreshPlayBtn gone", Integer.valueOf(hashCode()));
        }
        SnsMethodCalculate.markEndTimeMs("hidePlayBtn", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
    }

    public boolean c0() {
        boolean z16;
        n nVar;
        SnsMethodCalculate.markStartTimeMs("isPause", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        w3 w3Var = this.B;
        if (w3Var instanceof VideoPlayerTextureView) {
            j jVar = ((VideoPlayerTextureView) w3Var).f181008m;
            z16 = (jVar == null || (nVar = jVar.f259375f) == null || nVar.f259394j != 4) ? false : true;
            SnsMethodCalculate.markEndTimeMs("isPause", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
            return z16;
        }
        if (w3Var instanceof ThumbPlayerVideoView) {
            z16 = ((ThumbPlayerVideoView) w3Var).f164611u == 6;
            SnsMethodCalculate.markEndTimeMs("isPause", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
            return z16;
        }
        m2.e("MicroMsg.Sns.SnsOnlineVideoView", "videoview not VideoPlayerTextureView", null);
        SnsMethodCalculate.markEndTimeMs("isPause", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        return false;
    }

    public void d0() {
        SnsMethodCalculate.markStartTimeMs("onDestroyAsync", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        m2.j("MicroMsg.Sns.SnsOnlineVideoView", "%d onDestroyAsync", Integer.valueOf(hashCode()));
        Z(this.f160774d2);
        this.f160774d2 = "";
        this.f160777g2 = true;
        t64.u uVar = this.f156712r1;
        if (uVar != null) {
            ((k) uVar).p();
            this.f156712r1 = null;
        }
        if (this.G != null) {
            this.G.p();
            this.G.d();
            this.G = null;
        }
        q();
        ((t0) t0.f344539d).g(new t(this));
        SnsMethodCalculate.markEndTimeMs("onDestroyAsync", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
    }

    public void e0() {
        SnsMethodCalculate.markStartTimeMs("onDestroyWithoutCallback", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        this.f160774d2 = "";
        super.y();
        this.f160777g2 = false;
        m2.j("MicroMsg.Sns.SnsOnlineVideoView", "%d onDestroyWithoutCallback succ", Integer.valueOf(hashCode()));
        SnsMethodCalculate.markEndTimeMs("onDestroyWithoutCallback", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
    }

    public void f0(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        C();
        m2.j("MicroMsg.Sns.SnsOnlineVideoView", "%s pausePlay, setState ATTACHING", Integer.valueOf(hashCode()));
        this.f160772b2 = v.ATTACHING;
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
            View view = this.f160776f2;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList);
                a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/video/SnsTimelineVideoView", "showPlayBtn", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                a.f(view, "com/tencent/mm/plugin/sns/ui/video/SnsTimelineVideoView", "showPlayBtn", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                m2.j("MicroMsg.Sns.SnsOnlineVideoView", "%s refreshPlayBtn visible", Integer.valueOf(hashCode()));
            }
            SnsMethodCalculate.markEndTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        }
        q();
        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
    }

    public void g0() {
        SnsMethodCalculate.markStartTimeMs("pausePlayWithoutChangePlayBtn", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        f0(false);
        m2.j("MicroMsg.Sns.SnsOnlineVideoView", "%s pausePlayWithoutChangePlayBtn, setState ATTACHING", Integer.valueOf(hashCode()));
        SnsMethodCalculate.markEndTimeMs("pausePlayWithoutChangePlayBtn", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
    }

    public View getInnerVideoView() {
        SnsMethodCalculate.markStartTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        Object obj = this.B;
        if (!(obj instanceof View)) {
            SnsMethodCalculate.markEndTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
            return null;
        }
        View view = (View) obj;
        SnsMethodCalculate.markEndTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        return view;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        super.onDetachedFromWindow();
        m2.j("MicroMsg.Sns.SnsOnlineVideoView", "%s onDetachedFromWindow, setState AVAILABLE, %s", Integer.valueOf(hashCode()), Boolean.valueOf(this.f160778h2));
        this.f160772b2 = v.AVAILABLE;
        if (this.f160778h2) {
            this.f160778h2 = false;
        } else {
            d0();
        }
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
    }

    public void setUICallback(w wVar) {
        SnsMethodCalculate.markStartTimeMs("setUICallback", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        m2.j("MicroMsg.Sns.SnsOnlineVideoView", "%s videoview setUICallback", Integer.valueOf(hashCode()));
        this.f160780j2 = wVar;
        SnsMethodCalculate.markEndTimeMs("setUICallback", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView
    public void y() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        Z(this.f160774d2);
        this.f160774d2 = "";
        super.y();
        this.f160777g2 = false;
        this.f160779i2 = true;
        m2.j("MicroMsg.Sns.SnsOnlineVideoView", "%d on destroy succ", Integer.valueOf(hashCode()));
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView
    public void z() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        a0();
        super.z();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
    }

    public SnsTimelineVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f160772b2 = v.AVAILABLE;
        this.f160775e2 = 0L;
        this.f160777g2 = false;
        this.f160778h2 = false;
        this.f160779i2 = false;
        this.f160780j2 = null;
        b0();
    }

    public SnsTimelineVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f160772b2 = v.AVAILABLE;
        this.f160775e2 = 0L;
        this.f160777g2 = false;
        this.f160778h2 = false;
        this.f160779i2 = false;
        this.f160780j2 = null;
        b0();
    }

    public SnsTimelineVideoView(Context context) {
        super(context, (AttributeSet) null);
        this.f160772b2 = v.AVAILABLE;
        this.f160775e2 = 0L;
        this.f160777g2 = false;
        this.f160778h2 = false;
        this.f160779i2 = false;
        this.f160780j2 = null;
        b0();
    }
}
