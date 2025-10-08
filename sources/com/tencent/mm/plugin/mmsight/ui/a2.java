package com.tencent.mm.plugin.mmsight.ui;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.ViewGroup;
import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.segment.RecyclerThumbSeekBar;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import java.util.Iterator;
import java.util.Stack;
import vj.n9;
import vj.p9;
import vj.q9;

/* loaded from: classes13.dex */
public class a2 {
    public static final Object D = new Object();
    public static int E;
    public String A;

    /* renamed from: a */
    public RecyclerThumbSeekBar f140468a;

    /* renamed from: f */
    public String f140473f;

    /* renamed from: g */
    public e4 f140474g;

    /* renamed from: h */
    public VideoPlayerTextureView f140475h;

    /* renamed from: i */
    public ViewGroup f140476i;

    /* renamed from: j */
    public MMActivity f140477j;

    /* renamed from: k */
    public q9 f140478k;

    /* renamed from: l */
    public vj.s f140479l;

    /* renamed from: m */
    public t63.b f140480m;

    /* renamed from: n */
    public om0.n f140481n;

    /* renamed from: o */
    public com.tencent.mm.ui.widget.dialog.r3 f140482o;

    /* renamed from: p */
    public z1 f140483p;

    /* renamed from: q */
    public VideoSeekBarEditorView f140484q;

    /* renamed from: s */
    public VideoTransPara f140486s;

    /* renamed from: y */
    public int f140492y;

    /* renamed from: z */
    public y63.b f140493z;

    /* renamed from: b */
    public boolean f140469b = false;

    /* renamed from: c */
    public int f140470c = -1;

    /* renamed from: d */
    public int f140471d = -1;

    /* renamed from: e */
    public int f140472e = -1;

    /* renamed from: r */
    public boolean f140485r = false;

    /* renamed from: t */
    public boolean f140487t = false;

    /* renamed from: u */
    public boolean f140488u = false;

    /* renamed from: v */
    public boolean f140489v = false;

    /* renamed from: w */
    public String f140490w = null;

    /* renamed from: x */
    public int f140491x = -1;
    public boolean B = false;
    public boolean C = true;

    public static void a(a2 a2Var, boolean z16) {
        int width = a2Var.f140475h.getWidth();
        int height = a2Var.f140475h.getHeight();
        int iB = is4.a.b(a2Var.f140477j, 20) + (a2Var.f140484q.getHeight() <= 0 ? is4.a.b(a2Var.f140477j, 95) : a2Var.f140484q.getHeight()) + is4.a.b(a2Var.f140477j, 12);
        if (nk.f(a2Var.f140477j)) {
            iB += nk.c(a2Var.f140477j);
        }
        int iB2 = height - iB;
        if (a2Var.f140475h.getBottom() + iB < s63.d.f(a2Var.f140477j).y) {
            iB2 = (int) ((width - (is4.a.b(a2Var.f140477j, 32) * 2)) / (width / height));
        }
        float f16 = iB2;
        float f17 = ((int) ((r0 / r1) * f16)) / width;
        float f18 = f16 / height;
        if (z16) {
            float f19 = -(iB / 2.0f);
            a2Var.f140475h.animate().scaleX(f17).scaleY(f18).translationY(f19).setDuration(300L).setListener(new b1(a2Var));
            a2Var.f140479l.animate().scaleX(f17).scaleY(f18).translationY(f19).setDuration(300L);
        } else {
            a2Var.f140475h.setScaleX(f17);
            a2Var.f140475h.setScaleY(f18);
            float f26 = -(iB / 2.0f);
            a2Var.f140475h.setTranslationY(f26);
            a2Var.f140479l.setScaleX(f17);
            a2Var.f140479l.setScaleY(f18);
            a2Var.f140479l.setTranslationY(f26);
        }
        a2Var.f140479l.setAutoShowFooterAndBar(false);
        a2Var.f140479l.setFooterVisible(false);
        a2Var.f140479l.setActionBarVisible(false);
        if (!a2Var.f140469b) {
            a2Var.f140468a.setOnPreparedListener(new v1(a2Var));
            a2Var.f140468a.setThumbBarSeekListener(new w1(a2Var));
            a2Var.f140468a.f(a2Var.f140473f);
            a2Var.f140475h.setLoop(true);
            a2Var.f140475h.setVideoCallback(new x1(a2Var));
            a2Var.f140469b = true;
        }
        a2Var.f140484q.setVisibility(0);
        a2Var.f140484q.bringToFront();
        a2Var.f140489v = true;
    }

    public static void b(a2 a2Var, Bitmap bitmap) {
        if (a2Var.C) {
            ot4.d.b(new l1(a2Var, bitmap), "MMSightVideoEditor_remux");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightVideoEditor", "not need remux video!", null);
            x3.h(new m1(a2Var));
        }
    }

    public final void c() {
        this.f140475h.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(300L);
        this.f140484q.animate().alpha(0.0f).setDuration(100L).setListener(new c1(this));
        this.f140479l.setFooterVisible(true);
        this.f140479l.setAutoShowFooterAndBar(true);
        this.f140479l.setActionBarVisible(true);
        this.f140479l.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(300L);
        this.f140489v = false;
    }

