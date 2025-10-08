package com.tencent.mm.plugin.ball.audio_panel.view;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import b94.c;
import b94.d;
import b94.e;
import bi1.a;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import di1.o0;
import di1.p0;
import di1.q0;
import di1.t0;
import di1.u0;
import f74.b6;
import f74.k8;
import f74.u7;
import gf5.tc0;
import gi1.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.v;
import urgen.ur_0025.UR_5379;
import vj.g9;
import vj.i9;
import wt.z;
import x74.l;
import yr.j3;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u00a2\u0006\u0004\b\t\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewV4;", "Lcom/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarBaseView;", "", "getLayoutId", "getRecentPlayControlType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class AudioPanelTaskBarViewV4 extends AudioPanelTaskBarBaseView {
    public static final /* synthetic */ int B = 0;
    public int A;

    /* renamed from: p */
    public RelativeLayout f87602p;

    /* renamed from: q */
    public TextView f87603q;

    /* renamed from: r */
    public RelativeLayout f87604r;

    /* renamed from: s */
    public RelativeLayout f87605s;

    /* renamed from: t */
    public ImageView f87606t;

    /* renamed from: u */
    public RelativeLayout f87607u;

    /* renamed from: v */
    public ImageView f87608v;

    /* renamed from: w */
    public int f87609w;

    /* renamed from: x */
    public int f87610x;

    /* renamed from: y */
    public int f87611y;

    /* renamed from: z */
    public int f87612z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioPanelTaskBarViewV4(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public static final void p(AudioPanelTaskBarViewV4 audioPanelTaskBarViewV4, boolean z16) {
        audioPanelTaskBarViewV4.getClass();
        m2.j("MicroMsg.AudioPanelTaskBarViewV4", "onClickTaskBarIcon enterAudioTab: " + z16, null);
        a.f16231a.getClass();
        a.f16232b.l2();
        b currentPlayInfo = audioPanelTaskBarViewV4.getCurrentPlayInfo();
        z zVar = (z) n0.c(z.class);
        int i16 = z16 ? 4 : 3;
        Bundle bundle = new Bundle();
        bundle.putInt("key_enter_tab", z16 ? 2 : 1);
        ((vt.b) zVar).k7(1, currentPlayInfo, i16, bundle, new u0(z16, audioPanelTaskBarViewV4));
    }

    public static final void q(AudioPanelTaskBarViewV4 audioPanelTaskBarViewV4) {
        audioPanelTaskBarViewV4.getClass();
        ((u7) ((k8) ((i9) n0.c(i9.class))).Ka()).u(null);
        c cVarA = e.f13456d.a();
        if (cVarA != null) {
            UR_5379.UR_B1FF(((e) cVarA).getCppPointer());
        }
        tw4.u7.m(audioPanelTaskBarViewV4.getContext(), "\u5df2\u91cd\u7f6e");
    }

    public static final void r() {
        d dVar = e.f13456d;
        c cVarA = dVar.a();
        if (cVarA != null) {
            ((e) cVarA).g0("clicfg_ting_radio_audio_square", "1");
        }
        c cVarA2 = dVar.a();
        if (cVarA2 != null) {
            ((e) cVarA2).g0("clicfg_ting_radio_audio_top_lines", "0");
        }
    }

    public static final void s() {
        d dVar = e.f13456d;
        c cVarA = dVar.a();
        if (cVarA != null) {
            ((e) cVarA).g0("clicfg_ting_radio_audio_square", "1");
        }
        c cVarA2 = dVar.a();
        if (cVarA2 != null) {
            ((e) cVarA2).g0("clicfg_ting_radio_audio_top_lines", "1");
        }
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView, di1.n1
    public void b() {
        ((b6) ((g9) n0.c(g9.class))).fa(tc0.TingReportAction_PageDisappear, null, null);
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView, di1.n1
    public void c() {
        super.c();
        ((b6) ((g9) n0.c(g9.class))).fa(tc0.TingReportAction_PageAppear, null, null);
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public String f(b bVar) {
        if (bVar == null) {
            return "";
        }
        if (x74.d.q(bVar.f394661q)) {
            return bVar.f394663r;
        }
        if (l.g(bVar.f394660p) || x74.d.r(bVar.f394661q)) {
            return bVar.f394655h;
        }
        if (bVar.f394661q <= 0) {
            String categoryId = bVar.f394662q2;
            o.f(categoryId, "categoryId");
            if (!(categoryId.length() > 0)) {
                return l.m(bVar.f394660p) ? bVar.f394655h : "";
            }
        }
        return bVar.f394663r;
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public void g() {
        setRecentContainer((RelativeLayout) findViewById(R.id.a7_));
        this.f87602p = (RelativeLayout) findViewById(R.id.a7c);
        setRecentDescTextView((TextView) findViewById(R.id.a7d));
        setPlayButton((WeImageView) findViewById(R.id.a79));
        setLoadingButton((ProgressBar) findViewById(R.id.a78));
        this.f87603q = (TextView) findViewById(R.id.a7a);
        this.f87604r = (RelativeLayout) findViewById(R.id.a77);
        super.g();
        RelativeLayout relativeLayout = this.f87604r;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new q0(this));
        }
        RelativeLayout recentContainer = getRecentContainer();
        if (recentContainer != null) {
            recentContainer.setOnClickListener(new t0(this));
        }
        ((kq1.a) ((v) n0.c(v.class))).pe(getRecentContainer(), "tyt_mid_cont_pul_recent");
        ((kq1.a) ((v) n0.c(v.class))).pe(this.f87604r, "tyt_mid_cont_pul_recent_btn");
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public int getLayoutId() {
        return R.layout.bnr;
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public int getRecentPlayControlType() {
        return 5;
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public void i(boolean z16) {
        if (z16) {
            ((b6) ((g9) n0.c(g9.class))).ya(tc0.TingReportAction_TrianglePlay, null, null);
        } else {
            ((b6) ((g9) n0.c(g9.class))).ya(tc0.TingReportAction_DoubleBarPause, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00a9  */
    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(gi1.b r6) throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onUpdateRecentPlayView listenItemType: "
            r0.<init>(r1)
            r1 = 0
            if (r6 == 0) goto L12
            int r2 = r6.f394660p
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L13
        L12:
            r2 = r1
        L13:
            r0.append(r2)
            java.lang.String r2 = ", categoryType: "
            r0.append(r2)
            if (r6 == 0) goto L24
            int r2 = r6.f394661q
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L25
        L24:
            r2 = r1
        L25:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "MicroMsg.AudioPanelTaskBarViewV4"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            r0 = 1
            java.lang.String r1 = ""
            r2 = 0
            if (r6 != 0) goto L39
            goto La7
        L39:
            int r3 = r6.f394661q
            boolean r3 = x74.d.q(r3)
            if (r3 == 0) goto L51
            android.content.res.Resources r6 = r5.getResources()
            r3 = 2131778300(0x7f105afc, float:1.9188125E38)
            java.lang.String r6 = r6.getString(r3)
            kotlin.jvm.internal.o.d(r6)
            goto Lc6
        L51:
            int r3 = r6.f394661q
            boolean r3 = x74.d.s(r3)
            if (r3 == 0) goto L68
            android.content.res.Resources r6 = r5.getResources()
            r3 = 2131778354(0x7f105b32, float:1.9188234E38)
            java.lang.String r6 = r6.getString(r3)
            kotlin.jvm.internal.o.d(r6)
            goto Lc6
        L68:
            int r3 = r6.f394660p
            boolean r3 = x74.l.g(r3)
            if (r3 != 0) goto Lb8
            int r3 = r6.f394661q
            boolean r3 = x74.d.r(r3)
            if (r3 == 0) goto L79
            goto Lb8
        L79:
            int r3 = r6.f394661q
            if (r3 > 0) goto La9
            java.lang.String r3 = r6.f394662q2
            java.lang.String r4 = "categoryId"
            kotlin.jvm.internal.o.f(r3, r4)
            int r3 = r3.length()
            if (r3 <= 0) goto L8c
            r3 = r0
            goto L8d
        L8c:
            r3 = r2
        L8d:
            if (r3 == 0) goto L90
            goto La9
        L90:
            int r6 = r6.f394660p
            boolean r6 = x74.l.m(r6)
            if (r6 == 0) goto La7
            android.content.res.Resources r6 = r5.getResources()
            r3 = 2131778355(0x7f105b33, float:1.9188236E38)
            java.lang.String r6 = r6.getString(r3)
            kotlin.jvm.internal.o.d(r6)
            goto Lc6
        La7:
            r6 = r1
            goto Lc6
        La9:
            android.content.res.Resources r6 = r5.getResources()
            r3 = 2131778358(0x7f105b36, float:1.9188243E38)
            java.lang.String r6 = r6.getString(r3)
            kotlin.jvm.internal.o.d(r6)
            goto Lc6
        Lb8:
            android.content.res.Resources r6 = r5.getResources()
            r3 = 2131778303(0x7f105aff, float:1.918813E38)
            java.lang.String r6 = r6.getString(r3)
            kotlin.jvm.internal.o.d(r6)
        Lc6:
            int r3 = r6.length()
            if (r3 <= 0) goto Lcd
            goto Lce
        Lcd:
            r0 = r2
        Lce:
            if (r0 == 0) goto Ldb
            android.widget.TextView r0 = r5.f87603q
            if (r0 == 0) goto Le7
            r0.setText(r6)
            r0.setVisibility(r2)
            goto Le7
        Ldb:
            android.widget.TextView r6 = r5.f87603q
            if (r6 == 0) goto Le7
            r6.setText(r1)
            r0 = 8
            r6.setVisibility(r0)
        Le7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewV4.k(gi1.b):void");
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public void m(boolean z16) {
        if (z16) {
            WeImageView playButton = getPlayButton();
            if (playButton != null) {
                playButton.s(R.raw.icons_filled_pause, R.color.BW_100_Alpha_0_5);
            }
            WeImageView playButton2 = getPlayButton();
            if (playButton2 == null) {
                return;
            }
            playButton2.setContentDescription(getContext().getResources().getString(R.string.x5));
            return;
        }
        WeImageView playButton3 = getPlayButton();
        if (playButton3 != null) {
            playButton3.s(R.raw.icons_filled_specialplay, R.color.BW_100_Alpha_0_5);
        }
        WeImageView playButton4 = getPlayButton();
        if (playButton4 == null) {
            return;
        }
        playButton4.setContentDescription(getContext().getResources().getString(R.string.xf));
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (this.f87609w != getMeasuredWidth()) {
            this.f87609w = getMeasuredWidth();
            j3 j3Var = (j3) n0.c(j3.class);
            Context context = getContext();
            o.f(context, "getContext(...)");
            oh5.l lVarAa = ((xr.e) j3Var).aa(context, getContext().getResources().getDimensionPixelSize(R.dimen.d7), this.f87609w);
            this.f87610x = (int) ((Number) lVarAa.f319907d).floatValue();
            this.f87611y = (int) ((Number) lVarAa.f319908e).floatValue();
            u(this.f87605s, this.f87610x, 0);
            u(this.f87607u, this.f87611y, 0);
            u(this.f87602p, this.f87611y, this.f87610x);
        }
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView, di1.n1
    public void onResume() {
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView, di1.n1
    public void release() {
        super.release();
        this.f87602p = null;
        this.f87603q = null;
        this.f87604r = null;
        this.f87605s = null;
        this.f87606t = null;
        this.f87607u = null;
        this.f87608v = null;
    }

    public final void t(ViewGroup viewGroup, View view) {
        ViewGroup.LayoutParams layoutParams = null;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = this.A;
            } else {
                layoutParams2 = null;
            }
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (view != null) {
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if (layoutParams3 != null) {
                int i16 = this.f87612z;
                layoutParams3.width = i16;
                layoutParams3.height = i16;
                layoutParams = layoutParams3;
            }
            view.setLayoutParams(layoutParams);
        }
        if (view instanceof MMRoundCornerImageView) {
            ((MMRoundCornerImageView) view).setRadius(this.f87612z / 2);
        }
    }

    public final void u(ViewGroup viewGroup, int i16, int i17) {
        if (viewGroup == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(i16);
            marginLayoutParams.setMarginEnd(i17);
        }
        viewGroup.setLayoutParams(layoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPanelTaskBarViewV4(Context context, AttributeSet attributeSet, int i16) {
        RelativeLayout relativeLayout;
        ViewGroup.LayoutParams layoutParams;
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f87605s = (RelativeLayout) findViewById(R.id.a7p);
        this.f87607u = (RelativeLayout) findViewById(R.id.a7n);
        ((kq1.a) ((v) n0.c(v.class))).pe(this.f87605s, "tyt_mid_cont_pul_music");
        ((kq1.a) ((v) n0.c(v.class))).pe(this.f87607u, "tyt_mid_cont_pul_audio");
        this.f87606t = (ImageView) findViewById(R.id.a7o);
        this.f87608v = (ImageView) findViewById(R.id.a7m);
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.f87612z = (int) (is4.a.f(context2, R.dimen.od) * bi1.t0.a(context2));
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        this.A = (int) (is4.a.f(context3, R.dimen.oe) * bi1.t0.a(context3));
        t(this.f87605s, this.f87606t);
        t(this.f87607u, this.f87608v);
        RelativeLayout recentContainer = getRecentContainer();
        if (recentContainer != null) {
            RelativeLayout recentContainer2 = getRecentContainer();
            if (recentContainer2 == null || (layoutParams = recentContainer2.getLayoutParams()) == null) {
                layoutParams = null;
            } else {
                layoutParams.height = this.f87612z;
            }
            recentContainer.setLayoutParams(layoutParams);
        }
        if (getRecentContainer() instanceof RoundCornerRelativeLayout) {
            RelativeLayout recentContainer3 = getRecentContainer();
            RoundCornerRelativeLayout roundCornerRelativeLayout = recentContainer3 instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) recentContainer3 : null;
            if (roundCornerRelativeLayout != null) {
                roundCornerRelativeLayout.setRadius(this.f87612z / 2.0f);
            }
        }
        RelativeLayout relativeLayout2 = this.f87605s;
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(new di1.n0(this));
        }
        RelativeLayout relativeLayout3 = this.f87607u;
        if (relativeLayout3 != null) {
            relativeLayout3.setOnClickListener(new o0(this));
        }
        int i17 = com.tencent.mm.sdk.platformtools.z.f182623h;
        if (!((i17 == 788529167 || i17 == 788529166) || vs4.c.a()) || (relativeLayout = this.f87607u) == null) {
            return;
        }
        relativeLayout.setOnLongClickListener(new p0(this));
    }
}
