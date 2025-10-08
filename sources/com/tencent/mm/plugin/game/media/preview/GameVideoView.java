package com.tencent.mm.plugin.game.media.preview;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.game.commlib.util.l;
import com.tencent.mm.plugin.game.commlib.util.m;
import com.tencent.mm.pluginsdk.ui.AbstractVideoView;
import com.tencent.mm.pluginsdk.ui.f1;
import com.tencent.mm.pluginsdk.ui.g1;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.pluginsdk.ui.i1;
import com.tencent.mm.pluginsdk.ui.j1;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.l1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.vfs.w6;
import java.util.HashSet;
import java.util.Set;
import nt0.i;
import tv2.d0;
import tv2.e0;
import tv2.f0;
import tv2.g;
import tv2.g0;
import tv2.h0;
import tv2.i0;
import tv2.j0;

/* loaded from: classes4.dex */
public class GameVideoView extends RelativeLayout implements l1 {
    public static final Set A = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public Context f131702d;

    /* renamed from: e, reason: collision with root package name */
    public l1 f131703e;

    /* renamed from: f, reason: collision with root package name */
    public k1 f131704f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f131705g;

    /* renamed from: h, reason: collision with root package name */
    public float f131706h;

    /* renamed from: i, reason: collision with root package name */
    public int f131707i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f131708m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f131709n;

    /* renamed from: o, reason: collision with root package name */
    public String f131710o;

    /* renamed from: p, reason: collision with root package name */
    public int f131711p;

    /* renamed from: q, reason: collision with root package name */
    public f1 f131712q;

    /* renamed from: r, reason: collision with root package name */
    public i f131713r;

    /* renamed from: s, reason: collision with root package name */
    public i0 f131714s;

    /* renamed from: t, reason: collision with root package name */
    public j0 f131715t;

    /* renamed from: u, reason: collision with root package name */
    public g f131716u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f131717v;

    /* renamed from: w, reason: collision with root package name */
    public final g1 f131718w;

    /* renamed from: x, reason: collision with root package name */
    public final i1 f131719x;

    /* renamed from: y, reason: collision with root package name */
    public final nt0.g f131720y;

    /* renamed from: z, reason: collision with root package name */
    public h1 f131721z;

