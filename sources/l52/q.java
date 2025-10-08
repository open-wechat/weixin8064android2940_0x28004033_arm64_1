package l52;

import ah0.v;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.util.Size;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderSeekEvent;
import com.tencent.mm.autogen.events.FinderVideoStateActionEvent;
import com.tencent.mm.autogen.events.MultiTalkActionEvent;
import com.tencent.mm.autogen.events.MultiTalkStatusEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.finder.floatball.BaseFinderMiniViewHelper$checkVideoState$1;
import com.tencent.mm.plugin.finder.megavideo.ui.FinderMegaVideoMiniView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import dl.zc;
import kotlin.jvm.internal.o;
import l52.j;
import l52.k;
import l52.p;
import l52.q;
import oe2.a4;
import oe2.z3;
import wq4.q04;

/* loaded from: classes13.dex */
public abstract class q extends com.tencent.mm.plugin.ball.service.d {

    /* renamed from: n */
    public ho4.j0 f295943n;

    /* renamed from: o */
    public final oh5.g f295944o = oh5.h.a(new i(this));

    /* renamed from: p */
    public long f295945p;

    /* renamed from: q */
    public final BaseFinderMiniViewHelper$checkVideoState$1 f295946q;

    /* renamed from: r */
    public final IListener f295947r;

    /* renamed from: s */
    public final IListener f295948s;

    /* renamed from: t */
    public final IListener f295949t;

    /* renamed from: u */
    public final IListener f295950u;

    /* renamed from: v */
    public long f295951v;

    public q() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f295946q = new IListener<FinderVideoStateActionEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.floatball.BaseFinderMiniViewHelper$checkVideoState$1
            public BaseFinderMiniViewHelper$checkVideoState$1(final b0 b0Var2) {
                super(b0Var2);
                this.__eventId = 1725810328;
            }

