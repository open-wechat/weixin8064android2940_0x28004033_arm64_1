package da3;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.music.ui.FloatBallMusicViewNew;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.lk;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArraySet;
import wq4.kh4;
import wq4.rh4;

/* loaded from: classes9.dex */
public final class e1 extends j0 implements y50.g0 {

    /* renamed from: o */
    public final CopyOnWriteArraySet f209440o;

    /* renamed from: p */
    public FloatBallMusicViewNew f209441p;

    /* renamed from: q */
    public Bundle f209442q;

    /* renamed from: r */
    public String f209443r;

    /* renamed from: s */
    public rh4 f209444s;

    /* renamed from: t */
    public final u1 f209445t;

    /* renamed from: u */
    public boolean f209446u;

    /* renamed from: v */
    public boolean f209447v;

    /* renamed from: w */
    public boolean f209448w;

    /* renamed from: x */
    public boolean f209449x;

    static {
        new a1(null);
    }

    public e1() {
        super("MicroMsg.GlobalMusicPlayerFloatBallHelper");
        this.f209440o = new CopyOnWriteArraySet();
        this.f209445t = new u1();
        this.f209448w = true;
        this.f209449x = true;
    }

    public final void A2(rh4 rh4Var) {
        this.f209444s = rh4Var;
        Object[] objArr = new Object[1];
        objArr[0] = rh4Var != null ? Integer.valueOf(rh4Var.hashCode()) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicPlayerFloatBallHelper", "updateMusicShareObject hashCode: %s", objArr);
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void E1() {
        super.E1();
        this.f209447v = true;
        this.f209448w = false;
        if (B1()) {
            Z1(true);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void F1() {
        super.F1();
        this.f209447v = false;
        if (B1() && this.f87720d.f87633J) {
            Z1(false);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.d, zh1.t
    public void a0() {
        super.a0();
        this.f209441p = null;
    }

    @Override // com.tencent.mm.plugin.ball.service.d, zh1.t
    public void c1() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicPlayerFloatBallHelper", "addMusicBall %s, needEnterTranslation: %s", Boolean.valueOf(this.f209447v), Boolean.valueOf(this.f209448w));
        if (this.f209447v) {
            return;
        }
        this.f87720d.f87646s = this.f209448w;
        super.c1();
    }

    @Override // da3.j0
    public void g2(iv0.r rVar) {
        super.g2(rVar);
    }

    @Override // da3.j0
    public void h2(iv0.r rVar) {
        if (rVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicPlayerFloatBallHelper", "addMusicFloatBall isFromNewMusicPlayer: %s", Boolean.valueOf(rVar.T));
            if (rVar.T) {
                Context context = a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                FloatBallMusicViewNew floatBallMusicViewNew = new FloatBallMusicViewNew(context, null);
                this.f209441p = floatBallMusicViewNew;
                floatBallMusicViewNew.setOnMusicCoverClickListener(new d1(this));
                FloatBallMusicViewNew floatBallMusicViewNew2 = this.f209441p;
                if (floatBallMusicViewNew2 != null) {
                    floatBallMusicViewNew2.setCoverPath(this.f209443r);
                }
                BallInfo ballInfo = this.f87720d;
                ballInfo.f87638h = this.f209441p;
                if (ballInfo.f87639i == null) {
                    ballInfo.f87639i = new Point();
                }
                this.f87720d.f87639i.x = lk.e(a3.f181960a, R.dimen.a0f);
                this.f87720d.f87639i.y = lk.e(a3.f181960a, R.dimen.a0c);
                BallInfo ballInfo2 = this.f87720d;
                ballInfo2.f87633J = false;
                ballInfo2.I = true;
                ballInfo2.F = true;
                ballInfo2.L = false;
                wt.k0 k0Var = (wt.k0) bv4.n0.c(wt.k0.class);
                int i16 = this.f87720d.H;
                ((vt.p0) k0Var).getClass();
                Boolean bool = ji1.w.f280213a;
                ballInfo2.H = i16 & (-3);
                BallInfo ballInfo3 = this.f87720d;
                wt.k0 k0Var2 = (wt.k0) bv4.n0.c(wt.k0.class);
                int i17 = this.f87720d.H;
                ((vt.p0) k0Var2).getClass();
                ballInfo3.H = i17 | 2048;
                BallInfo ballInfo4 = this.f87720d;
                ballInfo4.K = false;
                ballInfo4.f87641n = 2;
                boolean zC = iv0.m.c();
                BallInfo.BallButtonInfo ballButtonInfo = ballInfo4.f87642o;
                ballButtonInfo.f87657d = zC;
                ballButtonInfo.f87658e = true;
                ballButtonInfo.f87661h = true;
                this.f87720d.f87643p.f87654d = this.f209443r;
                c1();
            }
        }
    }

    @Override // da3.j0
    public boolean i2(iv0.r rVar) {
        return rVar != null && rVar.T;
    }

    @Override // da3.j0
    public int j2() {
        return 23;
    }

    @Override // da3.j0
    public String k2(BallInfo ballInfo, boolean z16) {
        oh5.f0 f0Var;
        ia3.a aVarZ = ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).z();
        Object[] objArr = null;
        if (aVarZ != null) {
            String str = String.format("%s_%s_%s", Arrays.copyOf(new Object[]{aVarZ.field_songName, aVarZ.field_songSinger, aVarZ.field_songAlbum}, 3));
            kotlin.jvm.internal.o.f(str, "format(...)");
            char[] cArr = z2.f182641a;
            String strB = z2.b(str.getBytes());
            kotlin.jvm.internal.o.f(strB, "getMD5String(...)");
            u1 u1Var = this.f209445t;
            u1Var.y(6, strB);
            rh4 rh4Var = this.f209444s;
            Bundle bundle = this.f209442q;
            u1Var.getClass();
            if (rh4Var == null && bundle == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MusicPlayerMultiTaskHelper", "fillMultiTaskData failed", null);
                u1Var.f13397a = null;
            } else {
                String str2 = "";
                if (rh4Var == null) {
                    rh4Var = new rh4();
                    rh4Var.set(2, bundle != null ? bundle.getString("key_mv_cover_url", null) : null);
                    rh4Var.set(3, bundle != null ? bundle.getString("key_mv_poster", null) : null);
                    rh4Var.set(1, bundle != null ? bundle.getString("key_mv_nonce_id", null) : null);
                    rh4Var.set(0, bundle != null ? bundle.getString("key_mv_feed_id", null) : null);
                    rh4Var.set(14, bundle != null ? bundle.getString("key_mv_song_name", null) : null);
                    rh4Var.set(15, bundle != null ? bundle.getString("key_mv_song_lyric", "") : null);
                    rh4Var.set(4, bundle != null ? bundle.getString("key_mv_singer_name", null) : null);
                    rh4Var.set(5, bundle != null ? bundle.getString("key_mv_album_name", null) : null);
                    rh4Var.set(7, bundle != null ? bundle.getString("key_mv_music_genre", null) : null);
                    rh4Var.set(8, Long.valueOf(x8.E1(bundle != null ? bundle.getString("key_mv_issue_date", "") : null)));
                    rh4Var.set(16, bundle != null ? bundle.getString("key_mv_album_cover_url", null) : null);
                    rh4Var.set(9, bundle != null ? bundle.getString("key_mv_identification", null) : null);
                    rh4Var.set(6, bundle != null ? bundle.getString("key_mv_extra_info", null) : null);
                    rh4Var.set(10, Integer.valueOf(bundle != null ? bundle.getInt("key_mv_music_duration", 0) : 0));
                    rh4Var.set(13, bundle != null ? bundle.getString("key_mv_thumb_path", null) : null);
                    rh4Var.set(12, bundle != null ? bundle.getString("key_mv_music_operation_url", null) : null);
                }
                MultiTaskInfo multiTaskInfo = u1Var.f13397a;
                if (multiTaskInfo != null) {
                    String str3 = aVarZ.field_songSinger;
                    if (!(str3 == null || str3.length() == 0)) {
                        str2 = " \u00b7 " + aVarZ.field_songSinger;
                    }
                    multiTaskInfo.E0().set(1, aVarZ.field_songName + str2);
                    multiTaskInfo.E0().set(0, rh4Var.getString(3));
                    kh4 kh4Var = new kh4();
                    kh4Var.set(0, rh4Var);
                    kh4Var.set(1, Integer.valueOf(aVarZ.field_musicType));
                    kh4Var.set(2, aVarZ.field_songAlbumUrl);
                    kh4Var.set(3, aVarZ.field_songName);
                    kh4Var.set(4, aVarZ.field_songSinger);
                    kh4Var.set(5, aVarZ.field_songWebUrl);
                    kh4Var.set(6, aVarZ.field_songWapLinkUrl);
                    kh4Var.set(7, aVarZ.field_songWifiUrl);
                    kh4Var.set(8, aVarZ.field_musicId);
                    kh4Var.set(10, aVarZ.field_songAlbumLocalPath);
                    kh4Var.set(11, aVarZ.field_songAlbum);
                    kh4Var.set(12, aVarZ.field_appId);
                    kh4Var.set(13, aVarZ.field_songHAlbumUrl);
                    multiTaskInfo.field_data = kh4Var.toByteArray();
                }
            }
            u1Var.getClass();
            com.tencent.mm.plugin.music.player.base.l lVarA = ca3.t.g().a();
            objArr = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicPlayerMultiTaskHelper", "onClose " + (lVarA != null ? lVarA.a() : 0), null);
            if (u1Var.f13397a != null) {
                u1Var.f13397a = null;
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicPlayerFloatBallHelper", "onFloatBallRemoved currentMusic is null", objArr);
        }
        return super.k2(ballInfo, z16);
    }

    @Override // da3.j0
    public void l2(MusicPlayerEvent musicPlayerEvent) {
        x2(false);
    }

    @Override // da3.j0
    public void m2(MusicPlayerEvent musicPlayerEvent, iv0.r rVar) {
        BallInfo.BallButtonInfo ballButtonInfo = this.f87720d.f87642o;
        ballButtonInfo.f87657d = false;
        ballButtonInfo.f87658e = true;
        ballButtonInfo.f87661h = true;
        W1(ballButtonInfo);
    }

    @Override // da3.j0
    public void p2(MusicPlayerEvent musicPlayerEvent, iv0.r rVar) {
        x2(true);
    }

    @Override // da3.j0
    public void q2(MusicPlayerEvent musicPlayerEvent) {
        x2(false);
    }

    @Override // da3.j0
    public void r2() {
        wt.k0 k0Var = (wt.k0) bv4.n0.c(wt.k0.class);
        int i16 = this.f87720d.H;
        ((vt.p0) k0Var).getClass();
        Boolean bool = ji1.w.f280213a;
        d2(i16 & (-9));
    }

    @Override // da3.j0
    public void t2(iv0.r wrapper) {
        kotlin.jvm.internal.o.g(wrapper, "wrapper");
        if (wrapper.T) {
            BallInfo ballInfo = this.f87720d;
            wt.k0 k0Var = (wt.k0) bv4.n0.c(wt.k0.class);
            int i16 = this.f87720d.H;
            ((vt.p0) k0Var).getClass();
            Boolean bool = ji1.w.f280213a;
            ballInfo.H = i16 | 8;
            d2(this.f87720d.H);
        }
    }

    public final Intent v2() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        String string16;
        Intent intent = new Intent();
        Bundle bundle = this.f209442q;
        if (bundle != null) {
            Object[] objArr = new Object[1];
            objArr[0] = bundle != null ? Integer.valueOf(bundle.hashCode()) : null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicPlayerFloatBallHelper", "getMusicMvUIIntent jump by extra %s", objArr);
            Bundle bundle2 = this.f209442q;
            kotlin.jvm.internal.o.d(bundle2);
            intent.putExtras(bundle2);
        } else {
            rh4 rh4Var = this.f209444s;
            Object[] objArr2 = new Object[1];
            objArr2[0] = rh4Var != null ? Integer.valueOf(rh4Var.hashCode()) : null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicPlayerFloatBallHelper", "getMusicMvUIIntent jump by musicShareObject: %s", objArr2);
            intent.putExtra("key_scene", 6);
            String str = "";
            if (rh4Var == null || (string = rh4Var.getString(0)) == null) {
                string = "";
            }
            intent.putExtra("key_mv_feed_id", string);
            if (rh4Var == null || (string2 = rh4Var.getString(1)) == null) {
                string2 = "";
            }
            intent.putExtra("key_mv_nonce_id", string2);
            if (rh4Var == null || (string3 = rh4Var.getString(2)) == null) {
                string3 = "";
            }
            intent.putExtra("key_mv_cover_url", string3);
            if (rh4Var == null || (string4 = rh4Var.getString(3)) == null) {
                string4 = "";
            }
            intent.putExtra("key_mv_poster", string4);
            if (rh4Var == null || (string5 = rh4Var.getString(14)) == null) {
                string5 = "";
            }
            intent.putExtra("key_mv_song_name", string5);
            if (rh4Var == null || (string6 = rh4Var.getString(15)) == null) {
                string6 = "";
            }
            intent.putExtra("key_mv_song_lyric", string6);
            if (rh4Var == null || (string7 = rh4Var.getString(4)) == null) {
                string7 = "";
            }
            intent.putExtra("key_mv_singer_name", string7);
            if (rh4Var == null || (string8 = rh4Var.getString(5)) == null) {
                string8 = "";
            }
            intent.putExtra("key_mv_album_name", string8);
            if (rh4Var == null || (string9 = rh4Var.getString(7)) == null) {
                string9 = "";
            }
            intent.putExtra("key_mv_music_genre", string9);
            if (rh4Var == null || (string10 = Long.valueOf(rh4Var.getLong(8)).toString()) == null) {
                string10 = "";
            }
            intent.putExtra("key_mv_issue_date", string10);
            if (rh4Var == null || (string11 = rh4Var.getString(16)) == null) {
                string11 = "";
            }
            intent.putExtra("key_mv_album_cover_url", string11);
            if (rh4Var == null || (string12 = rh4Var.getString(9)) == null) {
                string12 = "";
            }
            intent.putExtra("key_mv_identification", string12);
            if (rh4Var == null || (string13 = rh4Var.getString(6)) == null) {
                string13 = "";
            }
            intent.putExtra("key_mv_extra_info", string13);
            intent.putExtra("key_mv_music_duration", rh4Var != null ? rh4Var.getInteger(10) : 0);
            if (rh4Var == null || (string14 = rh4Var.getString(13)) == null) {
                string14 = "";
            }
            intent.putExtra("key_mv_thumb_path", string14);
            if (rh4Var == null || (string15 = rh4Var.getString(12)) == null) {
                string15 = "";
            }
            intent.putExtra("key_mv_music_operation_url", string15);
            if (rh4Var != null && (string16 = rh4Var.getString(11)) != null) {
                str = string16;
            }
            intent.putExtra("key_mv_song_mid", str);
            intent.setFlags(268435456);
        }
        return intent;
    }

    public void w2() {
        this.f209448w = true;
        boolean zB1 = B1();
        boolean zC = iv0.m.c();
        boolean zYa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(a3.f181960a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicPlayerFloatBallHelper", "onStop canAddMusicBall: %s, inMusicPlayerPage: %s, hasCurrentBall: %s, playingMusic: %s, hasPermission: %s", Boolean.valueOf(this.f209449x), Boolean.valueOf(this.f209447v), Boolean.valueOf(zB1), Boolean.valueOf(zC), Boolean.valueOf(zYa));
        if (!zYa || !this.f209449x || this.f209447v || zB1) {
            return;
        }
        super.g2(iv0.m.b());
    }

    public final void x2(boolean z16) {
        BallInfo.BallButtonInfo ballButtonInfo = this.f87720d.f87642o;
        if (ballButtonInfo.f87657d != z16) {
            ballButtonInfo.f87657d = z16;
            ballButtonInfo.f87658e = true;
            ballButtonInfo.f87661h = true;
            W1(ballButtonInfo);
        }
    }

    public final void y2(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicPlayerFloatBallHelper", "updateMusicCoverPath %s, notify: %s", str, Boolean.valueOf(z16));
        this.f209443r = str;
        if (z16) {
            FloatBallMusicViewNew floatBallMusicViewNew = this.f209441p;
            if (floatBallMusicViewNew != null) {
                floatBallMusicViewNew.setCoverPath(str);
            }
            BallInfo.BallBlurInfo ballBlurInfo = this.f87720d.f87643p;
            ballBlurInfo.f87654d = str;
            V1(ballBlurInfo);
        }
    }

    public final void z2(Bundle bundle) {
        if (kotlin.jvm.internal.o.b(this.f209442q, bundle)) {
            return;
        }
        this.f209442q = bundle;
        Object[] objArr = new Object[1];
        objArr[0] = bundle != null ? Integer.valueOf(bundle.hashCode()) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicPlayerFloatBallHelper", "updateMusicMvUIExtra hashCode: %s", objArr);
        for (c1 c1Var : this.f209440o) {
            if (c1Var != null) {
                Bundle bundle2 = this.f209442q;
                com.tencent.mm.plugin.music.model.notification.e eVar = ((com.tencent.mm.plugin.music.model.notification.c) c1Var).f141818a;
                eVar.f141823b = bundle2;
                com.tencent.mm.plugin.music.player.base.l lVarA = ca3.t.g().a();
                if (lVarA == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.MMMusicNotification", "musicPlayer is null, return", null);
                } else {
                    ia3.a aVarZ = ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).z();
                    if (aVarZ == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.MMMusicNotification", "music is null, return", null);
                    } else if (eVar.f141824c != null && lVarA.g()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.MMMusicNotification", "update notification", null);
                        eVar.f141825d.notify(291, eVar.a(eVar.f141824c, aVarZ, lVarA.i()));
                    }
                }
            }
        }
    }
}
