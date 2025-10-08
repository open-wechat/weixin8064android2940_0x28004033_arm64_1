package com.tencent.mm.mj_template.sns.backgroundwork.ui;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.maas.instamovie.MJMoviePlayer;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoipCallingStatusEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import di5.l;
import ho4.j0;
import ho4.k0;
import ho4.u;
import io4.e;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ls0.a0;
import ls0.g5;
import ls0.v;
import ls0.v4;
import ls0.x;
import rd5.t0;
import rd5.u0;
import ur0.a;
import us0.n;
import us0.p;
import us0.q;
import us0.r;
import us0.y;
import us0.z;

/* loaded from: classes6.dex */
public final class MaasFakeVideoPlayUIC extends UIComponent {

    /* renamed from: d */
    public final String f65712d;

    /* renamed from: e */
    public a0 f65713e;

    /* renamed from: f */
    public final x0 f65714f;

    /* renamed from: g */
    public boolean f65715g;

    /* renamed from: h */
    public String f65716h;

    /* renamed from: i */
    public String f65717i;

    /* renamed from: m */
    public int f65718m;

    /* renamed from: n */
    public int f65719n;

    /* renamed from: o */
    public boolean f65720o;

    /* renamed from: p */
    public boolean f65721p;

    /* renamed from: q */
    public MJTime f65722q;

    /* renamed from: r */
    public final MJMoviePlayer.OnMediaTimeChange f65723r;

    /* renamed from: s */
    public final IListener f65724s;

    /* renamed from: t */
    public j0 f65725t;

