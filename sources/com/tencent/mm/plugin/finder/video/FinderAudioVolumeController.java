package com.tencent.mm.plugin.finder.video;

import ah0.v;
import android.animation.ValueAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderVolumeKeyEvent;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import d05.o0;
import d05.u;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import kotlin.jvm.internal.o;
import kq1.a;
import o32.g;
import oh5.l;
import oh5.n;
import ph5.c1;
import pp2.f5;
import vs4.c;
import wq4.al2;
import xm2.ha;
import xm2.o9;
import xm2.p;
import xm2.q;
import xm2.r;

/* loaded from: classes9.dex */
public final class FinderAudioVolumeController extends o0 {

    /* renamed from: x, reason: collision with root package name */
    public static float f122713x;

    /* renamed from: y, reason: collision with root package name */
    public static float f122714y;

    /* renamed from: z, reason: collision with root package name */
    public static float f122715z;

    /* renamed from: e, reason: collision with root package name */
    public Context f122716e;

    /* renamed from: f, reason: collision with root package name */
    public BroadcastReceiver f122717f;

    /* renamed from: g, reason: collision with root package name */
    public ValueAnimator f122718g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f122719h;

    /* renamed from: i, reason: collision with root package name */
    public float f122720i;

    /* renamed from: m, reason: collision with root package name */
    public float f122721m;

    /* renamed from: n, reason: collision with root package name */
    public String f122722n = "";

    /* renamed from: o, reason: collision with root package name */
    public final FinderAudioVolumeController$volumeKeyEvent$1 f122723o;

    /* renamed from: p, reason: collision with root package name */
    public float f122724p;

    /* renamed from: q, reason: collision with root package name */
    public float f122725q;

    /* renamed from: r, reason: collision with root package name */
    public float f122726r;

    /* renamed from: s, reason: collision with root package name */
    public float f122727s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f122728t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f122729u;

