package x94;

import android.view.ViewGroup;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryVideoPlayTextureView;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ea6;
import wq4.ma6;

/* loaded from: classes14.dex */
public class l1 {

    /* renamed from: b */
    public c1 f421712b;

    /* renamed from: c */
    public g f421713c;

    /* renamed from: d */
    public ma6 f421714d;

    /* renamed from: e */
    public boolean f421715e;

    /* renamed from: f */
    public boolean f421716f;

    /* renamed from: g */
    public ho4.j0 f421717g;

    /* renamed from: j */
    public b f421720j;

    /* renamed from: k */
    public boolean f421721k;

    /* renamed from: a */
    public int f421711a = 0;

    /* renamed from: h */
    public boolean f421718h = false;

    /* renamed from: i */
    public final ho4.f f421719i = new d1(this);

    public static dm.n a(l1 l1Var, String str, String str2, String str3, i1 i1Var) {
        l1Var.getClass();
        dm.n nVar = new dm.n();
        nVar.f214947d = "task_TopStoryVideoViewMgr";
        nVar.field_mediaId = str;
        nVar.D1 = str2;
        nVar.f214980y1 = 1;
        nVar.W = 3;
        nVar.Z = 4;
        nVar.field_fullpath = str3;
        nVar.T1 = i1Var;
        return nVar;
    }

    public void b(g gVar, com.tencent.mm.pluginsdk.ui.k1 k1Var) {
        if (gVar == this.f421713c || this.f421720j == null) {
            return;
        }
        if (this.f421712b == null) {
            c1 c1Var = new c1(this.f421720j.B(), this.f421720j);
            c1Var.setRootPath(this.f421720j.B4());
            c1Var.setIOnlineVideoProxy(new j1(this, null));
            c1Var.setReporter(new k1(this, null));
            this.f421712b = c1Var;
        }
        if (this.f421712b.getParent() != null) {
            ((ViewGroup) this.f421712b.getParent()).removeView(this.f421712b);
        }
        gVar.getVideoViewParent().addView(this.f421712b);
        this.f421712b.setVideoFooterView(gVar.getControlBar());
        this.f421712b.setScaleType(k1Var);
        this.f421712b.setIMMVideoViewCallback(gVar.getVideoViewCallback());
        j();
        this.f421713c = gVar;
    }

    public int c() {
        c1 c1Var = this.f421712b;
        if (c1Var != null) {
            return c1Var.getCurrPosMs();
        }
        return 0;
    }

    public boolean d() {
        c1 c1Var = this.f421712b;
        if (c1Var != null) {
            return c1Var.isPlaying();
        }
        return false;
    }

    public void e(int i16, int i17) {
        if (i16 == 0) {
            if (this.f421715e && this.f421721k) {
                this.f421721k = false;
                k();
                return;
            }
            return;
        }
        if (i17 == 0 && this.f421715e && d()) {
            this.f421721k = true;
            h();
        }
    }

    public void f() {
        int i16 = this.f421711a - 1;
        this.f421711a = i16;
        m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "onUIDestroy %d", Integer.valueOf(i16));
        if (this.f421711a <= 0) {
            if (this.f421712b != null) {
                m();
                this.f421712b.c();
            }
            this.f421720j = null;
        }
    }

    public void g(String str) {
        j94.d dVar = this.f421720j.q4().f421618f;
        if (dVar != null) {
            dVar.f278704e = 1L;
        }
        c1 c1Var = this.f421712b;
        if (c1Var != null && c1Var.getSessionId().equals(str)) {
            if (this.f421714d != null) {
                ((o94.p) bv4.n0.c(o94.p.class)).f317442f.remove(this.f421714d.f404806h);
            }
            m();
        }
        oh4.a.a(26);
    }

    public void h() {
        if (this.f421712b != null) {
            m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "abandonAudioFocus: ", null);
            if (this.f421717g != null) {
                ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(this.f421717g);
            }
            this.f421717g = null;
            this.f421712b.setKeepScreenOn(false);
            this.f421712b.pause();
            this.f421716f = true;
        }
    }

    public void i(b bVar, ma6 ma6Var, String str, int i16) {
        ea6 ea6Var = ma6Var.Y;
        if (ea6Var != null) {
            ea6Var.f398081o = false;
        }
        m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "replay video %s %s %s", ma6Var.f404806h, ma6Var.f404802d, str);
        bVar.q4().g(bVar.v0());
        bVar.q4().c();
        bVar.q4().f(ma6Var, i16, str);
        this.f421712b.setKeepScreenOn(true);
        ((TopStoryVideoPlayTextureView) this.f421712b.f179449q).setAlpha(1.0f);
        c1 c1Var = this.f421712b;
        c1Var.I1 = str;
        c1Var.start();
        this.f421714d = ma6Var;
        this.f421715e = true;
        this.f421716f = false;
        ((o94.p) bv4.n0.c(o94.p.class)).f317442f.put(ma6Var.f404806h, 0);
    }

    public void j() {
        m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "requestAudioFocus: ", null);
        if (this.f421717g != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(this.f421717g);
        }
        ho4.j0 j0VarIg = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.d0.f263790c, this.f421719i);
        this.f421717g = j0VarIg;
        if (((io4.e) j0VarIg).f271784c) {
            return;
        }
        m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "requestAudioFocus: not gain focus", null);
        l(false);
    }

    public void k() {
        if (this.f421712b != null) {
            j();
            this.f421712b.setKeepScreenOn(true);
            this.f421712b.play();
            this.f421716f = false;
        }
    }

    public void l(boolean z16) {
        c1 c1Var = this.f421712b;
        if (c1Var != null) {
            c1Var.setMute(z16);
        }
    }

    public void m() {
        if (this.f421712b != null) {
            m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "stop play", null);
            m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "abandonAudioFocus: ", null);
            if (this.f421717g != null) {
                ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(this.f421717g);
            }
            this.f421717g = null;
            ((TopStoryVideoPlayTextureView) this.f421712b.f179449q).setAlpha(0.0f);
            this.f421712b.setKeepScreenOn(false);
            this.f421712b.stop();
            this.f421714d = null;
            this.f421715e = false;
            this.f421716f = false;
            b bVar = this.f421720j;
            if (bVar != null) {
                bVar.q4().g(this.f421720j.v0());
                this.f421720j.q4().c();
            }
            g gVar = this.f421713c;
            if (gVar != null) {
                gVar.q();
            }
        }
    }
}