            /* JADX WARN: Removed duplicated region for block: B:44:0x0037  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r6) {
                /*
                    r5 = this;
                    com.tencent.mm.autogen.events.FinderVideoStateActionEvent r6 = (com.tencent.mm.autogen.events.FinderVideoStateActionEvent) r6
                    java.lang.String r0 = "event"
                    kotlin.jvm.internal.o.g(r6, r0)
                    r0 = 1
                    l52.q r1 = r5.f105478d
                    dl.qd r6 = r6.f51683g
                    if (r6 != 0) goto Lf
                    goto L3a
                Lf:
                    boolean r2 = r1.B1()
                    r3 = 0
                    if (r2 == 0) goto L38
                    com.tencent.mm.plugin.ball.model.BallInfo r2 = r1.f87720d
                    int r2 = r2.f87634d
                    r4 = 32
                    if (r2 == r4) goto L22
                    r4 = 20
                    if (r2 != r4) goto L37
                L22:
                    com.tencent.mm.plugin.finder.megavideo.ui.FinderMegaVideoMiniView r2 = r1.m2()
                    com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy r2 = r2.getVideoView()
                    if (r2 == 0) goto L34
                    boolean r2 = r2.isPlaying()
                    if (r2 != r0) goto L34
                    r2 = r0
                    goto L35
                L34:
                    r2 = r3
                L35:
                    if (r2 == 0) goto L38
                L37:
                    r3 = r0
                L38:
                    r6.f213911a = r3
                L3a:
                    if (r6 != 0) goto L3d
                    goto L4a
                L3d:
                    boolean r6 = r1.B1()
                    if (r6 == 0) goto L4a
                    com.tencent.mm.plugin.finder.megavideo.ui.FinderMegaVideoMiniView r6 = r1.m2()
                    r6.getVideoView()
                L4a:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.floatball.BaseFinderMiniViewHelper$checkVideoState$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f295947r = new IListener<VoipEvent>(b0Var2) { // from class: com.tencent.mm.plugin.finder.floatball.BaseFinderMiniViewHelper$voipCallEvent$1
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipEvent event = (VoipEvent) iEvent;
                o.g(event, "event");
                v.V(new p(this.f105482d, event));
                return false;
            }
        };
        this.f295948s = new IListener<MultiTalkActionEvent>(b0Var2) { // from class: com.tencent.mm.plugin.finder.floatball.BaseFinderMiniViewHelper$multiTalkActionListener$1
            {
                this.__eventId = 1177822575;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MultiTalkActionEvent event = (MultiTalkActionEvent) iEvent;
                o.g(event, "event");
                v.V(new j(this.f105480d, event));
                return false;
            }
        };
        this.f295949t = new IListener<MultiTalkStatusEvent>(b0Var2) { // from class: com.tencent.mm.plugin.finder.floatball.BaseFinderMiniViewHelper$multiTaskCreateListener$1
            {
                this.__eventId = -1297118925;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MultiTalkStatusEvent event = (MultiTalkStatusEvent) iEvent;
                o.g(event, "event");
                v.V(new k(this.f105481d, event));
                return false;
            }
        };
        this.f295950u = new IListener<FinderSeekEvent>(b0Var2) { // from class: com.tencent.mm.plugin.finder.floatball.BaseFinderMiniViewHelper$finderSeekEventListener$1
            {
                this.__eventId = -220111540;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderThumbPlayerProxy videoView;
                FinderSeekEvent event = (FinderSeekEvent) iEvent;
                o.g(event, "event");
                zc zcVar = event.f51666g;
                if (!x8.K0(zcVar.f214735a)) {
                    String str = zcVar.f214735a;
                    q qVar = this.f105479d;
                    FinderThumbPlayerProxy videoView2 = qVar.m2().getVideoView();
                    if (o.b(str, videoView2 != null ? videoView2.getVideoMediaId() : null) && (videoView = qVar.m2().getVideoView()) != null) {
                        videoView.a(zcVar.f214736b, true);
                    }
                }
                return true;
            }
        };
    }

    public static void h2(q qVar, q04 mediaObj, boolean z16, boolean z17, boolean z18, boolean z19, int i16, Object obj) {
        Object l1Var;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addCoverMiniView");
        }
        boolean z26 = (i16 & 2) != 0 ? false : z16;
        boolean z27 = (i16 & 4) != 0 ? false : z17;
        boolean z28 = (i16 & 8) != 0 ? false : z18;
        boolean z29 = (i16 & 16) != 0 ? false : z19;
        qVar.getClass();
        kotlin.jvm.internal.o.g(mediaObj, "mediaObj");
        qVar.m2().f(qVar.l2(), qVar.k2());
        qVar.m2().setPadding(0, 0, 0, 0);
        FinderMegaVideoMiniView finderMegaVideoMiniViewM2 = qVar.m2();
        finderMegaVideoMiniViewM2.getClass();
        finderMegaVideoMiniViewM2.d();
        finderMegaVideoMiniViewM2.e();
        finderMegaVideoMiniViewM2.shapeType = ef2.e.f220862g;
        finderMegaVideoMiniViewM2.avatarIv.setImageDrawable(null);
        if (mediaObj.getInteger(2) == 9) {
            String string = mediaObj.getString(16);
            boolean z36 = x8.f182599a;
            if (string == null) {
                string = "";
            }
            String string2 = mediaObj.getString(20);
            if (string2 == null) {
                string2 = "";
            }
            String strConcat = string.concat(string2);
            if (x8.K0(strConcat)) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(mediaObj.getString(1));
                String string3 = mediaObj.getString(19);
                sb6.append(string3 != null ? string3 : "");
                strConcat = sb6.toString();
            }
            l1Var = new z3(strConcat, f40.f119621e);
        } else {
            l1Var = x8.K0(mediaObj.getString(16)) ? new oe2.l1(mediaObj, f40.f119622f, null, null, 12, null) : new a4(mediaObj, f40.f119621e, null, 4, null);
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        p1Var.e().c(l1Var, finderMegaVideoMiniViewM2.avatarIv, p1Var.h(oe2.o1.F));
        p2(qVar, z26, false, 0, z27, z28, z29, false, false, false, false, 964, null);
    }

    public static void p2(q qVar, boolean z16, boolean z17, int i16, boolean z18, boolean z19, boolean z26, boolean z27, boolean z28, boolean z29, boolean z36, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: internalAddMiniView");
        }
        boolean z37 = (i17 & 1) != 0 ? false : z16;
        boolean z38 = (i17 & 2) != 0 ? false : z17;
        int i18 = (i17 & 4) != 0 ? z38 ? 1 : 2 : i16;
        boolean z39 = (i17 & 8) != 0 ? false : z18;
        boolean z46 = (i17 & 16) != 0 ? false : z19;
        boolean z47 = (i17 & 32) != 0 ? false : z26;
        boolean z48 = (i17 & 64) != 0 ? true : z27;
        boolean z49 = (i17 & 128) != 0 ? true : z28;
        boolean z56 = (i17 & 256) != 0 ? true : z29;
        boolean z57 = (i17 & 512) != 0 ? true : z36;
        if (qVar.B1()) {
            m2.j("BaseFinderMiniViewHelper", "addMiniView, has ball, but view is different, ballInfo.customView:%s", qVar.f87720d.f87638h);
            BallInfo ballInfo = qVar.f87720d;
            ballInfo.I = true;
            ballInfo.H = z38 ? 4 : 2048;
            ballInfo.f87638h = qVar.m2();
            BallInfo ballInfo2 = qVar.f87720d;
            ballInfo2.f87633J = false;
            ballInfo2.F = true;
            ballInfo2.f87641n = i18;
            BallInfo.BallButtonInfo ballButtonInfo = ballInfo2.f87642o;
            ballButtonInfo.f87659f = z48;
            ballButtonInfo.f87658e = z49;
            ballButtonInfo.f87661h = z56;
            ballButtonInfo.f87664n = z39;
            ballButtonInfo.f87666p = z46;
            ballButtonInfo.f87668r = z47;
            ballButtonInfo.f87657d = z57;
            qVar.z2();
            qVar.G0();
        } else {
            d dVar = new d(qVar, z38, i18, z48, z49, z56, z39, z46, z47, z57);
            long j16 = qVar.f295951v + 200;
            boolean z58 = x8.f182599a;
            long jCurrentTimeMillis = j16 - System.currentTimeMillis();
            if (jCurrentTimeMillis > 0 || z37) {
                m2.j("FinderMegaVideoMiniViewHelper", "addMiniView, no ball, add delayed:%s", Long.valueOf(jCurrentTimeMillis));
                x3.i(dVar, z37 ? 200L : jCurrentTimeMillis);
            } else {
                dVar.run();
            }
            FinderThumbPlayerProxy videoView = qVar.m2().getVideoView();
            if (videoView != null && videoView.isPlaying()) {
                y2(qVar, false, 1, null);
            }
        }
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().T(false);
    }

    public static /* synthetic */ void y2(q qVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestAudioFocus");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        qVar.x2(z16);
    }

