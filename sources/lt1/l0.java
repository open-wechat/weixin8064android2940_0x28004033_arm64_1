package lt1;

import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.eggspring.ui.SpringEggVideoView;
import com.tencent.mm.pluginsdk.ui.g1;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.ITPPlayer;
import gb0.e1;
import hb0.n0;
import hu0.w2;

/* loaded from: classes4.dex */
public final class l0 implements h1, g1, aw0.g0, dm.m {

    /* renamed from: d, reason: collision with root package name */
    public final SpringEggVideoView f300361d;

    /* renamed from: e, reason: collision with root package name */
    public final z f300362e;

    /* renamed from: f, reason: collision with root package name */
    public aw0.f0 f300363f;

    /* renamed from: g, reason: collision with root package name */
    public String f300364g;

    /* renamed from: h, reason: collision with root package name */
    public final Handler f300365h;

    /* renamed from: i, reason: collision with root package name */
    public long f300366i;

    /* renamed from: m, reason: collision with root package name */
    public long f300367m;

    /* renamed from: n, reason: collision with root package name */
    public int f300368n;

    /* renamed from: o, reason: collision with root package name */
    public long f300369o;

    public l0(SpringEggVideoView videoView, z viewBinding, String url) {
        kotlin.jvm.internal.o.g(videoView, "videoView");
        kotlin.jvm.internal.o.g(viewBinding, "viewBinding");
        kotlin.jvm.internal.o.g(url, "url");
        this.f300361d = videoView;
        this.f300362e = viewBinding;
        this.f300365h = new Handler(Looper.getMainLooper());
        videoView.setLoop(true);
        videoView.setIMMVideoViewCallback(this);
        videoView.setIMMDownloadFinish(this);
        videoView.setIOnlineVideoProxy(this);
        videoView.i(false, url, 0);
        videoView.setFilepath(dz.a.f217038f + "MMVideo_" + url.hashCode() + ".mp4.temp");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        m2.j("MicroMsg.VideoController", "onVideoEnded!!! mediaId[%s].", str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        bool.booleanValue();
        m2.j("MicroMsg.VideoController", "onVideoWaiting!!! mediaId[%s].", str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        m2.j("MicroMsg.VideoController", "onGetVideoSize!!! mediaId[%s].", str2);
        z zVar = this.f300362e;
        Resources resources = zVar.f300403p.getResources();
        ViewGroup.LayoutParams layoutParams = zVar.f300403p.getLayoutParams();
        if (i16 < i17) {
            layoutParams.width = resources.getDimensionPixelSize(R.dimen.f36970px);
            layoutParams.height = resources.getDimensionPixelSize(R.dimen.f36968pv);
        } else {
            layoutParams.height = resources.getDimensionPixelSize(R.dimen.f36970px);
            layoutParams.width = resources.getDimensionPixelSize(R.dimen.f36968pv);
        }
        zVar.f300403p.requestLayout();
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        m2.j("MicroMsg.VideoController", "onError!!! mediaId[%s] errorMsg[%s].", str2, str3);
        z zVar = this.f300362e;
        zVar.f300404q.setVisibility(0);
        this.f300361d.setVisibility(8);
        zVar.f300409v.setVisibility(8);
        long j16 = this.f300367m;
        long j17 = this.f300366i;
        boolean z16 = x8.f182599a;
        this.f300367m = j16 + (System.currentTimeMillis() - j17);
        this.f300366i = 0L;
    }

    @Override // aw0.g0
    public void a(String str, int i16, int i17) {
        String str2 = this.f300364g;
        if (str2 == null || !kotlin.jvm.internal.o.b(str2, str)) {
            return;
        }
        m2.s("MicroMsg.VideoController", "requestVideoData offset=" + i16 + ", length=" + i17, null);
        ((e1) ((n0) bv4.n0.c(n0.class))).getClass();
        aw0.m2.ga().n(str, i16, i17, 0);
    }

    @Override // aw0.g0
    public void b(aw0.f0 f0Var) {
        this.f300363f = f0Var;
    }

    @Override // aw0.g0
    public void c(String mediaId, String path, String url) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(url, "url");
        this.f300364g = mediaId;
        if (w6.k(dz.a.f217038f + "MMVideo_" + url.hashCode() + ".mp4")) {
            e(mediaId, 0, null);
            return;
        }
        ((e1) ((n0) bv4.n0.c(n0.class))).getClass();
        w2 w2VarGa = aw0.m2.ga();
        dm.n nVar = new dm.n();
        nVar.field_mediaId = mediaId;
        nVar.D1 = url;
        nVar.f214980y1 = 1;
        nVar.W = 5;
        nVar.Z = 3;
        nVar.field_fullpath = path;
        nVar.T1 = this;
        w2VarGa.d(nVar, false);
    }

    @Override // aw0.g0
    public void d(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        m2.s("MicroMsg.VideoController", "stop ".concat(mediaId), null);
        String str = this.f300364g;
        if (str == null || !kotlin.jvm.internal.o.b(str, mediaId)) {
            return;
        }
        ((e1) ((n0) bv4.n0.c(n0.class))).getClass();
        aw0.m2.ga().f(mediaId, null);
    }

    @Override // dm.m
    public void e(String mediaId, int i16, dm.g gVar) {
        String str;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        m2.j("MicroMsg.VideoController", "onFinish!!! mediaId[%s].", mediaId);
        if (this.f300363f == null || (str = this.f300364g) == null || !kotlin.jvm.internal.o.b(str, mediaId)) {
            return;
        }
        this.f300365h.post(new i0(this, mediaId, i16));
    }

    @Override // dm.m
    public void f(String mediaId, long j16, long j17) {
        String str;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        m2.j("MicroMsg.VideoController", "onProgress!!! mediaId[%s] offset[%s] length[%s].", mediaId, Long.valueOf(j16), Long.valueOf(j17));
        if (this.f300363f == null || (str = this.f300364g) == null || !kotlin.jvm.internal.o.b(str, mediaId)) {
            return;
        }
        this.f300365h.post(new k0(this, mediaId, j16, j17));
    }

    @Override // aw0.g0
    public boolean g(String str, int i16, int i17) {
        m2.j("MicroMsg.VideoController", "isVideoDataAvailable!!! mediaId[%s] offset[%s] length[%s].", str, Integer.valueOf(i16), Integer.valueOf(i17));
        String str2 = this.f300364g;
        if (str2 == null || !kotlin.jvm.internal.o.b(str2, str)) {
            return false;
        }
        ((e1) ((n0) bv4.n0.c(n0.class))).getClass();
        return aw0.m2.ga().m(str, i16, i17);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        m2.j("MicroMsg.VideoController", "onVideoWaitingEnd!!! mediaId[%s].", str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        m2.j("MicroMsg.VideoController", "onVideoPause!!! mediaId[%s].", str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        m2.j("MicroMsg.VideoController", "onVideoFirstFrameDraw!!! mediaId[%s].", str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        m2.j("MicroMsg.VideoController", "onVideoPlay!!! mediaId[%s], duration[%s].", str2, Integer.valueOf(this.f300361d.getVideoDurationSec()));
        this.f300368n++;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        m2.j("MicroMsg.VideoController", "onPrepared!!! mediaId[%s].", str2);
        boolean z16 = x8.f182599a;
        this.f300366i = System.currentTimeMillis();
        this.f300369o = this.f300361d.getVideoDurationSec() * 1000;
        this.f300362e.f300404q.setVisibility(8);
    }

    @Override // dm.m
    public void onDataAvailable(String mediaId, long j16, long j17) {
        String str;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        m2.j("MicroMsg.VideoController", "onDataAvailable!!! mediaId[%s] offset[%s] length[%s].", mediaId, Long.valueOf(j16), Long.valueOf(j17));
        if (this.f300363f == null || (str = this.f300364g) == null || !kotlin.jvm.internal.o.b(str, mediaId)) {
            return;
        }
        this.f300365h.post(new h0(this, mediaId, j16, j17));
    }

    @Override // dm.m
    public void onM3U8Ready(String str, String str2) {
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        String str2;
        m2.j("MicroMsg.VideoController", "onMoovReady!!! mediaId[%s] offset[%s] length[%s].", str, Long.valueOf(j16), Long.valueOf(j17));
        if (this.f300363f == null || (str2 = this.f300364g) == null || !kotlin.jvm.internal.o.b(str2, str)) {
            return;
        }
        this.f300365h.post(new j0(this, str, j16, j17, videoInfo));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.g1
    public void q(String str, boolean z16) {
        if (str != null) {
            String strR = wk5.i0.r(str, ".temp", "", false);
            if (w6.k(strR) || !wk5.i0.l(str, ".temp", false)) {
                return;
            }
            w6.c(str, strR);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }
}
