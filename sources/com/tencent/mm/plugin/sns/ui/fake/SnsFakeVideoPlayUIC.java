package com.tencent.mm.plugin.sns.ui.fake;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.autogen.events.VoipCallingStatusEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import ho4.j0;
import ho4.k0;
import ho4.u;
import io4.e;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import oc4.x;
import oh5.g;
import oh5.h;
import oh5.n;
import rr4.f;
import sy3.e0;
import sy3.g0;

/* loaded from: classes4.dex */
public final class SnsFakeVideoPlayUIC extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final g f158549d;

    /* renamed from: e, reason: collision with root package name */
    public long f158550e;

    /* renamed from: f, reason: collision with root package name */
    public q2 f158551f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f158552g;

    /* renamed from: h, reason: collision with root package name */
    public String f158553h;

    /* renamed from: i, reason: collision with root package name */
    public int f158554i;

    /* renamed from: m, reason: collision with root package name */
    public int f158555m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f158556n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f158557o;

    /* renamed from: p, reason: collision with root package name */
    public final IListener f158558p;

    /* renamed from: q, reason: collision with root package name */
    public j0 f158559q;

    /* renamed from: r, reason: collision with root package name */
    public final g0 f158560r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsFakeVideoPlayUIC(final AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f158549d = h.a(new e0(this));
        this.f158550e = -1L;
        this.f158553h = "";
        this.f158554i = -1;
        this.f158555m = -1;
        this.f158558p = new IListener<VoipCallingStatusEvent>(activity) { // from class: com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$voipCallEventListener$1
            {
                this.__eventId = 1965200980;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$voipCallEventListener$1");
                VoipCallingStatusEvent event = (VoipCallingStatusEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$voipCallEventListener$1");
                o.g(event, "event");
                if (event.f52283g.f214197d == 11) {
                    SnsFakeVideoPlayUIC snsFakeVideoPlayUIC = this;
                    VideoCompositionPlayView videoCompositionPlayViewB3 = SnsFakeVideoPlayUIC.B3(snsFakeVideoPlayUIC);
                    SnsMethodCalculate.markStartTimeMs("access$getMutePlay$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                    boolean z16 = snsFakeVideoPlayUIC.f158556n;
                    SnsMethodCalculate.markEndTimeMs("access$getMutePlay$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                    videoCompositionPlayViewB3.f(z16);
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$voipCallEventListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$voipCallEventListener$1");
                return false;
            }
        };
        this.f158560r = new g0(this, activity);
    }

    public static final /* synthetic */ VideoCompositionPlayView B3(SnsFakeVideoPlayUIC snsFakeVideoPlayUIC) {
        SnsMethodCalculate.markStartTimeMs("access$getBackgroundVideoPreview", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        VideoCompositionPlayView videoCompositionPlayViewC3 = snsFakeVideoPlayUIC.C3();
        SnsMethodCalculate.markEndTimeMs("access$getBackgroundVideoPreview", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        return videoCompositionPlayViewC3;
    }

    public final VideoCompositionPlayView C3() {
        SnsMethodCalculate.markStartTimeMs("getBackgroundVideoPreview", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        Object value = ((n) this.f158549d).getValue();
        o.f(value, "getValue(...)");
        VideoCompositionPlayView videoCompositionPlayView = (VideoCompositionPlayView) value;
        SnsMethodCalculate.markEndTimeMs("getBackgroundVideoPreview", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        return videoCompositionPlayView;
    }

    public final boolean D3() {
        SnsMethodCalculate.markStartTimeMs("requestFoucs", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        j0 j0Var = this.f158559q;
        if (j0Var != null) {
            o.d(j0Var);
            SnsMethodCalculate.markEndTimeMs("requestFoucs", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
            return ((e) j0Var).f271784c;
        }
        j0 j0VarIg = ((k0) n0.c(k0.class)).ig(u.f263812c, null);
        this.f158559q = j0VarIg;
        boolean z16 = false;
        if (j0VarIg != null && ((e) j0VarIg).f271784c) {
            z16 = true;
        }
        boolean z17 = !z16;
        SnsMethodCalculate.markEndTimeMs("requestFoucs", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        return z17;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        this.f158552g = getIntent().getBooleanExtra("intent_video_is_preview", false);
        String stringExtra = getIntent().getStringExtra("intent_video_background_word_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f158553h = stringExtra;
        this.f158554i = getIntent().getIntExtra("intent_video_sns_local_id", -1);
        this.f158556n = getIntent().getBooleanExtra("intent_video_is_mute_play", false);
        this.f158555m = getIntent().getIntExtra("intent_video_sns_create_time", -1);
        m2.j("MicroMsg.SnsFakeVideoPlayUIC", "initView >> " + this.f158553h + ", " + this.f158552g + ", " + this.f158554i, null);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        if (this.f158550e != -1) {
            f fVar = (f) n0.c(f.class);
            long j16 = this.f158550e;
            ((x) fVar).getClass();
            mc4.g gVar = mc4.g.f303869a;
            m2.j("MicroMsg.SnsFakeVideoPlayManager", "destroy: " + j16, null);
            HashMap map = mc4.g.f303870b;
            mc4.h hVar = (mc4.h) map.get(Long.valueOf(j16));
            if (hVar != null) {
                ((gk3.f) hVar.f303872b).a();
                hVar.f303873c.k();
            }
            map.remove(Long.valueOf(j16));
            C3().g();
        }
        q2 q2Var = this.f158551f;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        super.onPause();
        this.f158558p.dead();
        C3().pause();
        j0 j0Var = this.f158559q;
        if (j0Var != null) {
            ((k0) n0.c(k0.class)).nh(j0Var);
        }
        this.f158559q = null;
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        this.f158558p.alive();
        C3().i();
        boolean zD3 = D3();
        m2.j("MicroMsg.SnsFakeVideoPlayUIC", "fake video preview gainFocus:" + zD3, null);
        C3().f(zD3);
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
    }
}
