package tv2;

import com.tencent.mm.plugin.game.media.preview.GameVideoView;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.pluginsdk.ui.l1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import rv2.f2;

/* loaded from: classes4.dex */
public class h0 implements h1 {

    /* renamed from: d */
    public final /* synthetic */ GameVideoView f367249d;

    public h0(GameVideoView gameVideoView) {
        this.f367249d = gameVideoView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        m2.j("MicroMsg.Haowan.GameVideoView", "%d onVideoEnded", Integer.valueOf(hashCode()));
        GameVideoView gameVideoView = this.f367249d;
        if (gameVideoView.f131717v) {
            gameVideoView.a(0.0d, true);
            return;
        }
        l1 l1Var = gameVideoView.f131703e;
        if (l1Var != null) {
            l1Var.pause();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        m2.j("MicroMsg.Haowan.GameVideoView", "%d onGetVideoSize[%d %d]", Integer.valueOf(hashCode()), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        m2.s("MicroMsg.Haowan.GameVideoView", "%d onError[%s %d, %d]", Integer.valueOf(hashCode()), str3, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        GameVideoView gameVideoView = this.f367249d;
        j0 j0Var = gameVideoView.f131715t;
        if (j0Var != null) {
            ((f2) j0Var).a(false);
        }
        gameVideoView.setKeepScreenOn(false);
        gameVideoView.f131713r.a();
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        GameVideoView gameVideoView = this.f367249d;
        j0 j0Var = gameVideoView.f131715t;
        if (j0Var != null) {
            ((f2) j0Var).a(true);
        }
        gameVideoView.setKeepScreenOn(true);
        gameVideoView.f131713r.c(gameVideoView.f131720y);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        m2.j("MicroMsg.Haowan.GameVideoView", "%d onPrepared", Integer.valueOf(hashCode()));
        i0 i0Var = this.f367249d.f131714s;
        if (i0Var != null) {
            z zVar = (z) i0Var;
            zVar.f367296a.f367225f.postDelayed(new y(zVar), 200L);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }
}
