package com.tencent.mm.modelvideo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import aw0.f0;
import aw0.g0;
import aw0.k0;
import aw0.l0;
import com.tencent.mm.pluginsdk.ui.CommonVideoView;
import com.tencent.mm.pluginsdk.ui.g1;
import com.tencent.mm.pluginsdk.ui.i3;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import eo.h;
import ez0.f;
import ez0.j;
import vj0.b;

@Deprecated
/* loaded from: classes4.dex */
public class MMVideoView extends CommonVideoView implements f0 {
    public static final /* synthetic */ int G1 = 0;
    public boolean A1;
    public boolean B1;
    public l0 C1;
    public boolean D1;
    public boolean E1;
    public final e4 F1;

    /* renamed from: l1 */
    public String f67521l1;

    /* renamed from: p0 */
    public String f67522p0;

    /* renamed from: p1 */
    public g1 f67523p1;

    /* renamed from: q1 */
    public int f67524q1;

    /* renamed from: r1 */
    public int f67525r1;

    /* renamed from: s1 */
    public f f67526s1;

    /* renamed from: t1 */
    public int f67527t1;

    /* renamed from: u1 */
    public int f67528u1;

    /* renamed from: v1 */
    public boolean f67529v1;

    /* renamed from: w1 */
    public boolean f67530w1;

    /* renamed from: x0 */
    public g0 f67531x0;

    /* renamed from: x1 */
    public int f67532x1;

    /* renamed from: y0 */
    public String f67533y0;

    /* renamed from: y1 */
    public int f67534y1;

    /* renamed from: z1 */
    public boolean f67535z1;

    public MMVideoView(Context context) {
        super(context);
        this.f67524q1 = 0;
        this.f67525r1 = 0;
        this.f67532x1 = 0;
        this.f67535z1 = false;
        this.A1 = false;
        this.B1 = false;
        this.D1 = false;
        this.F1 = new e4(new k0(this), true);
    }

    private String getRootPath() {
        if (!x8.K0(this.f67522p0)) {
            return this.f67522p0;
        }
        return b.D() + "video/";
    }

