package uf2;

import ah0.v;
import android.content.Context;
import android.net.Uri;
import c8.h0;
import c8.k;
import c8.l0;
import c8.y;
import c8.z;
import com.tencent.mm.feature.performance.p4;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import g9.n;
import h9.p;
import h9.r;
import h9.t;
import j9.d0;
import java.io.File;
import kotlin.jvm.internal.o;
import oh5.i;
import rj.w;
import t8.a0;
import t8.q0;
import wq4.bb2;

/* loaded from: classes15.dex */
public final class d implements z, h {

    /* renamed from: g */
    public static final oh5.g f372624g;

    /* renamed from: d */
    public final Context f372625d;

    /* renamed from: e */
    public final bb2 f372626e;

    /* renamed from: f */
    public h0 f372627f;

    static {
        new b(null);
        f372624g = oh5.h.b(i.f319903d, a.f372622d);
    }

    public d(Context context, bb2 musicInfo) {
        o.g(context, "context");
        o.g(musicInfo, "musicInfo");
        this.f372625d = context;
        this.f372626e = musicInfo;
        c();
    }

    @Override // uf2.h
    public long a() {
        h0 h0Var = this.f372627f;
        if (h0Var != null) {
            return h0Var.getCurrentPosition();
        }
        return 0L;
    }

    @Override // c8.z
    public void b(boolean z16) {
        m2.j("FinderImgFeedMusicPlayer", "[onLoadingChanged] isLoading:" + z16, null);
    }

    public final void c() {
        if (this.f372627f == null) {
            StringBuilder sb6 = new StringBuilder("init musicId:");
            bb2 bb2Var = this.f372626e;
            sb6.append(bb2Var.getString(0));
            sb6.append(",musicName:");
            sb6.append(bb2Var.getString(2));
            sb6.append(" mediaStreamingUrl:");
            sb6.append(bb2Var.getString(5));
            m2.j("FinderImgFeedMusicPlayer", sb6.toString(), null);
            g9.h hVar = new g9.h(null);
            Context context = this.f372625d;
            this.f372627f = new h0(new c8.d(context, null, 0), hVar, new c8.c(new h9.o(true, 65536), 15000, 30000, 2500L, 5000L));
            String strH = d0.h(context, "Finder.Player");
            p pVar = new p();
            r rVar = new r(context, pVar, new t(strH, pVar));
            j9 j9Var = j9.f96800a;
            i9.r rVar2 = new i9.r(new File(w.a(j9.f96809j + "/exo/" + bb2Var.getString(0), true)), new i9.p(5242880L));
            g8.c cVar = new g8.c();
            String string = bb2Var.getString(5);
            if (string == null) {
                string = "";
            }
            Uri uri = Uri.parse(string);
            m2.j("FinderImgFeedMusicPlayer", "init musicUrl:" + uri, null);
            a0 a0Var = new a0(new t8.w(uri, new i9.i(rVar2, rVar, new h9.w(), new i9.f(rVar2, 2097152L), 0, null), cVar, null, null), 50);
            h0 h0Var = this.f372627f;
            if (h0Var != null) {
                h0Var.h(this);
            }
            StringBuilder sb7 = new StringBuilder("track player: ");
            h0 h0Var2 = this.f372627f;
            sb7.append(h0Var2 != null ? Integer.valueOf(h0Var2.hashCode()) : null);
            sb7.append(", musicId=");
            sb7.append(bb2Var.getString(0));
            m2.j("FinderImgFeedMusicPlayer", sb7.toString(), null);
            h0 h0Var3 = this.f372627f;
            if (h0Var3 != null) {
                ((k) h0Var3.f20504b).j(a0Var);
            }
        }
    }

    @Override // uf2.h
    public long getDurationMs() {
        h0 h0Var = this.f372627f;
        if (h0Var != null) {
            return h0Var.getDuration();
        }
        return 0L;
    }

    @Override // c8.z
    public void i(l0 l0Var, Object obj) {
    }

