package q82;

import ah0.b0;
import android.view.View;
import com.tencent.liteav.trtc.TXChorusMusicPlayerImpl;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;
import com.tencent.trtc.TXChorusMusicPlayer;
import s82.u;
import s82.v;
import wq4.r00;
import wq4.rz3;
import wq4.sq1;
import wq4.uz3;
import zd2.x0;

/* loaded from: classes14.dex */
public final class o implements c {

    /* renamed from: a, reason: collision with root package name */
    public final p82.d f333659a;

    /* renamed from: b, reason: collision with root package name */
    public ae2.q f333660b;

    /* renamed from: c, reason: collision with root package name */
    public final String f333661c;

    /* renamed from: d, reason: collision with root package name */
    public final TXChorusMusicPlayer f333662d;

    /* renamed from: e, reason: collision with root package name */
    public b f333663e;

    /* renamed from: f, reason: collision with root package name */
    public final TRTCCloudDef.TRTCParams f333664f;

    /* renamed from: g, reason: collision with root package name */
    public long f333665g;

    /* renamed from: h, reason: collision with root package name */
    public long f333666h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f333667i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f333668j;

    /* renamed from: k, reason: collision with root package name */
    public TXChorusMusicPlayer.TXChorusRole f333669k;

    public o(TRTCCloud trtcCloud, p82.d service, TXChorusMusicPlayer.TXChorusRole chorusRole) {
        rz3 rz3Var;
        r00 r00Var;
        com.tencent.mm.protobuf.g gVar;
        r00 r00Var2;
        com.tencent.mm.protobuf.g gVar2;
        r00 r00Var3;
        r00 r00Var4;
        kotlin.jvm.internal.o.g(trtcCloud, "trtcCloud");
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(chorusRole, "chorusRole");
        this.f333659a = service;
        View.generateViewId();
        this.f333661c = "LiveKTVSongChorusPlayerHelper";
        TRTCCloudDef.TRTCParams tRTCParams = new TRTCCloudDef.TRTCParams();
        this.f333664f = tRTCParams;
        this.f333669k = chorusRole;
        v vVar = ((u) service).f353799a;
        com.tencent.mm.protobuf.g gVar3 = ((x0) vVar.f353801e.a(x0.class)).f444316p.f411177m;
        if (gVar3 != null) {
            uz3 uz3Var = new uz3();
            uz3Var.parseFrom(gVar3.g());
            rz3Var = uz3Var.f412116f;
        } else {
            rz3Var = null;
        }
        StringBuilder sb6 = new StringBuilder("chorus_bgm_usr_info: ");
        sb6.append((rz3Var == null || (r00Var4 = rz3Var.f409458z1) == null) ? null : b0.g(r00Var4));
        m2.j("LiveKTVSongChorusPlayerHelper", sb6.toString(), null);
        tRTCParams.sdkAppId = ((x0) vVar.f353801e.a(x0.class)).f444316p.f411171d;
        tRTCParams.userId = (rz3Var == null || (r00Var3 = rz3Var.f409458z1) == null) ? null : r00Var3.f408606d;
        tRTCParams.roomId = ((x0) vVar.f353801e.a(x0.class)).f444316p.f411173f;
        tRTCParams.userSig = (rz3Var == null || (r00Var2 = rz3Var.f409458z1) == null || (gVar2 = r00Var2.f408607e) == null) ? null : gVar2.i();
        tRTCParams.privateMapKey = (rz3Var == null || (r00Var = rz3Var.f409458z1) == null || (gVar = r00Var.f408608f) == null) ? null : gVar.i();
        tRTCParams.role = 20;
        TXChorusMusicPlayer tXChorusMusicPlayerCreate = TXChorusMusicPlayerImpl.create(trtcCloud, String.valueOf(tRTCParams.roomId), new m(this));
        this.f333662d = tXChorusMusicPlayerCreate;
        m2.j("LiveKTVSongChorusPlayerHelper", "setChorusRole chorusRole: " + chorusRole + " musicPlayer: " + tXChorusMusicPlayerCreate, null);
        if (tXChorusMusicPlayerCreate != null) {
            tXChorusMusicPlayerCreate.setChorusRole(chorusRole, tRTCParams);
        }
    }

    @Override // q82.c
    public void a(float f16) {
        TXChorusMusicPlayer tXChorusMusicPlayer = this.f333662d;
        if (tXChorusMusicPlayer != null) {
            tXChorusMusicPlayer.setMusicPitch(f16);
        }
    }

