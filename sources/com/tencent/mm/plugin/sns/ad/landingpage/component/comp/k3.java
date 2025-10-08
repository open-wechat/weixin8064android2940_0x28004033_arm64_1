package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AudioPlayerEvent;
import com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton;
import com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView;
import com.tencent.mm.plugin.sns.ad.widget.appcompat.AdAppCompatTextView;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class k3 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 {
    public static final q2 T = new q2(null);
    public AdAppCompatTextView A;
    public boolean B;
    public String C;
    public final PlayActionButton D;
    public final SeekBarView E;
    public kotlinx.coroutines.x0 F;
    public final androidx.lifecycle.o G;
    public final kotlinx.coroutines.flow.h2 H;
    public final List I;

    /* renamed from: J, reason: collision with root package name */
    public final SnsAdNativeLandingPagesUI f153143J;
    public final nt0.g K;
    public final nt0.i L;
    public final ss3.n M;
    public final BroadcastReceiver N;
    public int P;
    public int Q;
    public int R;
    public int S;

    /* renamed from: s, reason: collision with root package name */
    public final Context f153144s;

    /* renamed from: t, reason: collision with root package name */
    public final js3.a0 f153145t;

    /* renamed from: u, reason: collision with root package name */
    public final int f153146u;

    /* renamed from: v, reason: collision with root package name */
    public final View f153147v;

    /* renamed from: w, reason: collision with root package name */
    public final MMRoundCornerImageView f153148w;

    /* renamed from: x, reason: collision with root package name */
    public LinearLayout f153149x;

    /* renamed from: y, reason: collision with root package name */
    public AdAppCompatTextView f153150y;

    /* renamed from: z, reason: collision with root package name */
    public LinearLayout f153151z;

    /* JADX WARN: Multi-variable type inference failed */
    public k3(Context context, js3.a0 a0Var, ViewGroup viewGroup) {
        super(context, a0Var, viewGroup);
        this.f153144s = context;
        this.f153145t = a0Var;
        this.f153146u = a0Var != null ? a0Var.F : 0;
        this.f153147v = new View(context);
        this.f153148w = new MMRoundCornerImageView(context);
        this.C = "";
        this.D = new PlayActionButton(context);
        this.E = new SeekBarView(context);
        androidx.lifecycle.y yVar = context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null;
        this.G = yVar != null ? yVar.getLifecycle() : null;
        this.H = kotlinx.coroutines.flow.q2.b(0, 1, zk5.u.DROP_OLDEST, 1, null);
        this.I = new ArrayList();
        this.f153143J = context instanceof SnsAdNativeLandingPagesUI ? (SnsAdNativeLandingPagesUI) context : null;
        this.K = new r2();
        this.L = new nt0.i();
        this.M = new ss3.n();
        this.N = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                SnsMethodCalculate.markStartTimeMs("onReceive", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$receiver$1");
                kotlin.jvm.internal.o.g(context2, "context");
                kotlin.jvm.internal.o.g(intent, "intent");
                String stringExtra = intent.getStringExtra("identity");
                k3 k3Var = this.f153017a;
                if (kotlin.jvm.internal.o.b(stringExtra, k3.O(k3Var))) {
                    SnsMethodCalculate.markEndTimeMs("onReceive", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$receiver$1");
                    return;
                }
                try {
                    if (kotlin.jvm.internal.o.b("com.tencent.mm.adlanding.close_exposure_voice", intent.getAction())) {
                        ((kotlinx.coroutines.flow.p2) k3Var.X()).e(2);
                    }
                } catch (Throwable unused) {
                }
                SnsMethodCalculate.markEndTimeMs("onReceive", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$receiver$1");
            }
        };
    }

    public static final /* synthetic */ nt0.i L(k3 k3Var) {
        SnsMethodCalculate.markStartTimeMs("access$getAudioHelperTool$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        nt0.i iVar = k3Var.L;
        SnsMethodCalculate.markEndTimeMs("access$getAudioHelperTool$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        return iVar;
    }

    public static final /* synthetic */ Context N(k3 k3Var) {
        SnsMethodCalculate.markStartTimeMs("access$getContext$p$s1258133964", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        Context context = k3Var.f153144s;
        SnsMethodCalculate.markEndTimeMs("access$getContext$p$s1258133964", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        return context;
    }

    public static final /* synthetic */ String O(k3 k3Var) {
        SnsMethodCalculate.markStartTimeMs("access$getPlayerId$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        String str = k3Var.C;
        SnsMethodCalculate.markEndTimeMs("access$getPlayerId$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object P(com.tencent.mm.plugin.sns.ad.landingpage.component.comp.k3 r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.k3.P(com.tencent.mm.plugin.sns.ad.landingpage.component.comp.k3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void Q(k3 k3Var) {
        SnsMethodCalculate.markStartTimeMs("access$sendPlayBroadcast", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        k3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("sendPlayBroadcast", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        u4.d dVarA = u4.d.a(k3Var.f153144s);
        kotlin.jvm.internal.o.f(dVarA, "getInstance(...)");
        Intent intent = new Intent("com.tencent.mm.adlanding.close_exposure_voice");
        intent.putExtra("identity", k3Var.C);
        dVarA.c(intent);
        SnsMethodCalculate.markEndTimeMs("sendPlayBroadcast", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        SnsMethodCalculate.markEndTimeMs("access$sendPlayBroadcast", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        if (!super.B(jSONObject)) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            return false;
        }
        if (jSONObject != null) {
            try {
                ss3.n nVar = this.M;
                nVar.getClass();
                SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ad.landingpage.helper.PlayedTimeReporter");
                nVar.a();
                long j16 = nVar.f358793a;
                SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ad.landingpage.helper.PlayedTimeReporter");
                jSONObject.put("playedTime", j16);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingMusicComponent", "setComponentKVReportData, exp=" + e16, null);
                SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
                return false;
            }
        }
        if (jSONObject != null) {
            jSONObject.put("musicDuration", this.S);
        }
        if (jSONObject != null) {
            jSONObject.put("playCompletedCount", this.Q);
        }
        if (jSONObject != null) {
            jSONObject.put("playCount", this.P);
        }
        if (this.Q > 0) {
            this.R = this.S;
        }
        if (jSONObject != null) {
            jSONObject.put("maxPlayTime", this.R);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingMusicComponent", "kv13387:" + jSONObject, null);
        SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void G() {
        SnsMethodCalculate.markStartTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        super.G();
        SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        super.H();
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        super.I();
        kotlinx.coroutines.x0 x0Var = this.F;
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
        List list = this.I;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((IListener) it.next()).dead();
        }
        ((ArrayList) list).clear();
        u4.d dVarA = u4.d.a(this.f153144s);
        kotlin.jvm.internal.o.f(dVarA, "getInstance(...)");
        dVarA.d(this.N);
        nt0.i iVar = this.L;
        if (iVar != null) {
            iVar.a();
        }
        try {
            yt0.c.b(this.C);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        super.K();
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
    }

    public final float S(int i16) {
        SnsMethodCalculate.markStartTimeMs("convertXmlPx", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        js3.a0 a0Var = this.f153145t;
        if (a0Var == null) {
            SnsMethodCalculate.markEndTimeMs("convertXmlPx", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            return 0.0f;
        }
        float fO = mx3.z0.o(i16, a0Var.N, a0Var.P, a0Var.Q);
        SnsMethodCalculate.markEndTimeMs("convertXmlPx", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        return fO;
    }

    public final PlayActionButton T() {
        SnsMethodCalculate.markStartTimeMs("getActionBtn", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        SnsMethodCalculate.markEndTimeMs("getActionBtn", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        return this.D;
    }

    public final ss3.n U() {
        SnsMethodCalculate.markStartTimeMs("getPlayedTimeReporter", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        SnsMethodCalculate.markEndTimeMs("getPlayedTimeReporter", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        return this.M;
    }

    public final RoundCornerRelativeLayout V() {
        SnsMethodCalculate.markStartTimeMs("getRootView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        View view = this.f155313n;
        RoundCornerRelativeLayout roundCornerRelativeLayout = view != null ? (RoundCornerRelativeLayout) view.findViewById(R.id.f39398kh) : null;
        RoundCornerRelativeLayout roundCornerRelativeLayout2 = roundCornerRelativeLayout instanceof RoundCornerRelativeLayout ? roundCornerRelativeLayout : null;
        SnsMethodCalculate.markEndTimeMs("getRootView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        return roundCornerRelativeLayout2;
    }

    public final SeekBarView W() {
        SnsMethodCalculate.markStartTimeMs("getSeekBar", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        SnsMethodCalculate.markEndTimeMs("getSeekBar", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        return this.E;
    }

    public final kotlinx.coroutines.flow.h2 X() {
        SnsMethodCalculate.markStartTimeMs("getUserControlFlow", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        kotlinx.coroutines.flow.h2 h2Var = this.H;
        SnsMethodCalculate.markEndTimeMs("getUserControlFlow", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        return h2Var;
    }

    public final void Y(int i16) {
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("initCommon", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        AdAppCompatTextView adAppCompatTextView = this.f153150y;
        if (adAppCompatTextView == null) {
            SnsMethodCalculate.markEndTimeMs("initCommon", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            return;
        }
        adAppCompatTextView.setTextColor(i16);
        adAppCompatTextView.setGravity(16);
        String str3 = "";
        js3.a0 a0Var = this.f153145t;
        if (a0Var == null || (str = a0Var.H) == null) {
            str = "";
        }
        adAppCompatTextView.setText(str);
        adAppCompatTextView.setMarqueeRepeatLimit(Integer.MAX_VALUE);
        adAppCompatTextView.setSelected(true);
        adAppCompatTextView.requestFocus();
        AdAppCompatTextView adAppCompatTextView2 = this.A;
        if (adAppCompatTextView2 == null) {
            SnsMethodCalculate.markEndTimeMs("initCommon", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            return;
        }
        adAppCompatTextView2.setGravity(16);
        adAppCompatTextView2.setMarqueeRepeatLimit(Integer.MAX_VALUE);
        adAppCompatTextView2.setTextColor(i16);
        if (a0Var != null && (str2 = a0Var.I) != null) {
            str3 = str2;
        }
        adAppCompatTextView2.setText(str3);
        adAppCompatTextView2.setSelected(true);
        adAppCompatTextView2.setAlpha(0.5f);
        adAppCompatTextView2.requestFocus();
        x2 x2Var = new x2(this);
        PlayActionButton playActionButton = this.D;
        playActionButton.getClass();
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton");
        playActionButton.f153531f = i16;
        playActionButton.setGravity(17);
        playActionButton.f153530e = new hv3.a(playActionButton.getContext(), ((Number) x2Var.invoke(2)).floatValue(), i16);
        View view = playActionButton.actionImg;
        playActionButton.addView(view, (int) ((Number) x2Var.invoke(64)).floatValue(), (int) ((Number) x2Var.invoke(64)).floatValue());
        playActionButton.addView(playActionButton.f153530e, (int) ((Number) x2Var.invoke(88)).floatValue(), (int) ((Number) x2Var.invoke(88)).floatValue());
        playActionButton.setShowLoading(false);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.addRule(13);
        }
        hv3.a aVar = playActionButton.f153530e;
        Object layoutParams3 = aVar != null ? aVar.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.addRule(13);
        }
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton");
        this.E.setProgress(0.0f);
        SnsMethodCalculate.markEndTimeMs("initCommon", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
    }

    public final boolean Z() {
        SnsMethodCalculate.markStartTimeMs("isPlayingInFront", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        boolean z16 = false;
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f153143J;
        if (snsAdNativeLandingPagesUI != null ? snsAdNativeLandingPagesUI.C2 : false) {
            if (kotlin.jvm.internal.o.b(snsAdNativeLandingPagesUI != null ? snsAdNativeLandingPagesUI.D2 : null, this.C)) {
                z16 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("isPlayingInFront", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        return z16;
    }

    public final void a0(final androidx.lifecycle.y yVar, final String playerId, final boolean z16, final di5.l callback) {
        SnsMethodCalculate.markStartTimeMs("listenAudioEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        kotlin.jvm.internal.o.g(playerId, "playerId");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (yVar == null) {
            SnsMethodCalculate.markEndTimeMs("listenAudioEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            return;
        }
        final kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        IListener<AudioPlayerEvent> iListener = new IListener<AudioPlayerEvent>(yVar) { // from class: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$listenAudioEvent$1
            {
                this.__eventId = 1218151603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String str;
                IListener iListener2;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$listenAudioEvent$1");
                AudioPlayerEvent event = (AudioPlayerEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$listenAudioEvent$1");
                kotlin.jvm.internal.o.g(event, "event");
                dl.g0 g0Var = event.f51336g;
                if (g0Var == null || (str = g0Var.f212879c) == null || !kotlin.jvm.internal.o.b(str, playerId)) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$listenAudioEvent$1");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingMusicComponent", "music comp event called with: action = [" + g0Var.f212877a + ']', null);
                    boolean zBooleanValue = ((Boolean) callback.invoke(g0Var)).booleanValue();
                    if (z16 && zBooleanValue && (iListener2 = (IListener) h0Var.f292782d) != null) {
                        iListener2.dead();
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$listenAudioEvent$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$listenAudioEvent$1");
                return false;
            }
        };
        h0Var.f292782d = iListener;
        iListener.alive();
        ((ArrayList) this.I).add(h0Var.f292782d);
        SnsMethodCalculate.markEndTimeMs("listenAudioEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void f() {
        SnsMethodCalculate.markStartTimeMs("applyLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        super.f();
        SnsMethodCalculate.markEndTimeMs("applyLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010c  */
    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g() {
        /*
            Method dump skipped, instructions count: 1624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.k3.g():void");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        return R.layout.cps;
    }
}
