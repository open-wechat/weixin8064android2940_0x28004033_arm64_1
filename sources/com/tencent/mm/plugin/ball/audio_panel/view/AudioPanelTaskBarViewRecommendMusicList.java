package com.tencent.mm.plugin.ball.audio_panel.view;

import ah0.v;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import di1.a0;
import di1.b0;
import di1.p;
import di1.q;
import di1.s;
import di1.w;
import di1.x;
import di1.y;
import di1.z;
import do5.j;
import do5.k;
import f74.b6;
import f74.k8;
import f74.u4;
import gf5.ad0;
import gf5.ay;
import gf5.cb0;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.q20;
import gf5.vc0;
import gf5.yc0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pa0.a4;
import pa0.e4;
import pp2.w5;
import qa0.t;
import s74.m0;
import vj.f9;
import vj.g9;
import vj.i9;
import vj.j9;
import vj.ka;
import x74.e;
import y84.a;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u000b\u0010\fB#\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\u0004\u00a2\u0006\u0004\b\u000b\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewRecommendMusicList;", "Lcom/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarBaseView;", "", "getSubTitle", "", "getLayoutId", "getRecentPlayControlType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "di1/o", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class AudioPanelTaskBarViewRecommendMusicList extends AudioPanelTaskBarBaseView {

    /* renamed from: z */
    public static final /* synthetic */ int f87580z = 0;

    /* renamed from: p */
    public RelativeLayout f87581p;

    /* renamed from: q */
    public ImageView f87582q;

    /* renamed from: r */
    public TextView f87583r;

    /* renamed from: s */
    public TextView f87584s;

    /* renamed from: t */
    public kb0 f87585t;

    /* renamed from: u */
    public jx f87586u;

    /* renamed from: v */
    public q20 f87587v;

    /* renamed from: w */
    public boolean f87588w;

    /* renamed from: x */
    public boolean f87589x;

    /* renamed from: y */
    public k0 f87590y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioPanelTaskBarViewRecommendMusicList(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final String getSubTitle() {
        boolean zBooleanValue;
        j9 j9Var = (j9) n0.c(j9.class);
        Context context = getContext();
        o.f(context, "getContext(...)");
        q20 q20Var = this.f87587v;
        kb0 kb0Var = this.f87585t;
        e4 e4Var = (e4) j9Var;
        e4Var.getClass();
        if (!(q20Var != null && q20Var.f243533f == 1)) {
            return e4Var.aa(context);
        }
        if (kb0Var != null) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(kb0Var.d().getTitle());
            sb6.append('-');
            fz fzVarD = kb0Var.d();
            o.f(fzVarD, "getListenItem(...)");
            sb6.append(u4.b(fzVarD));
            return sb6.toString();
        }
        Boolean bool = e4Var.f325950d;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Boolean boolValueOf = Boolean.valueOf(a.f432916a.a("key_clicked_recommend", false));
            e4Var.f325950d = boolValueOf;
            o.d(boolValueOf);
            zBooleanValue = boolValueOf.booleanValue();
        }
        if (!zBooleanValue) {
            return e4Var.aa(context);
        }
        ay ayVarB = q20Var.b();
        String str = ayVarB != null ? ayVarB.hasFieldNumber(9) ? ayVarB.f238409o : "" : null;
        String str2 = str != null ? str : "";
        if (!(str2.length() > 0)) {
            str2 = null;
        }
        return str2 == null ? e4Var.aa(context) : str2;
    }

    public static final void q(AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList, q20 q20Var) {
        if (q20Var == null) {
            audioPanelTaskBarViewRecommendMusicList.getClass();
            m2.s("MicroMsg.AudioPanelTaskBarViewRecommendMusicList", "handleRedDotRecommendDataUpdate data null and ignore", null);
            return;
        }
        audioPanelTaskBarViewRecommendMusicList.f87587v = q20Var;
        ay ayVarB = q20Var.b();
        if (ayVarB != null) {
            jx jxVarB = ayVarB.b();
            String strC = jxVarB.c();
            if (strC == null || strC.length() == 0) {
                m2.j("MicroMsg.AudioPanelTaskBarViewRecommendMusicList", "handleRedDotRecommendDataUpdate categoryId invalid", null);
                audioPanelTaskBarViewRecommendMusicList.f87586u = null;
                return;
            }
            audioPanelTaskBarViewRecommendMusicList.f87586u = jxVarB;
            boolean zRa = ((k8) ((i9) n0.c(i9.class))).Ra();
            if (!audioPanelTaskBarViewRecommendMusicList.f87588w || zRa) {
                audioPanelTaskBarViewRecommendMusicList.f87589x = false;
                audioPanelTaskBarViewRecommendMusicList.f87585t = null;
                ((e4) ((j9) n0.c(j9.class))).ga(null);
                audioPanelTaskBarViewRecommendMusicList.v();
            } else {
                audioPanelTaskBarViewRecommendMusicList.f87589x = true;
            }
            StringBuilder sb6 = new StringBuilder("handleRedDotRecommendDataUpdate categoryItem: ");
            jx jxVar = audioPanelTaskBarViewRecommendMusicList.f87586u;
            sb6.append(jxVar != null ? jxVar.c() : null);
            sb6.append(", categoryItem.type: ");
            jx jxVar2 = audioPanelTaskBarViewRecommendMusicList.f87586u;
            sb6.append(jxVar2 != null ? Integer.valueOf(jxVar2.f241433n) : null);
            sb6.append(", type: ");
            q20 q20Var2 = audioPanelTaskBarViewRecommendMusicList.f87587v;
            sb6.append(q20Var2 != null ? Integer.valueOf(q20Var2.f243531d) : null);
            sb6.append(", descType: ");
            q20 q20Var3 = audioPanelTaskBarViewRecommendMusicList.f87587v;
            sb6.append(q20Var3 != null ? Integer.valueOf(q20Var3.f243533f) : null);
            sb6.append(", subTitle: ");
            sb6.append(ayVarB.hasFieldNumber(9) ? ayVarB.f238409o : "");
            sb6.append(", isPlayFromTaskBarRecommend: ");
            sb6.append(audioPanelTaskBarViewRecommendMusicList.f87588w);
            sb6.append(", idle: ");
            sb6.append(zRa);
            m2.j("MicroMsg.AudioPanelTaskBarViewRecommendMusicList", sb6.toString(), null);
        }
    }

    public static final void r(AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList, String str, boolean z16) {
        audioPanelTaskBarViewRecommendMusicList.getClass();
        if (!z16) {
            if (!(str == null || str.length() == 0)) {
                t tVar = (t) n0.c(t.class);
                ImageView imageView = audioPanelTaskBarViewRecommendMusicList.f87582q;
                if (imageView != null) {
                    ((m0) tVar).Fa(str, imageView, 0, null);
                    return;
                } else {
                    o.o("recommendCover");
                    throw null;
                }
            }
        }
        ImageView imageView2 = audioPanelTaskBarViewRecommendMusicList.f87582q;
        if (imageView2 == null) {
            o.o("recommendCover");
            throw null;
        }
        imageView2.setImageResource(R.raw.audio_panel_default_cover);
        RelativeLayout relativeLayout = audioPanelTaskBarViewRecommendMusicList.f87581p;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(relativeLayout.getContext().getResources().getColor(R.color.afe));
        } else {
            o.o("recommendContainer");
            throw null;
        }
    }

    public static final void s(AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList, String str, boolean z16) {
        TextView textView = audioPanelTaskBarViewRecommendMusicList.f87584s;
        if (textView == null) {
            o.o("recommendDesc");
            throw null;
        }
        int textSize = (int) (textView.getTextSize() * 1.2d);
        m mVarC = n0.c(w5.class);
        o.f(mVarC, "getService(...)");
        w5 w5Var = (w5) mVarC;
        if (str == null) {
            str = "";
        }
        textView.setText(w5.u5(w5Var, str, textSize, false, null, 0, null, 56, null));
        if (z16) {
            textView.setTextColor(textView.getResources().getColor(R.color.BW_100_Alpha_0_3));
        } else {
            textView.setTextColor(textView.getResources().getColor(R.color.BW_100_Alpha_0_5));
        }
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView, di1.n1
    public void a() {
        if (t()) {
            v();
        } else {
            v.J(null, new s(this));
        }
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView, di1.n1
    public void b() {
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView, di1.n1
    public void c() {
        super.c();
        ((b6) ((g9) n0.c(g9.class))).ga(1001, this.f87586u);
        u(di1.o.f211668e);
        TextView textView = this.f87584s;
        if (textView != null) {
            textView.post(new di1.v(this));
        } else {
            o.o("recommendDesc");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView, di1.n1
    public void d(ka state) {
        boolean z16;
        yc0 yc0VarC;
        cb0 cb0VarB;
        jx jxVarB;
        o.g(state, "state");
        int iYa = ((k8) ((i9) n0.c(i9.class))).ya();
        j jVarNa = ((k8) ((i9) n0.c(i9.class))).Na();
        ad0 ad0VarJ0 = jVarNa != null ? ((k) jVarNa).j0() : null;
        kb0 kb0VarB = ad0VarJ0 != null ? ad0VarJ0.b() : null;
        if (o.b((ad0VarJ0 == null || (yc0VarC = ad0VarJ0.c()) == null || (cb0VarB = yc0VarC.b()) == null || (jxVarB = cb0VarB.b()) == null) ? null : jxVarB.c(), "83101")) {
            if (kb0VarB != null) {
                this.f87585t = kb0VarB;
                v.J(null, new w(kb0VarB));
            }
            v.V(new x(this, kb0VarB != null ? u4.d(kb0VarB) : null));
            setMCurrentPlayState(state);
            z16 = true;
        } else {
            setMCurrentPlayState(ka.f383151f);
            z16 = false;
        }
        v.V(new y(this));
        state.toString();
        this.f87588w = z16;
        m2.j("MicroMsg.AudioPanelTaskBarViewRecommendMusicList", "isPlayFromTaskBarRecommend: " + this.f87588w + ", playerScene: " + iYa + ", pendingUpdateViewFromSyncData: " + this.f87589x, null);
        if (state == ka.f383151f && this.f87589x) {
            this.f87589x = false;
            this.f87585t = null;
            ((e4) ((j9) n0.c(j9.class))).ga(null);
            v();
        }
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public void g() {
        setRecentContainer((RelativeLayout) findViewById(R.id.a7_));
        setRecentDescTextView((TextView) findViewById(R.id.a7d));
        setPlayButton((WeImageView) findViewById(R.id.a79));
        setLoadingButton((ProgressBar) findViewById(R.id.a78));
        WeImageView playButton = getPlayButton();
        if (playButton != null) {
            playButton.setOnClickListener(new di1.t(this));
        }
        super.g();
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public int getLayoutId() {
        return R.layout.dp5;
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public int getRecentPlayControlType() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public boolean h() {
        return t();
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public void i(boolean z16) {
        if (z16) {
            ((b6) ((g9) n0.c(g9.class))).ga(1117, this.f87586u);
        } else {
            ((b6) ((g9) n0.c(g9.class))).ga(1118, this.f87586u);
        }
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public void j(boolean z16) {
        boolean z17 = false;
        if (this.f87588w) {
            if (((k8) ((i9) n0.c(i9.class))).cb()) {
                n(ka.f383154i);
                v.J(null, z.f211695d);
                i(false);
            } else if (((k8) ((i9) n0.c(i9.class))).Sa()) {
                n(ka.f383152g);
                v.J(null, a0.f211620d);
                i(true);
            }
            z17 = true;
        }
        m2.j("MicroMsg.AudioPanelTaskBarViewRecommendMusicList", "onTogglePlay handled: " + z17, null);
        if (z17) {
            return;
        }
        if (((k8) ((i9) n0.c(i9.class))).Ra()) {
            n(ka.f383153h);
            if (z16) {
                ((b6) ((g9) n0.c(g9.class))).ga(1117, this.f87586u);
            }
        } else {
            n(ka.f383152g);
        }
        m mVarC = n0.c(i9.class);
        o.f(mVarC, "getService(...)");
        kb0 kb0Var = this.f87585t;
        jx jxVar = this.f87586u;
        vc0 vc0Var = vc0.TingScene_UnDefined;
        i9.f6((i9) mVarC, kb0Var, null, jxVar, null, new e(null, 0, 5, false, null, null, 0, 0, false, false, null, Integer.valueOf(getRecentPlayControlType()), null, null, null, null, false, false, null, null, false, null, false, 8386555, null), 10, null);
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public void m(boolean z16) {
        if (z16) {
            WeImageView playButton = getPlayButton();
            if (playButton != null) {
                playButton.s(R.raw.icons_filled_pause, R.color.BW_100_Alpha_0_8);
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
            playButton3.s(R.raw.icons_filled_specialplay, R.color.BW_100_Alpha_0_8);
        }
        WeImageView playButton4 = getPlayButton();
        if (playButton4 == null) {
            return;
        }
        playButton4.setContentDescription(getContext().getResources().getString(R.string.xf));
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView, di1.n1
    public void release() {
        m2.j("MicroMsg.AudioPanelTaskBarViewRecommendMusicList", "releaseAudioPanelTaskBarController " + hashCode(), null);
        super.release();
    }

    public final boolean t() {
        return (this.f87587v == null || this.f87586u == null) ? false : true;
    }

    public final void u(di1.o oVar) {
        m2.j("MicroMsg.AudioPanelTaskBarViewRecommendMusicList", "updateRecommendData scene: " + oVar, null);
        ((e4) ((j9) n0.c(j9.class))).ma(oVar.toString());
    }

    public final void v() {
        v.V(new b0(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPanelTaskBarViewRecommendMusicList(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        v.J(null, new s(this));
        View viewFindViewById = findViewById(R.id.a7f);
        o.f(viewFindViewById, "findViewById(...)");
        this.f87581p = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.a7g);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f87582q = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.a7j);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f87583r = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.a7h);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f87584s = (TextView) viewFindViewById4;
        RelativeLayout relativeLayout = this.f87581p;
        if (relativeLayout == null) {
            o.o("recommendContainer");
            throw null;
        }
        relativeLayout.setOnClickListener(new p(this));
        this.f87590y = new q(this);
        Object context2 = getContext();
        if (context2 != null) {
            f9 f9Var = (f9) n0.c(f9.class);
            k0 k0Var = this.f87590y;
            o.d(k0Var);
            a4 a4Var = (a4) f9Var;
            a4Var.getClass();
            j0 j0Var = a4Var.f325916f;
            j0Var.observe((androidx.lifecycle.y) context2, k0Var);
            q20 q20Var = (q20) j0Var.getValue();
            if (q20Var != null) {
                ((q) k0Var).onChanged(q20Var);
            }
        }
        lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
        RelativeLayout relativeLayout2 = this.f87581p;
        if (relativeLayout2 == null) {
            o.o("recommendContainer");
            throw null;
        }
        ((kq1.a) vVar).pe(relativeLayout2, "tyt_mid_ctrl_list_body");
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).pe(getPlayButton(), "tyt_mid_ctrl_list_play");
        TextView textView = this.f87583r;
        if (textView == null) {
            o.o("recommendTitle");
            throw null;
        }
        oj.n0(textView.getPaint());
        TextView textView2 = this.f87584s;
        if (textView2 == null) {
            o.o("recommendDesc");
            throw null;
        }
        oj.n0(textView2.getPaint());
        TextView textView3 = (TextView) findViewById(R.id.a7b);
        oj.n0(textView3 != null ? textView3.getPaint() : null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        u(di1.o.f211667d);
        v();
    }
}