    public void g2() {
        m2.j("BaseFinderMiniViewHelper", "abandonAudioFocus", null);
        ho4.j0 j0Var = this.f295943n;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        this.f295943n = null;
    }

    public final void i2(boolean z16) {
        m2().f(l2(), k2());
        m2().setPadding(0, 0, 0, 0);
        FinderMegaVideoMiniView finderMegaVideoMiniViewM2 = m2();
        finderMegaVideoMiniViewM2.d();
        finderMegaVideoMiniViewM2.e();
        finderMegaVideoMiniViewM2.shapeType = ef2.e.f220863h;
        TextView textView = finderMegaVideoMiniViewM2.f114122d;
        textView.setVisibility(0);
        textView.setTextSize(14.0f);
        textView.setText(R.string.gu9);
        finderMegaVideoMiniViewM2.avatarIv.setImageDrawable(new ColorDrawable(-16777216));
        finderMegaVideoMiniViewM2.setContentDescription(finderMegaVideoMiniViewM2.getResources().getString(R.string.jp6));
        BallInfo ballInfo = this.f87720d;
        ballInfo.f87642o.f87657d = false;
        ballInfo.f87643p.f87654d = null;
        p2(this, z16, false, 0, false, false, false, false, false, false, false, TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED, null);
    }

    public void j2() {
    }

    public View.OnClickListener k2() {
        return new c(this);
    }

    public abstract View.OnClickListener l2();

    public final FinderMegaVideoMiniView m2() {
        return (FinderMegaVideoMiniView) ((oh5.n) this.f295944o).getValue();
    }

    public boolean n2() {
        return false;
    }

    public void q2() {
    }

    public void r2(int i16, int i17) {
    }

    public void s2() {
    }

    public void t2() {
    }

    public void u2() {
    }

    public void v2() {
        this.f295946q.dead();
        this.f295947r.dead();
        this.f295948s.dead();
        this.f295949t.dead();
        this.f295950u.dead();
    }

    public boolean w2() {
        g2();
        if (!B1()) {
            m2.j("BaseFinderMiniViewHelper", "removeMiniView, no ball, view:%s", m2());
            return false;
        }
        m2.j("BaseFinderMiniViewHelper", "removeMiniView, has ball, view:%s", m2());
        boolean z16 = x8.f182599a;
        this.f295951v = System.currentTimeMillis();
        m2().d();
        v2();
        a0();
        return true;
    }

    public void x2(boolean z16) {
        m2.j("BaseFinderMiniViewHelper", "requestAudioFocus", null);
        ho4.j0 j0Var = this.f295943n;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        ho4.j0 j0VarIg = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.o.f263806c, new o(this));
        this.f295943n = j0VarIg;
        if (z16) {
            boolean z17 = false;
            if (j0VarIg != null && ((io4.e) j0VarIg).f271784c) {
                z17 = true;
            }
            if (z17) {
                return;
            }
            q2();
        }
    }

    public final void z2() {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo.f87639i == null) {
            ballInfo.f87639i = new Point();
        }
        ef2.c cVar = FinderMegaVideoMiniView.f114121s;
        Resources resources = a3.f181960a.getResources();
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        Size sizeA = cVar.a(resources, m2().getShapeType());
        this.f87720d.f87639i.x = sizeA.getWidth();
        this.f87720d.f87639i.y = sizeA.getHeight();
        m2.j("BaseFinderMiniViewHelper", "setLiveViewSize %s", this.f87720d.f87639i);
    }
}