    @Override // com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void K() {
        super.K();
        this.f179440e = "MicroMsg.MMVideoView";
        this.f179439d = "VideoView.MMVideoView";
        this.f67526s1 = c0();
        this.C1 = new l0();
        f0();
        i0();
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void U(boolean z16) {
        N();
        e4 e4Var = this.F1;
        e4Var.d();
        e4Var.c(10L, 500L);
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void V() {
        this.F1.d();
    }

    public boolean Z(int i16, PInt pInt, PInt pInt2) {
        pInt.value = Math.max(i16, this.f67532x1);
        int i17 = this.f67525r1;
        if (i17 == 1) {
            pInt.value = i16;
            pInt2.value = this.f67534y1 + i16;
        }
        if (i17 == 2) {
            int i18 = i16 - 8;
            pInt.value = i18;
            if (i18 < 0) {
                pInt.value = 0;
            }
            pInt2.value = pInt.value + this.f67534y1 + 8;
        }
        if (i17 == 3 || i17 == 4) {
            pInt.value = this.f67532x1;
            pInt2.value = this.f67534y1 + i16 + 1 + this.C1.f9808b;
        }
        int i19 = pInt2.value;
        int i26 = this.f67527t1;
        if (i19 >= i26 + 1) {
            pInt2.value = i26 + 1;
        }
        int i27 = pInt2.value;
        int i28 = pInt.value;
        if (i27 >= i28) {
            m2.j(this.f179440e, "%s calcDownloadRange range[%d, %d] playTime[%d] playStatus[%d] cache[%d, %d] [%s]", N(), Integer.valueOf(pInt.value), Integer.valueOf(pInt2.value), Integer.valueOf(i16), Integer.valueOf(this.f67525r1), Integer.valueOf(this.f67532x1), Integer.valueOf(this.f67534y1), this.f67533y0);
            return true;
        }
        m2.j("VideoView.MMVideoView", "calcDownloadRange ret is false, range[%d, %d] playTime[%d] playStatus[%d] cache[%d, %d] [%s]", Integer.valueOf(i28), Integer.valueOf(pInt2.value), Integer.valueOf(i16), Integer.valueOf(this.f67525r1), Integer.valueOf(this.f67532x1), Integer.valueOf(this.f67534y1), this.f67533y0);
        pInt2.value = pInt.value + this.C1.f9808b;
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public boolean a(double d16, boolean z16) {
        return j0((int) d16, z16);
    }

    public boolean a0(int i16) {
        if (this.f67524q1 == 3) {
            m2.j(this.f179439d, "checkCanPlay true, downloadStatus is download finish", null);
            return true;
        }
        int i17 = this.f67532x1;
        if (i17 - i16 <= 1 && i17 < this.f67527t1) {
            m2.j(this.f179439d, "checkCanPlay false, cachePlayTime is " + this.f67532x1 + ", playTime is " + i16 + ", MIN_CAN_PLAY_CACHE is 1, timeDuration is " + this.f67527t1, null);
            return false;
        }
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        try {
            if (this.f67526s1.b(i16, i16 + 1, pInt, pInt2)) {
                g0 g0Var = this.f67531x0;
                zG = g0Var != null ? g0Var.g(this.f67533y0, pInt.value, pInt2.value) : false;
                if (!zG) {
                    this.f67532x1 = i16;
                }
                m2.j(this.f179439d, "checkCanPlay ret is " + zG + ", cachePlayTime is " + this.f67532x1 + ", playTime is " + i16, null);
            } else {
                m2.j(this.f179439d, "checkCanPlay false, parser videoTimeToFilePos return false", null);
            }
        } catch (Exception e16) {
            m2.e(this.f179440e, "%s check video data error %s ", N(), e16.toString());
        }
        return zG;
    }

    public boolean b0(int i16) {
        boolean z16;
        int i17 = this.f67528u1;
        if (i17 == -1) {
            i17 = i16;
        }
        m2.j(this.f179440e, N() + " check timer playCurrPos " + i16 + " playTime " + i17 + " cachePlayTime " + this.f67532x1 + " timeDuration " + this.f67527t1 + " playStatus " + this.f67525r1 + " downloadStatus " + this.f67524q1 + " cdnMediaId " + this.f67533y0 + " isPrepareVideo[" + this.f67535z1 + "], isPrepared[" + this.E + "]", null);
        int i18 = this.f67524q1;
        if (i18 != 1) {
            if (i18 == 2) {
                m2.j(this.f179439d, "checkTimer, downloadStatus is download error, playCurrPos is " + i16, null);
                m2.s(this.f179440e, "%s download error.", N());
            } else {
                if (i18 == 3) {
                    m2.j(this.f179439d, "checkTimer, downloadStatus is download finish, playCurrPos is " + i16 + ", playTime is " + i17, null);
                    if (!this.E) {
                        if (this.f67525r1 == 5) {
                            this.f67525r1 = 1;
                        }
                        g0();
                        return true;
                    }
                    if (this.f67530w1) {
                        int i19 = this.f67528u1;
                        if (i19 != -1) {
                            j0(i19, true);
                            this.f67528u1 = -1;
                            this.f67530w1 = false;
                        } else {
                            this.f67530w1 = !play();
                        }
                    }
                    this.f67525r1 = 3;
                    W(i17);
                    return true;
                }
                m2.j(this.f179439d, "checkTimer, downloadStatus is default, playCurrPos is " + i16, null);
                m2.s(this.f179440e, "%s check time default.", N());
            }
            return false;
        }
        m2.j(this.f179439d, "checkTimer, downloadStatus is downloading, playCurrPos is " + i16 + ", playTime is " + i17, null);
        boolean zA0 = a0(i17);
        i3 i3Var = this.R;
        if (zA0) {
            if (this.f67535z1) {
                W(i17);
                m2.j(this.f179440e, "resumeByDataGain, playStatus:%s, isPlaying:%s, pauseByLoadData:%s", Integer.valueOf(this.f67525r1), Boolean.valueOf(this.f179449q.isPlaying()), Boolean.valueOf(this.f67530w1));
                if (this.f67530w1) {
                    boolean z17 = x8.f182599a;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    i3Var.f180430f = jCurrentTimeMillis;
                    long j16 = i3Var.f180429e;
                    if (j16 > 0) {
                        i3Var.f180431g += jCurrentTimeMillis - j16;
                    }
                    R();
                    m2.j(this.f179440e, "%s resume by data gain cdnMediaId %s", N(), this.f67533y0);
                    int i26 = this.f67528u1;
                    if (i26 != -1) {
                        j0(i26, this.f67529v1);
                        this.f67528u1 = -1;
                        this.f67530w1 = false;
                    } else {
                        this.f67530w1 = !play();
                    }
                    this.f67525r1 = 3;
                } else if (this.f67525r1 != 3 || !this.f179449q.isPlaying()) {
                    m2.j(this.f179440e, "%s start to play video playStatus[%d]", N(), Integer.valueOf(this.f67525r1));
                    this.f67525r1 = play() ? 3 : this.f67525r1;
                }
            } else {
                m2.j(this.f179440e, "%s prepare cdnMediaId [%s]", N(), this.f67533y0);
                if (this.f67525r1 == 5) {
                    this.f67525r1 = 1;
                }
                g0();
            }
            z16 = true;
        } else {
            this.f67530w1 = true;
            if (this.f67532x1 > 0) {
                m2.j(this.f179440e, "%s pause by load data cdnMediaId %s, playStatus %d", N(), this.f67533y0, Integer.valueOf(this.f67525r1));
                boolean z18 = x8.f182599a;
                i3Var.f180429e = System.currentTimeMillis();
                int i27 = this.f67525r1;
                if (i27 != 2 && i27 != 4) {
                    int i28 = this.f67534y1 + this.C1.f9807a;
                    this.f67534y1 = i28;
                    this.f67534y1 = Math.min(i28, 60);
                    i3Var.f180432h++;
                    this.f67525r1 = 4;
                }
                m2.j(this.f179440e, "%s pauseByDataBlock ", N());
                T();
                pause();
            } else if (this.f67528u1 == -1) {
                this.f67525r1 = 1;
            } else {
                this.f67525r1 = 2;
            }
            z16 = false;
        }
        W(i17);
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        if (!Z(i17, pInt, pInt2)) {
            N();
            m2.j("VideoView.MMVideoView", "%s can not calc download.", N());
        } else if (h0(pInt.value, pInt2.value, false)) {
            this.f67532x1 = Math.max(this.f67532x1, pInt2.value);
            return true;
        }
        return z16;
    }

    public f c0() {
        return new j();
    }

    public void d0() {
        if (x8.K0(this.T)) {
            return;
        }
        this.f67533y0 = "MMVideo_" + this.T.hashCode();
        String str = getRootPath() + "MMVideo_" + this.T.hashCode() + ".mp4";
        this.f67521l1 = str;
        w6.v(w6.s(str));
        m2.j(this.f179440e, "%s set video path [%s %s]", N(), this.f67533y0, this.f67521l1);
    }

    @Override // com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void e() {
        super.e();
        if (this.D1) {
            this.B1 = true;
            stop();
        }
    }

    public void e0(String str, long j16, long j17, String str2) {
        m2.j(this.f179439d, "onMoovReady", null);
        m2.j(this.f179440e, "%s deal moov ready moovPos %d, timeDuration %d, cdnMediaId %s", N(), Long.valueOf(j16), Integer.valueOf(this.f67527t1), this.f67533y0);
        if (this.f67527t1 != 0) {
            m2.s(this.f179440e, "moov had callback, do nothing.", null);
            return;
        }
        i3 i3Var = this.R;
        if (i3Var.f180437m == 0) {
            boolean z16 = x8.f182599a;
            i3Var.f180437m = System.currentTimeMillis();
        }
        try {
            f fVar = this.f67526s1;
            if (fVar == null) {
                m2.s(this.f179440e, "%s parser is null, thread is error.", N());
                return;
            }
            if (!fVar.a(this.f67521l1, j16)) {
                m2.s(this.f179440e, "%s mp4 parse moov error. cdnMediaId %s", N(), this.f67533y0);
                g0 g0Var = this.f67531x0;
                if (g0Var != null) {
                    g0Var.a(this.f67533y0, 0, -1);
                    return;
                }
                return;
            }
            this.f67527t1 = this.f67526s1.c();
            m2.j(this.f179440e, "%s mp4 parse moov success. duration %d cdnMediaId %s ", N(), Integer.valueOf(this.f67527t1), this.f67533y0);
            if (b0(0)) {
                g0();
            }
            if (this.f67528u1 == -1) {
                this.f67525r1 = 1;
            } else {
                this.f67525r1 = 2;
            }
        } catch (Exception e16) {
            m2.n(this.f179440e, e16, "%s deal moov ready error [%s]", N(), this.f67533y0);
        }
    }

    @Override // aw0.f0
    public void f(String str, long j16, long j17) {
        if (x8.D0(this.f67533y0, str)) {
            N();
        }
    }

    public void f0() {
        l0 l0Var = this.C1;
        l0Var.f9807a = 5;
        l0Var.f9808b = 2;
    }

    @Override // com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void g() throws IllegalStateException {
        super.g();
        m2.j(this.f179440e, "%s onUIResume stopDownloadByUiPause[%b] currTimeOnUiPause[%d] isPlayOnUiPause[%b]", N(), Boolean.valueOf(this.B1), Integer.valueOf(this.f179450r), Boolean.valueOf(this.f179451s));
        if (this.B1) {
            j0(this.f179450r, this.f179451s);
            return;
        }
        if (this.f179449q == null || !h.c(24)) {
            return;
        }
        w3 w3Var = this.f179449q;
        if (w3Var instanceof VideoPlayerTextureView) {
            ((VideoPlayerTextureView) w3Var).E();
        }
    }

