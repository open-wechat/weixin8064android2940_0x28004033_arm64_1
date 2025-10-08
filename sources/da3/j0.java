package da3;

import android.view.View;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.music.ui.FloatBallMusicLyricView;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class j0 extends com.tencent.mm.plugin.ball.service.d {

    /* renamed from: n */
    public final String f209473n;

    public j0(String str) {
        this.f209473n = "MicroMsg.GlobalMusicFloatBallHelper";
        this.f209473n = str;
        x(j2(), "MusicFloatBall");
        U1(2);
        if (j2() == 23) {
            A1().f87673f = 18;
        } else if (j2() == 6) {
            A1().f87673f = 1;
        }
        G0();
    }

    public void g2(iv0.r rVar) {
        boolean z16;
        String str = this.f209473n;
        com.tencent.mm.sdk.platformtools.m2.j(str, "addFloatBallForMusic", null);
        if (B1()) {
            z16 = false;
        } else {
            z16 = true;
            c2(true);
        }
        if (!i2(rVar)) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "can not hand musicPlayerEvent and ignore", null);
            return;
        }
        b2(rVar.f272610g);
        Y1(rVar.f272611h);
        e2("song_id", rVar.f272608e);
        e2("db_music_id", pa3.c.a(rVar));
        t2(rVar);
        com.tencent.mm.sdk.platformtools.m2.j(str, "onMusicPlayerEvent isFromNewMusicPlayer: %s, newBall: %s", Boolean.valueOf(rVar.T), Boolean.valueOf(z16));
        if (z16) {
            A1().f87672e = rVar.f272607d;
            G0();
            h2(rVar);
        }
        u2(rVar);
    }

    public void h2(iv0.r rVar) {
        if (rVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f209473n, "addMusicFloatBall isFromNewMusicPlayer: %s", Boolean.valueOf(rVar.T));
            if (rVar.T) {
                return;
            }
            c1();
        }
    }

    public boolean i2(iv0.r rVar) {
        return (rVar == null || rVar.T || rVar.U || j2() != 6) ? false : true;
    }

    public int j2() {
        return 6;
    }

    public String k2(BallInfo ballInfo, boolean z16) {
        iv0.r rVarB = iv0.m.b();
        String strG = ballInfo.g("song_id", "~");
        String str = rVarB == null ? "" : rVarB.f272608e;
        com.tencent.mm.sdk.platformtools.m2.j(this.f209473n, "onFloatBallInfoRemoved, stop music id:%s current:%s, needStopMusic: %s, isStartPlayMusic: %s, isPlaying: %s", strG, str, Boolean.valueOf(z16), Boolean.valueOf(iv0.m.d()), Boolean.valueOf(iv0.m.c()));
        if (z16 && rVarB != null && iv0.m.d() && strG.equals(str)) {
            iv0.m.j();
        }
        View view = ballInfo.f87640m;
        if (view != null && (view instanceof FloatBallMusicLyricView)) {
            FloatBallMusicLyricView floatBallMusicLyricView = (FloatBallMusicLyricView) view;
            floatBallMusicLyricView.f141854h.dead();
            ca3.t.g().f(floatBallMusicLyricView.f141853g);
        }
        if (z16) {
            return strG;
        }
        return null;
    }

    public void l2(MusicPlayerEvent musicPlayerEvent) {
    }

    public void m2(MusicPlayerEvent musicPlayerEvent, iv0.r rVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n2(com.tencent.mm.autogen.events.MusicPlayerEvent r8) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: da3.j0.n2(com.tencent.mm.autogen.events.MusicPlayerEvent):void");
    }

    public void p2(MusicPlayerEvent musicPlayerEvent, iv0.r rVar) {
    }

    public void q2(MusicPlayerEvent musicPlayerEvent) {
    }

    public void r2() {
        wt.k0 k0Var = (wt.k0) bv4.n0.c(wt.k0.class);
        int i16 = this.f87720d.H;
        ((vt.p0) k0Var).getClass();
        Boolean bool = ji1.w.f280213a;
        d2(i16 & (-3));
    }

    public void s2(iv0.r rVar) {
        if (B1()) {
            return;
        }
        c2(true);
        b2(rVar.f272610g);
        Y1(rVar.f272611h);
        e2("song_id", rVar.f272608e);
        e2("db_music_id", pa3.c.a(rVar));
        t2(rVar);
        A1().f87672e = rVar.f272607d;
        G0();
        u2(rVar);
        h2(rVar);
    }

    public void t2(iv0.r rVar) {
        if (rVar.T) {
            return;
        }
        BallInfo ballInfo = this.f87720d;
        wt.k0 k0Var = (wt.k0) bv4.n0.c(wt.k0.class);
        int i16 = this.f87720d.H;
        ((vt.p0) k0Var).getClass();
        Boolean bool = ji1.w.f280213a;
        ballInfo.H = i16 | 2;
        d2(this.f87720d.H);
    }

    public final void u2(iv0.r rVar) {
        if (rVar.T) {
            return;
        }
        BallInfo ballInfo = this.f87720d;
        if (ballInfo.f87640m == null) {
            ballInfo.f87640m = new FloatBallMusicLyricView(a3.f181960a, null);
        }
        View view = this.f87720d.f87640m;
        if (view instanceof FloatBallMusicLyricView) {
            ((FloatBallMusicLyricView) view).setMusicWrapper(rVar);
            FloatBallMusicLyricView floatBallMusicLyricView = (FloatBallMusicLyricView) this.f87720d.f87640m;
            floatBallMusicLyricView.f141854h.alive();
            ca3.t tVarG = ca3.t.g();
            com.tencent.mm.plugin.music.player.base.k kVar = floatBallMusicLyricView.f141853g;
            ja3.b bVar = (ja3.b) tVarG.a();
            if (kVar == null) {
                bVar.getClass();
                return;
            }
            LinkedList linkedList = bVar.f278928j;
            if (linkedList.contains(kVar)) {
                return;
            }
            linkedList.add(kVar);
        }
    }
}