    @Override // uf2.h
    public boolean isPlaying() {
        StringBuilder sb6 = new StringBuilder("[isPlaying] state:");
        h0 h0Var = this.f372627f;
        sb6.append(h0Var != null ? Integer.valueOf(h0Var.r()) : null);
        m2.j("FinderImgFeedMusicPlayer", sb6.toString(), null);
        h0 h0Var2 = this.f372627f;
        if (!(h0Var2 != null ? h0Var2.c() : false)) {
            return false;
        }
        h0 h0Var3 = this.f372627f;
        if (!(h0Var3 != null && h0Var3.r() == 3)) {
            h0 h0Var4 = this.f372627f;
            if (!(h0Var4 != null && h0Var4.r() == 2)) {
                h0 h0Var5 = this.f372627f;
                if (!(h0Var5 != null && h0Var5.r() == 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // c8.z
    public void k(q0 q0Var, n nVar) {
    }

    @Override // c8.z
    public void m(c8.e eVar) {
        h0 h0Var = this.f372627f;
        if (h0Var != null) {
            ((p4) ((lf3.g) f372624g.getValue())).a(h0Var);
        }
        StringBuilder sb6 = new StringBuilder("[onPlayerError] type:");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f20498d) : null);
        sb6.append(" , message:");
        sb6.append(eVar != null ? eVar.getMessage() : null);
        sb6.append(" ,cause:");
        sb6.append(eVar != null ? eVar.getCause() : null);
        m2.j("FinderImgFeedMusicPlayer", sb6.toString(), null);
        g0.INSTANCE.B(1530L, 4L, 1L);
    }

    @Override // uf2.h
    public void pause() {
        h0 h0Var = this.f372627f;
        if (h0Var != null) {
            ((p4) ((lf3.g) f372624g.getValue())).a(h0Var);
        }
        boolean zIsPlaying = isPlaying();
        bb2 bb2Var = this.f372626e;
        if (!zIsPlaying) {
            m2.j("FinderImgFeedMusicPlayer", "pause musicInfo:" + bb2Var + " failed, cause it is not playing", null);
            return;
        }
        m2.j("FinderImgFeedMusicPlayer", "pause musicId:" + bb2Var.getString(0) + ",musicName:" + bb2Var.getString(2) + ",musicInfo:" + bb2Var, null);
        h0 h0Var2 = this.f372627f;
        if (h0Var2 == null) {
            return;
        }
        h0Var2.e(false);
    }

    @Override // uf2.h
    public void play() {
        c();
        h0 h0Var = this.f372627f;
        if (h0Var != null) {
            ((p4) ((lf3.g) f372624g.getValue())).b(h0Var);
        }
        h0 h0Var2 = this.f372627f;
        if (h0Var2 != null) {
            h0Var2.e(true);
        }
        StringBuilder sb6 = new StringBuilder("play musicId:");
        bb2 bb2Var = this.f372626e;
        sb6.append(bb2Var.getString(0));
        sb6.append(",musicName:");
        sb6.append(bb2Var.getString(2));
        m2.j("FinderImgFeedMusicPlayer", sb6.toString(), null);
    }

    @Override // uf2.h
    public void release() {
        v.N("FinderImgFeedMusicPlayer", new c(this));
    }

    @Override // uf2.h
    public void seekTo(long j16) {
        h0 h0Var = this.f372627f;
        if (h0Var != null) {
            h0Var.seekTo(j16);
        }
    }

    @Override // uf2.h
    public void setMute(boolean z16) {
        h0 h0Var = this.f372627f;
        if (h0Var == null) {
            return;
        }
        h0Var.k(z16 ? 0.0f : 1.0f);
    }

    @Override // uf2.h
    public void stop() {
        h0 h0Var;
        StringBuilder sb6 = new StringBuilder("stop musicId:");
        bb2 bb2Var = this.f372626e;
        sb6.append(bb2Var.getString(0));
        sb6.append(",musicName:");
        sb6.append(bb2Var.getString(2));
        m2.j("FinderImgFeedMusicPlayer", sb6.toString(), null);
        h0 h0Var2 = this.f372627f;
        if (h0Var2 != null) {
            ((p4) ((lf3.g) f372624g.getValue())).a(h0Var2);
        }
        if (!isPlaying() || (h0Var = this.f372627f) == null) {
            return;
        }
        h0Var.l();
    }

    @Override // c8.z
    public void w(boolean z16, int i16) {
        m2.j("FinderImgFeedMusicPlayer", "[onPlayerStateChanged] playWhenReady:" + z16 + " ,state:" + i16, null);
    }

    @Override // c8.z
    public void x(int i16) {
    }

    @Override // c8.z
    public void y(y yVar) {
    }

    @Override // c8.z
    public void z() {
    }
}