    public GameVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f131704f = k1.CONTAIN;
        this.f131705g = false;
        this.f131706h = -1.0f;
        this.f131711p = 0;
        this.f131717v = true;
        this.f131718w = new e0(this);
        this.f131719x = new f0(this);
        this.f131720y = new g0(this);
        this.f131721z = new h0(this);
        this.f131702d = getContext();
        this.f131713r = new i();
    }

    public static String getRootPath() {
        return m.b(l.ONE_WEEK) + "haowan/";
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean a(double d16, boolean z16) {
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            return l1Var.a(d16, z16);
        }
        return false;
    }

    public final l1 b() {
        GameMMVideoView gameMMVideoView = new GameMMVideoView(this.f131702d);
        gameMMVideoView.setReporter(this.f131719x);
        gameMMVideoView.setIMMVideoViewCallback(this.f131721z);
        gameMMVideoView.setIMMDownloadFinish(this.f131718w);
        String rootPath = getRootPath();
        w6.v(rootPath);
        gameMMVideoView.setRootPath(rootPath);
        gameMMVideoView.setLoop(this.f131717v);
        g gVar = new g(gameMMVideoView);
        this.f131716u = gVar;
        gameMMVideoView.setIOnlineVideoProxy(gVar);
        return gameMMVideoView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void c() {
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            ((AbstractVideoView) l1Var).c();
        }
        this.f131713r.a();
        setKeepScreenOn(false);
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean d(float f16) {
        if (f16 <= 0.0f) {
            return false;
        }
        this.f131706h = f16;
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            return l1Var.d(f16);
        }
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void e() {
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            this.f131711p = l1Var.getCurrPosSec();
            this.f131703e.e();
        }
        this.f131713r.a();
        setKeepScreenOn(false);
    }

    public final String f(String str) {
        return getRootPath() + "MMVideo_" + str.hashCode() + ".mp4";
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void g() {
        boolean z16;
        l1 l1Var;
        String strF;
        if (this.f131703e instanceof GameMMVideoView) {
            if (w6.k(this.f131710o)) {
                strF = this.f131710o;
            } else {
                if (w6.k(f(this.f131710o))) {
                    strF = f(this.f131710o);
                }
                z16 = false;
            }
            this.f131703e.stop();
            i(this.f131708m, strF, this.f131707i);
            z16 = true;
            this.f131703e.a(this.f131711p, true);
            m2.j("MicroMsg.Haowan.GameVideoView", "change to local video. currPosSec:%d", Integer.valueOf(this.f131711p));
            x3.i(new d0(this), 1000L);
        } else {
            z16 = false;
        }
        if (z16 || (l1Var = this.f131703e) == null) {
            return;
        }
        l1Var.g();
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getCacheTimeSec() {
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            return l1Var.getCacheTimeSec();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getCurrPosMs() {
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            return l1Var.getCurrPosMs();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getCurrPosSec() {
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            return l1Var.getCurrPosSec();
        }
        return 0;
    }

    public String getFilePath() {
        l1 l1Var = this.f131703e;
        return l1Var instanceof GameMMVideoView ? ((GameMMVideoView) l1Var).getFilePath() : this.f131710o;
    }

    public String getLocalPath() {
        return this.f131709n ? this.f131710o : f(this.f131710o);
    }

    public String getMediaId() {
        l1 l1Var = this.f131703e;
        if (l1Var instanceof GameMMVideoView) {
            return ((GameMMVideoView) l1Var).getMediaId();
        }
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getPlayerType() {
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            return l1Var.getPlayerType();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getVideoDurationSec() {
        l1 l1Var = this.f131703e;
        return l1Var != null ? l1Var.getVideoDurationSec() : this.f131707i;
    }

    public final String h(String str) {
        return getRootPath() + "MMVideo_" + str.hashCode() + ".mp4.temp";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.pluginsdk.ui.l1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(boolean r5, java.lang.String r6, int r7) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.media.preview.GameVideoView.i(boolean, java.lang.String, int):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean isPlaying() {
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            return l1Var.isPlaying();
        }
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean j() {
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            return l1Var.j();
        }
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean pause() {
        if (this.f131703e == null) {
            return false;
        }
        setKeepScreenOn(false);
        this.f131713r.a();
        return this.f131703e.pause();
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public boolean play() {
        if (this.f131703e == null) {
            return false;
        }
        setKeepScreenOn(true);
        this.f131713r.c(this.f131720y);
        return this.f131703e.play();
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setCover(Bitmap bitmap) {
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            l1Var.setCover(bitmap);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setFullDirection(int i16) {
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            l1Var.setFullDirection(i16);
        }
    }

    public void setIMMVideoViewCallback(h1 h1Var) {
        if (h1Var != null) {
            this.f131721z = h1Var;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setIsShowBasicControls(boolean z16) {
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            l1Var.setIsShowBasicControls(z16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setLoop(boolean z16) {
        this.f131717v = z16;
        this.f131703e.setLoop(z16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setLoopCompletionCallback(j1 j1Var) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setMute(boolean z16) {
        this.f131705g = z16;
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            l1Var.setMute(z16);
        }
    }

    public void setPlayerListener(j0 j0Var) {
        this.f131715t = j0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setScaleType(k1 k1Var) {
        this.f131704f = k1Var;
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            l1Var.setScaleType(k1Var);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setVideoFooterView(f1 f1Var) {
        this.f131712q = f1Var;
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            l1Var.setVideoFooterView(f1Var);
        }
    }

    public void setVideoPreparedListener(i0 i0Var) {
        this.f131714s = i0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void start() {
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            l1Var.start();
            setKeepScreenOn(true);
            this.f131713r.c(this.f131720y);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void stop() {
        l1 l1Var = this.f131703e;
        if (l1Var != null) {
            l1Var.stop();
            this.f131713r.a();
            setKeepScreenOn(false);
        }
    }

    public GameVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f131704f = k1.CONTAIN;
        this.f131705g = false;
        this.f131706h = -1.0f;
        this.f131711p = 0;
        this.f131717v = true;
        this.f131718w = new e0(this);
        this.f131719x = new f0(this);
        this.f131720y = new g0(this);
        this.f131721z = new h0(this);
        this.f131702d = getContext();
        this.f131713r = new i();
    }
}
