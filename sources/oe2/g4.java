package oe2;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.finder.video.FinderVideoView;
import java.util.concurrent.atomic.AtomicBoolean;
import xm2.oa;

/* loaded from: classes4.dex */
public final class g4 implements dm.m {

    /* renamed from: d, reason: collision with root package name */
    public final oa f318949d;

    /* renamed from: e, reason: collision with root package name */
    public final aw0.f0 f318950e;

    /* renamed from: f, reason: collision with root package name */
    public final p4 f318951f;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f318952g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f318953h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n4 f318954i;

    public g4(n4 n4Var, oa oaVar, aw0.f0 f0Var, p4 video, AtomicBoolean isStopped, Object lock) {
        kotlin.jvm.internal.o.g(video, "video");
        kotlin.jvm.internal.o.g(isStopped, "isStopped");
        kotlin.jvm.internal.o.g(lock, "lock");
        this.f318954i = n4Var;
        this.f318949d = oaVar;
        this.f318950e = f0Var;
        this.f318951f = video;
        this.f318952g = isStopped;
        this.f318953h = lock;
    }

    @Override // dm.m
    public void e(String mediaId, int i16, dm.g gVar) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        Object obj = this.f318953h;
        n4 n4Var = this.f318954i;
        synchronized (obj) {
            if (!this.f318952g.get()) {
                if (gVar != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoDownloader", "[onFinish] mediaId=" + mediaId + " ret=" + i16 + " fileLength=" + gVar.field_fileLength + " sceneResult=" + gVar.field_retCode + " videoFormat:" + gVar.field_videoFormat + " videoFlag=" + gVar.field_videoFlag, null);
                    if (!n4.f319020c.a(mediaId)) {
                        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                    dl2.w wVar = dl2.w.f214876a;
                    String profile = gVar.f214935m;
                    kotlin.jvm.internal.o.f(profile, "profile");
                    wVar.l(mediaId, profile);
                    long j16 = gVar.field_fileLength;
                    wVar.n(mediaId, j16, j16, 3);
                    n4Var.a(new c4(this, mediaId, i16, gVar));
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.VideoDownloader", "sceneResult is null! mediaId=" + mediaId + " ret=" + i16, null);
                    n4Var.a(new d4(this, mediaId, i16, gVar));
                }
            }
        }
    }

    @Override // dm.m
    public void f(String mediaId, long j16, long j17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        Object obj = this.f318953h;
        n4 n4Var = this.f318954i;
        synchronized (obj) {
            if (!this.f318952g.get()) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoDownloader", "[onProgress] mediaId=" + mediaId + " offset=" + j16 + " total=" + j17, null);
                dl2.w.f214876a.n(mediaId, j16, j17, 1);
                n4Var.a(new f4(this, mediaId, j16, j17));
            }
        }
    }

    @Override // dm.m
    public void onDataAvailable(String mediaId, long j16, long j17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        Object obj = this.f318953h;
        n4 n4Var = this.f318954i;
        synchronized (obj) {
            if (!this.f318952g.get()) {
                n4Var.a(new b4(this, mediaId, j16, j17));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoDownloader", "[onDataAvailable] mediaId=" + mediaId + " offset=" + j16 + " total=" + j17, null);
    }

    @Override // dm.m
    public void onM3U8Ready(String mediaId, String str) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
    }

    @Override // dm.m
    public void onMoovReady(String mediaId, long j16, long j17, CdnLogic.VideoInfo info) {
        boolean zA;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(info, "info");
        Object obj = this.f318953h;
        n4 n4Var = this.f318954i;
        synchronized (obj) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoDownloader", "[onMoovReady] mediaId=" + mediaId + " offset=" + j16 + " total=" + j17 + " fileFormat=[" + this.f318951f.g() + "=>" + info.svrFlag + "]} isHasStop=" + this.f318952g.get(), null);
            if (!this.f318952g.get()) {
                kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                aw0.f0 f0Var = this.f318950e;
                if (f0Var instanceof FinderVideoView) {
                    FinderVideoView finderVideoView = (FinderVideoView) f0Var;
                    ez0.f fVar = finderVideoView.f67526s1;
                    if (fVar == null) {
                        com.tencent.mm.sdk.platformtools.m2.s(finderVideoView.f179440e, "%s parser is null, thread is error.", finderVideoView.N());
                        zA = false;
                    } else {
                        zA = fVar.a(finderVideoView.f67521l1, j16);
                    }
                    c0Var.f292771d = zA;
                }
                dl2.w wVar = dl2.w.f214876a;
                boolean z16 = dl2.w.c(wVar, mediaId, false, false, false, 14, null).field_moovReady ? false : true;
                String str = info.svrFlag;
                if (str == null) {
                    str = "";
                }
                wVar.k(mediaId, str);
                n4Var.a(new e4(this, mediaId, j16, j17, c0Var, z16));
            }
        }
    }
}