    /* renamed from: u */
    public final l f65726u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaasFakeVideoPlayUIC(final AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f65712d = "MicroMsg.Maas.FakeVideoPlayUIC#" + hashCode();
        Object objA = r3.a(null, 1, null);
        o0 o0Var = p1.f293214a;
        this.f65714f = y0.a(((b3) objA).plus(b0.f293133a));
        this.f65716h = "";
        this.f65717i = "";
        this.f65718m = -1;
        this.f65719n = -1;
        this.f65722q = MJTime.ZeroTime;
        this.f65723r = new q(this);
        this.f65724s = new IListener<VoipCallingStatusEvent>(activity) { // from class: com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC$voipCallEventListener$1
            {
                this.__eventId = 1965200980;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipCallingStatusEvent event = (VoipCallingStatusEvent) iEvent;
                o.g(event, "event");
                if (event.f52283g.f214197d != 11) {
                    return false;
                }
                MaasFakeVideoPlayUIC maasFakeVideoPlayUIC = this;
                MaasFakeVideoPlayUIC.C3(maasFakeVideoPlayUIC, maasFakeVideoPlayUIC.f65720o);
                return false;
            }
        };
        this.f65726u = new z(this, activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object B3(com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC.B3(com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void C3(MaasFakeVideoPlayUIC maasFakeVideoPlayUIC, boolean z16) {
        a0 a0Var = maasFakeVideoPlayUIC.f65713e;
        if (a0Var != null) {
            m2.j(a0Var.f299419c, "updateMovieOption: originMuted=" + z16, null);
            a0Var.f299417a.changeMuteState(z16);
        }
    }

    public static void D3(MaasFakeVideoPlayUIC maasFakeVideoPlayUIC, MJTime ZeroTime, MJTimeRange mJTimeRange, boolean z16, l lVar, int i16, Object obj) {
        MJTime endTime;
        MJTime startTime;
        if ((i16 & 1) != 0) {
            ZeroTime = MJTime.ZeroTime;
            o.f(ZeroTime, "ZeroTime");
        }
        MJTime startTime2 = ZeroTime;
        MJTimeRange mJTimeRange2 = (i16 & 2) != 0 ? null : mJTimeRange;
        if ((i16 & 4) != 0) {
            z16 = maasFakeVideoPlayUIC.I3();
        }
        boolean z17 = z16;
        l lVar2 = (i16 & 8) != 0 ? null : lVar;
        maasFakeVideoPlayUIC.getClass();
        o.g(startTime2, "startTime");
        a0 a0Var = maasFakeVideoPlayUIC.f65713e;
        if (a0Var != null) {
            if (!a0Var.a()) {
                a0Var = null;
            }
            if (a0Var != null) {
                StringBuilder sb6 = new StringBuilder("tryStartPlay, audioEnable=");
                sb6.append(z17);
                sb6.append(", startTime:");
                sb6.append(startTime2.toSeconds());
                sb6.append(", timeRangeForPlay:[");
                sb6.append((mJTimeRange2 == null || (startTime = mJTimeRange2.getStartTime()) == null) ? null : Double.valueOf(startTime.toSeconds()));
                sb6.append(',');
                sb6.append((mJTimeRange2 == null || (endTime = mJTimeRange2.getEndTime()) == null) ? null : Double.valueOf(endTime.toSeconds()));
                sb6.append("], playbackDuration:");
                sb6.append(a0Var.f299417a.getPlaybackDuration().toMilliseconds());
                m2.j(a0Var.f299419c, sb6.toString(), null);
                if (a0Var.a()) {
                    a0Var.f299421e = kotlinx.coroutines.l.d(a0Var.f299418b, null, null, new v(lVar2, a0Var, startTime2, mJTimeRange2, z17, 1, null), 3, null);
                } else if (lVar2 != null) {
                    lVar2.invoke(Boolean.FALSE);
                }
            }
        }
    }

    public final void E3() {
        a0 a0Var = this.f65713e;
        if (a0Var != null) {
            q2 q2VarD = kotlinx.coroutines.l.d(a0Var.f299418b, null, null, new ls0.z(a0Var, null), 3, null);
            ((b3) q2VarD).N(new x(a0Var));
            a0Var.f299422f = q2VarD;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object F3(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof us0.o
            if (r0 == 0) goto L13
            r0 = r6
            us0.o r0 = (us0.o) r0
            int r1 = r0.f375325g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f375325g = r1
            goto L18
        L13:
            us0.o r0 = new us0.o
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f375323e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f375325g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f375322d
            com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC r0 = (com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5d
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Class<zj0.q0> r6 = zj0.q0.class
            bv4.m r6 = bv4.n0.c(r6)
            zj0.q0 r6 = (zj0.q0) r6
            androidx.appcompat.app.AppCompatActivity r2 = r5.getActivity()
            r0.f375322d = r5
            r0.f375325g = r3
            js0.k8 r6 = (js0.k8) r6
            r6.getClass()
            ls0.g5 r6 = ls0.g5.f299614a
            ls0.m3 r3 = new ls0.m3
            r4 = 0
            r3.<init>(r2, r4)
            java.lang.String r2 = "createRenderSurface"
            java.lang.Object r6 = r6.y(r2, r3, r0)
            if (r6 != r1) goto L5c
            return r1
        L5c:
            r0 = r5
        L5d:
            android.view.SurfaceView r6 = (android.view.SurfaceView) r6
            if (r6 == 0) goto L79
            r1 = 2131303651(0x7f091ce3, float:1.8225422E38)
            android.view.View r1 = r0.findViewById(r1)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r2 = 0
            r1.addView(r6, r2)
            ls0.a0 r0 = r0.f65713e
            if (r0 == 0) goto L79
            com.tencent.maas.instamovie.MJMoviePlayer r0 = r0.f299417a
            if (r0 == 0) goto L79
            r0.setRenderView(r6)
        L79:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC.F3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object G3(kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC.G3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean I3() {
        j0 j0Var = this.f65725t;
        if (j0Var != null) {
            o.d(j0Var);
            return ((e) j0Var).f271784c;
        }
        j0 j0VarIg = ((k0) n0.c(k0.class)).ig(u.f263812c, null);
        this.f65725t = j0VarIg;
        boolean z16 = false;
        if (j0VarIg != null && ((e) j0VarIg).f271784c) {
            z16 = true;
        }
        return !z16;
    }

    public final void f(String str) {
        String str2 = this.f65712d;
        m2.e(str2, "onSdkError: " + str, null);
        if (getContext().isFinishing() || getContext().isDestroyed()) {
            m2.j(str2, "onSdkError: skip toast, " + getContext().isFinishing() + ", " + getContext().isDestroyed(), null);
            return;
        }
        Activity context = getContext();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.b(R.raw.icons_filled_info);
        b4Var.f198353c = getString(R.string.k7w);
        b4Var.f198355e = false;
        b4Var.f198359i = new a(getContext(), r.f375328d);
        b4Var.c();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f65715g = getIntent().getBooleanExtra("intent_video_is_preview", false);
        this.f65718m = getIntent().getIntExtra("intent_video_sns_local_id", -1);
        this.f65720o = getIntent().getBooleanExtra("intent_video_is_mute_play", false);
        this.f65719n = getIntent().getIntExtra("intent_video_sns_create_time", -1);
        int intExtra = getIntent().getIntExtra("report_source", 300);
        m2.j(this.f65712d, "initView >> " + this.f65716h + ", " + this.f65715g + ", " + this.f65718m + ", " + intExtra, null);
        StringBuilder sb6 = new StringBuilder("setReportScene: ");
        sb6.append(intExtra);
        sb6.append(", field: ");
        sb6.append(ms0.a.f306466b);
        m2.j("MicroMsg.MaasMovieSessionManager", sb6.toString(), null);
        ms0.a.f306466b = intExtra;
        g5.s(g5.f299614a, false, null, false, 7, null);
        kotlinx.coroutines.l.d(this.f65714f, null, null, new n(this, null), 3, null);
        this.f65724s.alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m2.j(this.f65712d, "onDestroy: ", null);
        m2.j("MicroMsg.MaasMovieSessionManager", "setReportScene: 0, field: " + ms0.a.f306466b, null);
        ms0.a.f306466b = 0;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        m2.j(this.f65712d, "onPause: ", null);
        u0 u0Var = t0.f344539d;
        p pVar = new p(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(pVar, 500L, false);
        super.onPause();
        E3();
        this.f65724s.dead();
        j0 j0Var = this.f65725t;
        if (j0Var != null) {
            ((k0) n0.c(k0.class)).nh(j0Var);
        }
        this.f65725t = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onPostDestroyed() {
        super.onPostDestroyed();
        m2.j(this.f65712d, "onPostDestroyed: ", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onPreDestroyed() {
        MJMoviePlayer mJMoviePlayer;
        super.onPreDestroyed();
        m2.j(this.f65712d, "onPreDestroyed: ", null);
        a0 a0Var = this.f65713e;
        if (a0Var != null && (mJMoviePlayer = a0Var.f299417a) != null) {
            mJMoviePlayer.setOnPlaybackMediaTimeDidChange(null);
        }
        a0 a0Var2 = this.f65713e;
        if (a0Var2 != null) {
            m2.j(a0Var2.f299419c, "release", null);
            g5 g5Var = g5.f299614a;
            q2 q2Var = a0Var2.f299422f;
            MJMoviePlayer player = a0Var2.f299417a;
            o.g(player, "player");
            m2.j("MicroMsg.MaasManager", "releaseMJMoviePlayer[" + player.hashCode() + "]: ready", null);
            g5.f299627n = kotlinx.coroutines.l.d(g5.f299625l, null, null, new v4(q2Var, player, null), 3, null);
        }
        m2.j("MicroMsg.MaasMovieSessionManager", "setReportScene: 0, field: " + ms0.a.f306466b, null);
        ms0.a.f306466b = 0;
        this.f65724s.dead();
        kotlinx.coroutines.l.d(this.f65714f, null, null, new us0.x(this, null), 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        String str = this.f65712d;
        m2.j(str, "onResume: ", null);
        this.f65724s.alive();
        m2.j(str, "resume play", null);
        kotlinx.coroutines.l.d(this.f65714f, null, null, new y(this, null), 3, null);
    }
}
