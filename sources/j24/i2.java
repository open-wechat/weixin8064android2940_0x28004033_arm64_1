package j24;

import com.tencent.mm.autogen.mmdata.rpt.StoryPreviewReportStruct;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.api.ITPPlayer;
import java.util.Map;
import nt0.kc;

/* loaded from: classes4.dex */
public final class i2 implements com.tencent.mm.pluginsdk.ui.h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f276326d;

    public i2(j2 j2Var) {
        this.f276326d = j2Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        j2 j2Var = this.f276326d;
        j2Var.getClass();
        m2.j("MicroMsg.Gallery.StoryVideoViewMgr", "videoViewCallback onVideoEnded: " + str + ", meidiaId:" + str2, null);
        StoryPreviewReportStruct storyPreviewReportStruct = d24.d.f207630d;
        storyPreviewReportStruct.f58012s = storyPreviewReportStruct.f58012s + 1;
        z14.h hVar = j2Var.f276336f;
        if (hVar == null || !d24.b.f207609a.a()) {
            return;
        }
        long j16 = hVar.f441076b;
        Long lValueOf = Long.valueOf(j16);
        Map map = d24.b.f207611c;
        if (map.containsKey(lValueOf)) {
            s.e.a(map.get(Long.valueOf(j16)));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        bool.booleanValue();
        j2 j2Var = this.f276326d;
        j2Var.getClass();
        m2.j("MicroMsg.Gallery.StoryVideoViewMgr", "videoViewCallback onVideoWaiting: " + str + ", meidiaId:" + str2, null);
        z14.h hVar = j2Var.f276336f;
        if (hVar != null) {
            long j16 = d24.c.f207619d;
            long j17 = hVar.f441076b;
            if (j16 > 0 && j17 != 0 && j17 == 0 && d24.c.f207618c <= 0 && d24.c.f207617b > 0) {
                d24.c.f207626k = true;
            }
            if (d24.b.f207609a.a()) {
                Long lValueOf = Long.valueOf(j17);
                Map map = d24.b.f207611c;
                if (map.containsKey(lValueOf)) {
                    s.e.a(map.get(Long.valueOf(j17)));
                }
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        j2 j2Var = this.f276326d;
        j2Var.getClass();
        m2.j("MicroMsg.Gallery.StoryVideoViewMgr", "videoViewCallback onGetVideoSize: " + str + ", " + j2Var.f276334d + ", meidiaId:" + str2, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        this.f276326d.getClass();
        m2.j("MicroMsg.Gallery.StoryVideoViewMgr", "videoViewCallback onError: " + str + ", meidiaId:" + str2 + ", errorMsg:" + str3 + ", what:" + i16 + ", extra:" + i17, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        j2 j2Var = this.f276326d;
        j2Var.getClass();
        StringBuilder sb6 = new StringBuilder("videoViewCallback onVideoWaitingEnd: ");
        sb6.append(str);
        sb6.append(' ');
        StoryVideoView storyVideoView = j2Var.f276331a;
        sb6.append(storyVideoView != null ? storyVideoView.getSessionId() : null);
        sb6.append(", ");
        sb6.append(j2Var.f276334d);
        sb6.append(", meidiaId:");
        sb6.append(str2);
        sb6.append(", isVideoPause:false");
        m2.j("MicroMsg.Gallery.StoryVideoViewMgr", sb6.toString(), null);
        wk5.i0.o(str, j2Var.f276334d, false, 2, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        this.f276326d.getClass();
        m2.j("MicroMsg.Gallery.StoryVideoViewMgr", "videoViewCallback onVideoPause: " + str + ", meidiaId:" + str2, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        this.f276326d.getClass();
        m2.j("MicroMsg.Gallery.StoryVideoViewMgr", "onVideoFirstFrameDraw: " + str + ", meidiaId:" + str2, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        j2 j2Var = this.f276326d;
        j2Var.getClass();
        StringBuilder sb6 = new StringBuilder("videoViewCallback onVideoPlay: ");
        sb6.append(str);
        sb6.append(' ');
        StoryVideoView storyVideoView = j2Var.f276331a;
        sb6.append(storyVideoView != null ? storyVideoView.getSessionId() : null);
        sb6.append(", ");
        sb6.append(j2Var.f276334d);
        sb6.append(", meidiaId:");
        sb6.append(str2);
        sb6.append(", isVideoPause:false");
        m2.j("MicroMsg.Gallery.StoryVideoViewMgr", sb6.toString(), null);
        wk5.i0.o(str, j2Var.f276334d, false, 2, null);
        z14.h hVar = j2Var.f276336f;
        if (hVar != null) {
            long j16 = d24.c.f207619d;
            long j17 = hVar.f441076b;
            if (j16 > 0) {
                long j18 = d24.c.f207618c;
                long j19 = d24.c.f207617b;
                if (j17 != 0 && j17 == 0 && j18 <= 0 && j19 > 0) {
                    boolean z16 = x8.f182599a;
                    d24.c.f207618c = System.currentTimeMillis() - j19;
                    d24.c.f207624i = System.currentTimeMillis();
                    m2.j("MicroMsg.StoryBrowseIDKeyStat", "canPlay " + d24.c.f207618c, null);
                    d24.c.f207626k = false;
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var.B(988L, 34L, d24.c.f207618c);
                    g0Var.B(988L, 35L, 1L);
                    g0Var.B(988L, 71L, d24.c.f207618c);
                    g0Var.B(988L, 70L, 1L);
                    if (w4.y(a3.f181960a) || w4.q(a3.f181960a)) {
                        g0Var.B(988L, 73L, d24.c.f207618c);
                        g0Var.B(988L, 72L, 1L);
                    }
                    long j26 = d24.c.f207618c;
                    if (j26 <= 400) {
                        g0Var.B(988L, 100L, j26);
                    } else if (j26 <= 800) {
                        g0Var.B(988L, 101L, j26);
                    } else if (j26 <= 1600) {
                        g0Var.B(988L, 102L, j26);
                    } else if (j26 <= 3200) {
                        g0Var.B(988L, 103L, j26);
                    } else if (j26 <= 5000) {
                        g0Var.B(988L, 104L, j26);
                    } else {
                        g0Var.B(988L, 105L, j26);
                    }
                }
            }
            if (d24.b.f207609a.a()) {
                Long lValueOf = Long.valueOf(j17);
                Map map = d24.b.f207611c;
                map.containsKey(lValueOf);
                s.e.a(map.get(Long.valueOf(j17)));
                if (j17 == d24.b.f207610b && map.containsKey(Long.valueOf(j17))) {
                    s.e.a(map.get(Long.valueOf(j17)));
                }
            }
            u1 u1Var = u1.f276415a;
            if (u1.f276429o != j17) {
                u1.f276429o = j17;
                if (u1.f276417c != 0) {
                    o1 o1Var = u1.f276425k;
                    if (o1Var != null) {
                        m2.j("MicroMsg.GroupData.StoryVideoPreloadMgr", "resetWalk", null);
                        o1Var.f276374e = o1Var.f276370a;
                        o1Var.f276375f = o1Var.f276371b;
                        o1Var.f276376g = 0;
                    }
                    u1Var.m(true);
                }
            }
            String username = hVar.f441078d;
            kotlin.jvm.internal.o.g(username, "username");
            e24.g gVarG = v14.w.f377876t.g();
            e24.f fVarS0 = gVarG.S0(username);
            boolean zY0 = fVarS0.y0();
            long j27 = fVarS0.field_readId;
            long j28 = fVarS0.field_syncId;
            if (j27 == j28) {
                return;
            }
            fVarS0.field_readId = j28;
            fVarS0.field_readTime = kc.c();
            boolean zG1 = gVarG.g1(fVarS0);
            boolean zY02 = fVarS0.y0();
            if (zG1 && zY0 && !zY02) {
                gVarG.doNotify("notify_story_read", 1, fVarS0);
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        this.f276326d.getClass();
        m2.j("MicroMsg.Gallery.StoryVideoViewMgr", "videoViewCallback onPrepared: " + str + ", meidiaId:" + str2, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }
}
