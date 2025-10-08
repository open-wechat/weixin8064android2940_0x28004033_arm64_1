package com.tencent.mm.plugin.luckymoney.story;

import android.content.Context;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes4.dex */
public class EnvelopeStoryVideoManager implements androidx.lifecycle.x {

    /* renamed from: o */
    public static final Set f137112o = new HashSet();

    /* renamed from: d */
    public MMActivity f137113d;

    /* renamed from: e */
    public int f137114e = -1;

    /* renamed from: f */
    public boolean f137115f = false;

    /* renamed from: g */
    public boolean f137116g = false;

    /* renamed from: h */
    public final eo.e f137117h = new eo.e(a3.f181960a);

    /* renamed from: i */
    public boolean f137118i = false;

    /* renamed from: m */
    public final Map f137119m = new HashMap();

    /* renamed from: n */
    public a1 f137120n;

    public static String a(String str) {
        return EnvelopeStoryVideoView.N1 + "MMVideo_" + str.hashCode() + ".mp4";
    }

    public static r4 b() {
        return r4.H(a3.f181961b + "_luckymoney_story_video");
    }

    public static boolean c(int i16, String str) {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_lucky_money_envelope_load_local_video_res_config, true);
        boolean z16 = i16 > 0 && !x8.K0(str) && w6.k(str) && zNa;
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "[hasLuckyMoneyEnvelopeLocalVideoRes] openConfig \uff1a%s , subTypeID: %s, hasLocalRes: %s", Boolean.valueOf(zNa), Integer.valueOf(i16), Boolean.valueOf(z16));
        return z16;
    }

    public static void g(String str, String str2, String str3, String str4, boolean z16, dm.j jVar, dm.m mVar) {
        boolean z17;
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "trigger download video: %s, %s, %s", str, str2, str3);
        if (z16) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_close_redenv_story_video_preload_config, 1) == 0) {
                m2.j("MicroMsg.EnvelopeStoryVideoManager", "can not preload video", null);
                z17 = false;
            } else {
                z17 = true;
            }
            if (!z17) {
                return;
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        dm.n nVar = new dm.n();
        nVar.f214947d = "task_EnvelopeStoryVideoManager";
        nVar.field_mediaId = str;
        nVar.field_fileId = str;
        nVar.D1 = str3;
        int i16 = z16 ? 2 : 1;
        nVar.f214980y1 = i16;
        nVar.field_preloadRatio = 20;
        nVar.X = new u0(str3, jElapsedRealtime);
        if (jVar != null) {
            nVar.f214949f = jVar;
        } else {
            nVar.f214949f = new k0(str2);
        }
        nVar.W = 3;
        nVar.field_fullpath = str2;
        nVar.field_filemd5 = str4;
        nVar.G = true;
        nVar.T1 = mVar;
        nVar.field_fileType = 4;
        nVar.field_requestVideoFormat = 1;
        nVar.V = i16;
        Set set = f137112o;
        if (z16) {
            if (((HashSet) set).contains(str)) {
                m2.s("MicroMsg.EnvelopeStoryVideoManager", "contains preload task: %s", str);
                return;
            } else {
                ((HashSet) set).add(str);
                ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(nVar);
                return;
            }
        }
        if (((HashSet) set).contains(str)) {
            m2.j("MicroMsg.EnvelopeStoryVideoManager", "need cancel preload task", null);
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(str);
        }
        ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
        aw0.m2.ga().e(nVar);
    }

    public void d(int i16) {
        b1 b1Var = (b1) ((HashMap) this.f137119m).get(Integer.valueOf(i16));
        if (b1Var != null) {
            j(b1Var);
            i(b1Var);
        }
    }

    public final void e(b1 b1Var) {
        if (!b1Var.f137135d) {
            boolean zK = w6.k(a(b1Var.f137134c));
            boolean z16 = false;
            boolean z17 = b().getInt(b1Var.f137132a, 0) == 1;
            m2.j("MicroMsg.EnvelopeStoryVideoManager", "can play local: %s, %s", Boolean.valueOf(zK), Boolean.valueOf(z17));
            if (zK && z17) {
                b1Var.f137140i = 1;
                z16 = true;
            } else {
                if (zK) {
                    b1Var.f137140i = 3;
                } else {
                    b1Var.f137140i = 2;
                }
                b().putInt(b1Var.f137132a, 0);
            }
            if (z16) {
                b1Var.f137144m.setLocal(true);
            }
        }
        b1Var.f137146o.bringToFront();
        b1Var.f137144m.start();
        b1Var.f137141j = 0L;
        b1Var.f137142k = 0L;
        b1Var.f137143l.set(1);
        if (!this.f137118i) {
            this.f137117h.b();
            this.f137118i = true;
        }
        b1Var.f137136e = true;
        g1.f137174d++;
        ((HashSet) g1.f137173c).add(b1Var.f137134c);
    }

    public void f() {
        Map map = this.f137119m;
        Integer numValueOf = Integer.valueOf(((HashMap) map).size());
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "release video view: %s, %s", numValueOf, new c4());
        if (this.f137118i) {
            this.f137117h.a();
            this.f137118i = false;
        }
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            b1 b1Var = (b1) entry.getValue();
            if (b1Var.f137138g > 0) {
                b1Var.f137139h = (int) (b1Var.f137139h + ((SystemClock.elapsedRealtime() / 1000) - b1Var.f137138g));
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19228, b1Var.f137134c, Integer.valueOf(b1Var.f137144m.getVideoDurationSec()), 1, Integer.valueOf(b1Var.f137140i), Integer.valueOf(b1Var.f137144m.getRealPlayDurationSec()), Integer.valueOf(b1Var.f137139h), 0, 0);
            if (((b1) entry.getValue()).f137144m.getParent() != null) {
                ((ViewGroup) ((b1) entry.getValue()).f137144m.getParent()).removeView(((b1) entry.getValue()).f137144m);
                b1Var.f137144m.stop();
            }
        }
        ((HashMap) map).clear();
        this.f137114e = -1;
    }

    public void h(Context context, FrameLayout frameLayout, ImageView imageView, ProgressBar progressBar, String str, String str2, int i16, int i17, int i18, boolean z16, boolean z17, boolean z18) {
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "update position: %s, %s, %s, %s", Integer.valueOf(this.f137114e), Integer.valueOf(i18), Boolean.valueOf(z18), str);
        Map map = this.f137119m;
        b1 b1Var = (b1) ((HashMap) map).get(Integer.valueOf(i18));
        if (b1Var != null) {
            b1Var.f137137f = z18;
            j(b1Var);
            i(b1Var);
        }
        int i19 = this.f137114e;
        if (i18 == i19) {
            m2.s("MicroMsg.EnvelopeStoryVideoManager", "skip same position", null);
            return;
        }
        b1 b1Var2 = (b1) ((HashMap) map).get(Integer.valueOf(i19));
        if (b1Var2 != null) {
            m2.j("MicroMsg.EnvelopeStoryVideoManager", "pause previous video", null);
            if (b1Var2.f137136e) {
                b1Var2.f137142k = b1Var2.f137144m.getCurrPosSec();
                b1Var2.f137144m.e();
            }
        }
        this.f137114e = i18;
        if (z16) {
            m2.j("MicroMsg.EnvelopeStoryVideoManager", "preapre video view: %s", Boolean.valueOf(z17));
            HashMap map2 = (HashMap) map;
            b1 b1Var3 = (b1) map2.get(Integer.valueOf(i18));
            if (b1Var3 != null && b1Var3.f137144m != null) {
                b1Var3.f137137f = z18;
                j(b1Var3);
                i(b1Var3);
                x3.i(new n0(this, b1Var3), 200L);
                return;
            }
            b1 b1Var4 = new b1();
            EnvelopeStoryVideoView envelopeStoryVideoView = new EnvelopeStoryVideoView(context);
            b1Var4.f137144m = envelopeStoryVideoView;
            envelopeStoryVideoView.setContentDescription(context.getString(R.string.gjy));
            b1Var4.f137134c = str;
            b1Var4.f137133b = UUID.randomUUID().toString();
            b1Var4.f137146o = imageView;
            b1Var4.f137150s = progressBar;
            b1Var4.f137135d = z17;
            b1Var4.f137137f = z18;
            b1Var4.f137145n = (ViewGroup) frameLayout.findViewById(R.id.j7j);
            b1Var4.f137147p = (ImageView) frameLayout.findViewById(R.id.j7k);
            b1Var4.f137148q = (ImageView) frameLayout.findViewById(R.id.j0d);
            b1Var4.f137149r = (ViewGroup) frameLayout.findViewById(R.id.j0b);
            b1Var4.f137151t = frameLayout;
            b1Var4.f137144m.setIsShowBasicControls(false);
            EnvelopeStoryVideoView envelopeStoryVideoView2 = b1Var4.f137144m;
            envelopeStoryVideoView2.L1 = new o0(this, b1Var4);
            envelopeStoryVideoView2.setIMMVideoViewCallback(new q0(this, b1Var4, i18));
            b1Var4.f137147p.setOnClickListener(new r0(this, b1Var4));
            b1Var4.f137145n.setOnClickListener(new s0(this, b1Var4));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i16, i17);
            layoutParams.gravity = 17;
            frameLayout.addView(b1Var4.f137144m, 0, layoutParams);
            map2.put(Integer.valueOf(i18), b1Var4);
            x3.h(new m0(this, b1Var4));
            b1Var4.f137144m.setSessionId(b1Var4.f137133b);
            b1Var4.f137144m.setIOnlineVideoProxy(new z0(b1Var4, this));
            b1Var4.f137144m.setLocalPreDownloadVideo(b1Var4.f137135d);
            b1Var4.f137144m.i(false, b1Var4.f137134c, 0);
            b1Var4.f137132a = b1Var4.f137144m.getMediaId();
            j(b1Var4);
            i(b1Var4);
            e(b1Var4);
        }
    }

    public final void i(b1 b1Var) {
        boolean z16 = b1Var.f137144m.I1;
        if (z16) {
            b1Var.f137148q.setImageResource(R.raw.lucky_money_mute_icon);
        } else {
            b1Var.f137148q.setImageResource(R.raw.lucky_money_unmute_icon);
        }
        b1Var.f137151t.setTag(R.id.ozk, Boolean.valueOf(z16));
    }

    public final void j(b1 b1Var) {
        if (b1Var.f137137f || !this.f137116g) {
            b1Var.f137148q.setVisibility(4);
            b1Var.f137144m.setMute(true);
        } else {
            b1Var.f137148q.setVisibility(0);
            b1Var.f137144m.setMute(this.f137115f);
        }
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
    public void onUIDestroy() {
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
    public void onUIPause() {
        if (this.f137118i) {
            this.f137117h.a();
            this.f137118i = false;
        }
        b1 b1Var = (b1) ((HashMap) this.f137119m).get(Integer.valueOf(this.f137114e));
        if (b1Var != null) {
            b1Var.f137144m.e();
        }
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
    public void onUIResume() {
        b1 b1Var = (b1) ((HashMap) this.f137119m).get(Integer.valueOf(this.f137114e));
        if (b1Var != null) {
            b1Var.f137144m.g();
            if (b1Var.f137144m.isPlaying()) {
                this.f137117h.b();
                this.f137118i = true;
            }
        }
    }
}