    @Override // q82.c
    public void b(b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f333663e = listener;
    }

    @Override // q82.c
    public boolean c() {
        return this.f333667i;
    }

    @Override // q82.c
    public void d(p channel, ae2.q songData) {
        sq1 sq1Var;
        kotlin.jvm.internal.o.g(channel, "channel");
        kotlin.jvm.internal.o.g(songData, "songData");
        this.f333660b = songData;
        if (this.f333669k == TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger) {
            StringBuilder sb6 = new StringBuilder("startPlay ktvSongInfo: ");
            ae2.q qVar = this.f333660b;
            sb6.append((qVar == null || (sq1Var = qVar.f2677a) == null) ? null : b0.g(sq1Var));
            m2.j(this.f333661c, sb6.toString(), null);
            TXChorusMusicPlayer.TXChorusExternalMusicParams tXChorusExternalMusicParams = new TXChorusMusicPlayer.TXChorusExternalMusicParams();
            ae2.o oVar = songData.f2679c;
            tXChorusExternalMusicParams.musicUrl = oVar.f2673c;
            tXChorusExternalMusicParams.accompanyUrl = oVar.f2672b;
            tXChorusExternalMusicParams.musicId = songData.a();
            tXChorusExternalMusicParams.isEncrypted = false;
            TXChorusMusicPlayer tXChorusMusicPlayer = this.f333662d;
            if (tXChorusMusicPlayer != null) {
                tXChorusMusicPlayer.loadExternalMusic(tXChorusExternalMusicParams);
            }
            if (tXChorusMusicPlayer != null) {
                tXChorusMusicPlayer.start();
            }
            e(channel);
        }
    }

    @Override // q82.c
    public void destroy() {
        m2.j(this.f333661c, "destroy", null);
        TXChorusMusicPlayer tXChorusMusicPlayer = this.f333662d;
        if (tXChorusMusicPlayer != null) {
            tXChorusMusicPlayer.stop();
        }
        if (tXChorusMusicPlayer != null) {
            tXChorusMusicPlayer.destroy();
        }
    }

    @Override // q82.c
    public void e(p channel) {
        kotlin.jvm.internal.o.g(channel, "channel");
        int i16 = n.f333658a[channel.ordinal()];
        TXChorusMusicPlayer tXChorusMusicPlayer = this.f333662d;
        if (i16 == 1) {
            if (tXChorusMusicPlayer != null) {
                tXChorusMusicPlayer.switchMusicTrack(TXChorusMusicPlayer.TXChorusMusicTrack.TXChorusOriginalSong);
            }
        } else if (tXChorusMusicPlayer != null) {
            tXChorusMusicPlayer.switchMusicTrack(TXChorusMusicPlayer.TXChorusMusicTrack.TXChorusAccompaniment);
        }
    }

    @Override // q82.c
    public long f() {
        long jCurrentTimeMillis = 0;
        if (this.f333666h > 0 && this.f333668j) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.f333666h;
        }
        m2.j(this.f333661c, "getCurPlayProgress \u5f53\u524d\u8fdb\u5ea6\uff1a" + this.f333665g + ", \u504f\u79fb\u91cf\uff1a" + jCurrentTimeMillis, null);
        return this.f333665g + jCurrentTimeMillis;
    }

    @Override // q82.c
    public boolean isPlaying() {
        return this.f333668j;
    }

    @Override // q82.c
    public void pause() {
        m2.j(this.f333661c, "pause", null);
        TXChorusMusicPlayer tXChorusMusicPlayer = this.f333662d;
        if (tXChorusMusicPlayer != null) {
            tXChorusMusicPlayer.pause();
        }
    }

    @Override // q82.c
    public void resume() {
        m2.j(this.f333661c, "resume", null);
        TXChorusMusicPlayer tXChorusMusicPlayer = this.f333662d;
        if (tXChorusMusicPlayer != null) {
            tXChorusMusicPlayer.resume();
        }
    }

    @Override // q82.c
    public void setVolume(int i16) {
        TXChorusMusicPlayer tXChorusMusicPlayer = this.f333662d;
        if (tXChorusMusicPlayer != null) {
            tXChorusMusicPlayer.setPlayoutVolume(i16);
        }
        if (this.f333669k != TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger || tXChorusMusicPlayer == null) {
            return;
        }
        tXChorusMusicPlayer.setPublishVolume(i16);
    }
}
