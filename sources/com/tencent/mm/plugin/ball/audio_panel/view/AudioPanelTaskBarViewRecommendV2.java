package com.tencent.mm.plugin.ball.audio_panel.view;

import ah0.v;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import di1.c0;
import di1.d0;
import di1.h0;
import di1.i0;
import di1.j0;
import di1.m0;
import f74.b6;
import gf5.tc0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pa0.n3;
import vj.g9;
import vj.y8;
import wq4.y54;
import y84.a;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u00a2\u0006\u0004\b\t\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewRecommendV2;", "Lcom/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarBaseView;", "", "getLayoutId", "getRecentPlayControlType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "di1/c0", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class AudioPanelTaskBarViewRecommendV2 extends AudioPanelTaskBarBaseView {
    public static final /* synthetic */ int B = 0;
    public final d0 A;

    /* renamed from: p, reason: collision with root package name */
    public RelativeLayout f87591p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f87592q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f87593r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f87594s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f87595t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f87596u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f87597v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f87598w;

    /* renamed from: x, reason: collision with root package name */
    public y54 f87599x;

    /* renamed from: y, reason: collision with root package name */
    public String f87600y;

    /* renamed from: z, reason: collision with root package name */
    public final j0 f87601z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioPanelTaskBarViewRecommendV2(Context context) {
        this(context, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView, di1.n1
    public void a() {
        o();
        v.V(new m0(this));
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView, di1.n1
    public void b() {
        ((b6) ((g9) n0.c(g9.class))).fa(tc0.TingReportAction_PageDisappear, this.f87599x, this.f87600y);
        if (this.f87598w) {
            this.f87598w = false;
            r();
            v.V(new m0(this));
        }
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView, di1.n1
    public void c() {
        super.c();
        ((b6) ((g9) n0.c(g9.class))).fa(tc0.TingReportAction_PageAppear, this.f87599x, this.f87600y);
        p(c0.f211627f);
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public void g() {
        setRecentContainer((RelativeLayout) findViewById(R.id.a7_));
        setRecentDescTextView((TextView) findViewById(R.id.a7d));
        setPlayButton((WeImageView) findViewById(R.id.a79));
        setLoadingButton((ProgressBar) findViewById(R.id.a78));
        WeImageView playButton = getPlayButton();
        if (playButton != null) {
            playButton.setOnClickListener(new i0(this));
        }
        super.g();
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public int getLayoutId() {
        return R.layout.bnq;
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public int getRecentPlayControlType() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView
    public void i(boolean z16) {
        if (z16) {
            ((b6) ((g9) n0.c(g9.class))).ya(tc0.TingReportAction_TrianglePlay, this.f87599x, this.f87600y);
        } else {
            ((b6) ((g9) n0.c(g9.class))).ya(tc0.TingReportAction_DoubleBarPause, this.f87599x, this.f87600y);
        }
    }

    public final void p(c0 c0Var) {
        if (this.f87596u) {
            m2.j("MicroMsg.AudioPanelTaskBarViewRecommendV2", "checkListenSync scene: " + c0Var, null);
            ((n3) ((y8) n0.c(y8.class))).aa(null, null);
        }
    }

    public final void q() {
        RelativeLayout relativeLayout = this.f87591p;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(relativeLayout.getContext().getResources().getColor(R.color.f35530ec));
        } else {
            o.o("recommendContainer");
            throw null;
        }
    }

    public final void r() {
        if (this.f87596u) {
            n3 n3Var = (n3) ((y8) n0.c(y8.class));
            y54 y54Var = n3Var.f326033e;
            if (y54Var == null) {
                byte[] bArrB = a.f432916a.b("ting_listen_sync_item");
                if (bArrB != null) {
                    y54 y54Var2 = new y54();
                    y54Var2.parseFrom(bArrB);
                    n3Var.f326033e = y54Var2;
                }
                y54Var = n3Var.f326033e;
            }
            this.f87599x = y54Var;
            n3 n3Var2 = (n3) ((y8) n0.c(y8.class));
            String strE = n3Var2.f326034f;
            if (strE == null) {
                strE = a.f432916a.e("ting_listen_sync_session_buffer", null);
                n3Var2.f326034f = strE;
            }
            this.f87600y = strE;
        }
    }

    @Override // com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView, di1.n1
    public void release() {
        m2.j("MicroMsg.AudioPanelTaskBarViewRecommendV2", "releaseAudioPanelTaskBarController " + hashCode(), null);
        super.release();
        this.f87596u = false;
        y8 y8Var = (y8) n0.c(y8.class);
        j0 callback = this.f87601z;
        n3 n3Var = (n3) y8Var;
        n3Var.getClass();
        o.g(callback, "callback");
        synchronized (n3Var.f326032d) {
            n3Var.f326032d.remove(callback);
        }
        this.A.dead();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioPanelTaskBarViewRecommendV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPanelTaskBarViewRecommendV2(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        j0 j0Var = new j0(this);
        this.f87601z = j0Var;
        d0 d0Var = new d0(this);
        this.A = d0Var;
        View viewFindViewById = findViewById(R.id.a7f);
        o.f(viewFindViewById, "findViewById(...)");
        this.f87591p = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.a7g);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f87592q = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.a7j);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f87594s = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.a7h);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f87595t = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.a7l);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f87593r = (ImageView) viewFindViewById5;
        RelativeLayout relativeLayout = this.f87591p;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new h0(this));
            TextView textView = this.f87594s;
            if (textView != null) {
                oj.n0(textView.getPaint());
                TextView textView2 = this.f87595t;
                if (textView2 != null) {
                    oj.n0(textView2.getPaint());
                    TextView textView3 = (TextView) findViewById(R.id.a7b);
                    oj.n0(textView3 != null ? textView3.getPaint() : null);
                    String str = z.f182616a;
                    n3 n3Var = (n3) ((y8) n0.c(y8.class));
                    n3Var.getClass();
                    synchronized (n3Var.f326032d) {
                        n3Var.f326032d.add(j0Var);
                    }
                    d0Var.alive();
                    this.f87596u = true;
                    r();
                    p(c0.f211625d);
                    return;
                }
                o.o("recommendDesc");
                throw null;
            }
            o.o("recommendTitle");
            throw null;
        }
        o.o("recommendContainer");
        throw null;
    }
}