    /* renamed from: v, reason: collision with root package name */
    public WindowManager f122730v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f122731w;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.video.FinderAudioVolumeController$volumeKeyEvent$1] */
    public FinderAudioVolumeController() {
        final b0 b0Var = b0.f50648d;
        this.f122723o = new IListener<FinderVolumeKeyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.video.FinderAudioVolumeController$volumeKeyEvent$1
            {
                this.__eventId = -635004757;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderVolumeKeyEvent event = (FinderVolumeKeyEvent) iEvent;
                o.g(event, "event");
                int i16 = event.f51684g.f213989a;
                return true;
            }
        };
        a20 a20Var = a20.f118939a;
        this.f122724p = ((Number) ((g) ((n) a20.f119190qb).getValue()).p()).floatValue();
        this.f122725q = ((Number) ((g) ((n) a20.f119220sb).getValue()).p()).floatValue();
    }

    public static final Map G3(float f16, float f17, FinderAudioVolumeController finderAudioVolumeController, al2 al2Var) {
        ha f118002p;
        FeedData feedData;
        l[] lVarArr = new l[7];
        int i16 = 0;
        lVarArr[0] = new l("finder_tab_context_id", al2Var.getString(2));
        lVarArr[1] = new l("finder_context_id", al2Var.getString(1));
        lVarArr[2] = new l("comment_scene", Integer.valueOf(al2Var.getInteger(5)));
        lVarArr[3] = new l("before_adjust_volume", Float.valueOf(f16));
        lVarArr[4] = new l("after_adjust_volume", Float.valueOf(f17));
        ValueAnimator valueAnimator = finderAudioVolumeController.f122718g;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            i16 = 1;
        }
        lVarArr[5] = new l("if_volume_regular_increase", Integer.valueOf(i16));
        o9 o9VarF3 = ((FinderVideoRecycler) ((ia0) u.f207372a.e(f5.class).c(ia0.class))).F3(finderAudioVolumeController.f122716e);
        FinderThumbPlayerProxy finderThumbPlayerProxy = o9VarF3 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) o9VarF3 : null;
        lVarArr[6] = new l("feed_id", v.t((finderThumbPlayerProxy == null || (f118002p = finderThumbPlayerProxy.getF118002p()) == null || (feedData = f118002p.f424940f) == null) ? 0L : feedData.getExpectId()));
        return c1.j(lVarArr);
    }

    public final float A3(float f16, float f17) {
        if (f16 < f17) {
            return 1.0f;
        }
        return (float) Math.pow(10.0f, (-((f16 - f17) * 60.0f)) / 20);
    }

    public final boolean B3() {
        String str = z.f182616a;
        return c.a() && (f122713x > 0.0f || f122714y > 0.0f || f122715z > 0.0f);
    }

    public final boolean C3() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((g) ((n) a20.f119175pb).getValue()).p()).intValue() == 1;
    }

    public final boolean D3() {
        String str = z.f182616a;
        if (c.a() && C3()) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((g) ((n) a20.f119235tb).getValue()).p()).intValue() == 1) {
                return true;
            }
        }
        return false;
    }

    public final void E3(Context context) {
        o.g(context, "context");
        if (!C3() || B3() || this.f122719h) {
            return;
        }
        float f16 = this.f122726r;
        if (f16 > 0.0f) {
            float f17 = this.f122724p;
            if (f17 <= 0.0f || f16 <= f17 || this.f122725q <= 0.0f) {
                return;
            }
            a20 a20Var = a20.f118939a;
            if (((Number) ((g) ((n) a20.f119205rb).getValue()).p()).intValue() == 1) {
                float fA3 = A3(this.f122726r, this.f122724p);
                m2.j("FinderAudioVolumeController", "onFirstEnterFeedFirstFrame percent:" + this.f122726r + " threshold:" + this.f122724p + " speed:" + this.f122725q + " audioGain:" + fA3, null);
                float f18 = (((float) 1000) * (this.f122726r - this.f122724p)) / this.f122725q;
                if (f18 <= 0.0f) {
                    return;
                }
                m2.j("FinderAudioVolumeController", "animateChangeVolume " + fA3 + "  1.0  durationMs:" + f18, null);
                ValueAnimator valueAnimator = this.f122718g;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fA3, 1.0f);
                this.f122718g = valueAnimatorOfFloat;
                if (valueAnimatorOfFloat != null) {
                    valueAnimatorOfFloat.setDuration((long) f18);
                }
                ValueAnimator valueAnimator2 = this.f122718g;
                if (valueAnimator2 != null) {
                    valueAnimator2.setInterpolator(new LinearInterpolator());
                }
                ValueAnimator valueAnimator3 = this.f122718g;
                if (valueAnimator3 != null) {
                    valueAnimator3.addUpdateListener(new r(this, fA3, context));
                }
                ValueAnimator valueAnimator4 = this.f122718g;
                if (valueAnimator4 != null) {
                    valueAnimator4.addListener(new p(this));
                }
                ValueAnimator valueAnimator5 = this.f122718g;
                if (valueAnimator5 != null) {
                    valueAnimator5.addListener(new q(this, context));
                }
                ValueAnimator valueAnimator6 = this.f122718g;
                if (valueAnimator6 != null) {
                    valueAnimator6.start();
                }
            }
        }
    }

    public final void F3(int i16, float f16, float f17) {
        Context context = this.f122716e;
        if (context != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
            if (i16 == 24) {
                ((a) ((lq1.v) n0.c(lq1.v.class))).Qb("turn_up_volume", null, G3(f16, f17, this, al2VarJ3), 1, true);
            } else {
                if (i16 != 25) {
                    return;
                }
                ((a) ((lq1.v) n0.c(lq1.v.class))).Qb("turn_down_volume", null, G3(f16, f17, this, al2VarJ3), 1, true);
            }
        }
    }

    public final float I3(float f16) {
        return new BigDecimal(f16).setScale(2, RoundingMode.HALF_UP).floatValue();
    }

    public final void J3(String str, float f16) {
        TextView textView = this.f122731w;
        if (textView == null) {
            return;
        }
        textView.setText(str + '/' + I3(f16));
    }
}