    public void d(MMActivity mMActivity, int i16, String str, VideoSeekBarEditorView videoSeekBarEditorView, VideoPlayerTextureView videoPlayerTextureView, ViewGroup viewGroup, VideoTransPara videoTransPara, boolean z16) {
        this.f140486s = videoTransPara;
        if (videoTransPara == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSightVideoEditor", "video trans para is null!!!", null);
            VideoTransPara videoTransPara2 = new VideoTransPara();
            this.f140486s = videoTransPara2;
            videoTransPara2.f66757h = 10000;
        } else if (videoTransPara.f66757h <= 0) {
            videoTransPara.f66757h = 10000;
        }
        this.f140492y = i16;
        this.f140473f = str;
        this.f140484q = videoSeekBarEditorView;
        this.f140475h = videoPlayerTextureView;
        this.f140476i = viewGroup;
        this.f140477j = mMActivity;
        this.f140488u = z16;
        this.f140493z = new y63.b(i16);
        RecyclerThumbSeekBar recyclerThumbSeekBar = videoSeekBarEditorView.f140462d;
        this.f140468a = recyclerThumbSeekBar;
        recyclerThumbSeekBar.setVideoTransPara(this.f140486s);
        ((k70.e) ((l70.e) bv4.n0.c(l70.e.class))).getClass();
        yi.l lVar = new yi.l();
        this.f140478k = lVar;
        n9 n9Var = new n9();
        n9Var.f383233b = false;
        n9Var.f383234c = true;
        n9Var.f383232a = p9.VIDEO;
        n9Var.f383237f = new Rect(this.f140475h.getLeft(), this.f140475h.getTop(), this.f140475h.getRight(), this.f140475h.getBottom());
        lVar.d(n9Var);
        vj.s sVarC = this.f140478k.c(this.f140476i.getContext());
        this.f140479l = sVarC;
        sVarC.setActionBarCallback(new n1(this));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        if (nk.f(this.f140477j)) {
            marginLayoutParams.height = s63.d.j().y - Math.max(nk.c(this.f140477j), nk.g(this.f140477j));
        }
        this.f140476i.addView(this.f140479l, marginLayoutParams);
        this.f140479l.setSelectedFeatureListener(new o1(this));
        this.f140484q.setCancelButtonClickListener(new r1(this));
        this.f140484q.setFinishButtonClickListener(new s1(this));
        if (this.f140488u) {
            this.f140484q.setVisibility(0);
            this.f140484q.bringToFront();
            this.f140484q.post(new t1(this));
        }
    }

    public void e() {
        try {
            e4 e4Var = this.f140474g;
            if (e4Var != null) {
                e4Var.d();
                this.f140474g = null;
            }
            RecyclerThumbSeekBar recyclerThumbSeekBar = this.f140468a;
            if (recyclerThumbSeekBar != null) {
                recyclerThumbSeekBar.g();
            }
            q9 q9Var = this.f140478k;
            if (q9Var != null) {
                q9Var.f();
            }
            ViewGroup viewGroup = this.f140476i;
            if (viewGroup != null) {
                viewGroup.removeView(this.f140479l);
            }
            VideoSeekBarEditorView videoSeekBarEditorView = this.f140484q;
            if (videoSeekBarEditorView != null) {
                videoSeekBarEditorView.b();
            }
            this.f140469b = false;
            w63.x.f389385d.c();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMSightVideoEditor", e16, "release error: %s", e16.getMessage());
        }
    }

    public void f(boolean z16, String str) {
        Stack stackE;
        try {
            this.f140493z.f432386b = z16;
            q9 q9Var = this.f140478k;
            if (q9Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSightVideoEditor", "[report] null == photoEditor", null);
                return;
            }
            fs4.n nVar = (fs4.n) q9Var.b();
            this.f140493z.f432389e = nVar.b();
            this.f140493z.f432390f = nVar.e();
            this.f140493z.f432393i = nVar.a();
            this.f140493z.f432392h = nVar.f();
            this.f140493z.f432394j = nVar.d();
            y63.b bVar = this.f140493z;
            ul.g gVar = (ul.g) ArtistCacheManager.a().c(gk.a.EMOJI_AND_TEXT);
            int i16 = 0;
            if (gVar != null && (stackE = gVar.e(true)) != null) {
                Iterator it = stackE.iterator();
                int i17 = 0;
                while (it.hasNext()) {
                    gf0.f fVar = (gf0.f) it.next();
                    if (fVar instanceof gf0.p) {
                        gf0.p pVar = (gf0.p) fVar;
                        int[] iArr = x65.c.D;
                        int i18 = 0;
                        while (true) {
                            if (i18 >= 8) {
                                break;
                            }
                            if (pVar.A == iArr[i18]) {
                                i17 |= 1 << i18;
                                break;
                            }
                            i18++;
                        }
                    }
                }
                i16 = i17;
            }
            bVar.f432395k = i16;
            y63.c.b(this.f140493z, str);
        } catch (Exception unused) {
        }
    }
}