    public void g0() {
        m2.j(this.f179439d, "prepareVideo and set video path to VideoPlayerTextureView", null);
        m2.o(this.f179440e, "%s prepareVideo", N());
        w3 w3Var = this.f179449q;
        if (w3Var != null) {
            this.f67535z1 = true;
            w3Var.setVideoPath(this.f67521l1);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public int getCacheTimeSec() {
        return this.f67524q1 == 3 ? getVideoDurationSec() : this.f67532x1;
    }

    public View getInnerVideoView() {
        Object obj = this.f179449q;
        if (obj instanceof VideoPlayerTextureView) {
            return (View) obj;
        }
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public String getMediaId() {
        return this.f67533y0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public int getReportIdkey() {
        return 100;
    }

    public final boolean h0(int i16, int i17, boolean z16) {
        g0 g0Var;
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        boolean zG = false;
        try {
            if (this.f67526s1.b(i16, i17, pInt, pInt2) && (g0Var = this.f67531x0) != null) {
                zG = g0Var.g(this.f67533y0, pInt.value, pInt2.value);
            }
        } catch (Exception e16) {
            m2.e(this.f179440e, "%s check video data error[%s] ", N(), e16.toString());
        }
        m2.j(this.f179439d, "requestVideoData ret is " + zG + ", cdnMediaId is " + this.f67533y0 + ", offset is " + pInt.value + ", length is " + pInt2.value + ", isRequestNow is " + this.A1 + ", isSeek is " + z16, null);
        if (zG) {
            N();
        } else {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f67533y0);
            sb6.append("_");
            sb6.append(pInt.value);
            sb6.append("_");
            sb6.append(pInt2.value);
            if (!this.A1 || z16) {
                this.A1 = true;
                g0 g0Var2 = this.f67531x0;
                if (g0Var2 != null) {
                    g0Var2.a(this.f67533y0, pInt.value, pInt2.value);
                }
            } else {
                N();
            }
        }
        return zG;
    }

    @Override // com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void i(boolean z16, String str, int i16) {
        super.i(z16, str, i16);
        d0();
    }

    public void i0() {
        this.f67528u1 = -1;
        this.f67532x1 = 0;
        this.f67527t1 = 0;
        this.f67525r1 = 0;
        this.f67524q1 = 0;
        this.f67530w1 = false;
        this.f67535z1 = false;
        this.A1 = false;
        l0 l0Var = this.C1;
        if (l0Var != null) {
            this.f67534y1 = l0Var.f9807a;
        }
    }

    public boolean j0(int i16, boolean z16) {
        int i17 = this.f67524q1;
        boolean z17 = true;
        if (i17 == 0) {
            m2.j(this.f179439d, "seekTo, downloadStatus is download default, isPrepared is " + L(), null);
            if (!L()) {
                if (this.D) {
                    this.A = z16;
                    this.f67529v1 = z16;
                    this.B = i16;
                    this.f67528u1 = i16;
                } else {
                    this.A = z16;
                    if (i16 > 0) {
                        this.B = i16;
                    } else {
                        this.B = this.f179450r;
                    }
                }
                start();
            }
        } else if (i17 == 1) {
            m2.j(this.f179439d, "seekTo, downloadStatus is downloading", null);
            this.f67525r1 = 2;
            PInt pInt = new PInt();
            PInt pInt2 = new PInt();
            Z(i16, pInt, pInt2);
            if (h0(pInt.value, pInt2.value, true)) {
                this.f67528u1 = -1;
                this.f67530w1 = false;
                this.f67532x1 = pInt2.value;
                this.f67525r1 = 3;
                super.a(i16, z16);
            } else {
                this.f67528u1 = i16;
                this.f67529v1 = z16;
                this.f67530w1 = true;
                m2.j(this.f179440e, "%s pauseByDataBlock ", N());
                T();
                pause();
                z17 = false;
            }
        } else if (i17 == 2) {
            m2.j(this.f179439d, "seekTo, downloadStatus is download error", null);
        } else if (i17 == 3) {
            m2.j(this.f179439d, "seekTo, downloadStatus is download finish", null);
            super.a(i16, z16);
        }
        m2.o(this.f179440e, "%s seek video time %d, download status %d playStatus %d", N(), Integer.valueOf(i16), Integer.valueOf(this.f67524q1), Integer.valueOf(this.f67525r1));
        return z17;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.u3
    public void l() {
    }

    public void n(String str, int i16) {
        if (!x8.D0(this.f67533y0, str) || this.f67524q1 == 3) {
            return;
        }
        m2.j(this.f179440e, "%s download finish [%d]", N(), Integer.valueOf(i16));
        if (i16 == 0) {
            this.f67524q1 = 3;
        }
        g1 g1Var = this.f67523p1;
        if (g1Var != null) {
            g1Var.q(this.f67521l1, this.f67525r1 > 0);
        }
        m2.j(this.f179439d, "onFinish, startTimer", null);
        U(true);
        this.A1 = false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        g0 g0Var;
        if (this.E1) {
            j0(0, true);
            Y();
        } else {
            super.onCompletion();
            String str = this.f67533y0;
            if (str != null && (g0Var = this.f67531x0) != null) {
                g0Var.d(str);
            }
            i0();
            w3 w3Var = this.f179449q;
            if (w3Var != null) {
                w3Var.stop();
            }
        }
        this.f67526s1.release();
    }

    public void onDataAvailable(String str, long j16, long j17) {
        this.A1 = false;
        if (j16 <= -1 || j17 <= -1) {
            m2.s(this.f179440e, "%s deal data available error offset[%d], length[%d]", N(), Long.valueOf(j16), Long.valueOf(j17));
            return;
        }
        if (x8.D0(this.f67533y0, str)) {
            try {
                this.f67532x1 = this.f67526s1.d((int) j16, (int) j17);
            } catch (Exception e16) {
                m2.e(this.f179440e, "%s deal data available file pos to video time error[%s] ", N(), e16.toString());
            }
            m2.j(this.f179440e, "%s deal data available. offset[%d] length[%d] cachePlayTime[%d]", N(), Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(this.f67532x1));
            m2.j(this.f179439d, "onDataAvailable, startTimer", null);
            U(true);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public boolean pause() {
        boolean zPause = super.pause();
        if (zPause) {
            this.A1 = false;
            this.f67525r1 = 4;
        }
        return zPause;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public boolean play() {
        boolean zPlay = super.play();
        if (zPlay) {
            this.f67525r1 = 3;
        }
        return zPlay;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.t3
    public void r(boolean z16) {
        super.r(z16);
        A();
    }

    public void setDownloadStatus(int i16) {
        this.f67524q1 = i16;
    }

    public void setFilepath(String str) {
        this.f67521l1 = str;
    }

    public void setIMMDownloadFinish(g1 g1Var) {
        this.f67523p1 = g1Var;
    }

    public void setIOnlineVideoProxy(g0 g0Var) {
        this.f67531x0 = g0Var;
        g0Var.b(this);
    }

    @Override // com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void setLoop(boolean z16) {
        this.E1 = z16;
    }

    public void setRootPath(String str) {
        this.f67522p0 = str;
    }

    @Override // com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void setScaleType(k1 k1Var) {
        w3 w3Var = this.f179449q;
        if (w3Var instanceof VideoPlayerTextureView) {
            ((VideoPlayerTextureView) w3Var).setScaleType(k1Var);
            F(600L, getReportIdkey() + 14, 1L, false);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void start() {
        m2.j(this.f179440e, "%s start cdnMediaId[%s] timeDuration[%d]", N(), this.f67533y0, Integer.valueOf(this.f67527t1));
        w3 w3Var = this.f179449q;
        if (w3Var != null) {
            if (x8.K0(w3Var.getF164603m())) {
                T();
                this.D1 = true;
                this.f67527t1 = 0;
                this.f67524q1 = 1;
                g0 g0Var = this.f67531x0;
                if (g0Var != null) {
                    g0Var.c(this.f67533y0, this.f67521l1, this.T);
                    this.f67531x0.b(this);
                }
                Q();
            } else {
                play();
            }
            F(600L, getReportIdkey() + 1, 1L, false);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void stop() {
        g0 g0Var = this.f67531x0;
        if (g0Var != null) {
            g0Var.d(this.f67533y0);
        }
        i0();
        super.stop();
        this.f67526s1.release();
    }

    @Override // com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public w3 y(Context context) {
        this.f179458z = 1;
        VideoPlayerTextureView videoPlayerTextureView = new VideoPlayerTextureView(context, null);
        videoPlayerTextureView.setNeedResetExtractor(true);
        return videoPlayerTextureView;
    }

    public MMVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f67524q1 = 0;
        this.f67525r1 = 0;
        this.f67532x1 = 0;
        this.f67535z1 = false;
        this.A1 = false;
        this.B1 = false;
        this.D1 = false;
        this.F1 = new e4(new k0(this), true);
    }

    public MMVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f67524q1 = 0;
        this.f67525r1 = 0;
        this.f67532x1 = 0;
        this.f67535z1 = false;
        this.A1 = false;
        this.B1 = false;
        this.D1 = false;
        this.F1 = new e4(new k0(this), true);
    }

    public MMVideoView(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        this.f67524q1 = 0;
        this.f67525r1 = 0;
        this.f67532x1 = 0;
        this.f67535z1 = false;
        this.A1 = false;
        this.B1 = false;
        this.D1 = false;
        this.F1 = new e4(new k0(this), true);
    }
}
