package xm2;

import android.content.Context;
import android.util.Size;
import android.view.View;
import com.tencent.mm.autogen.events.FeedMegaVideoAnimPlayEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderVideoPlayerSizeMonitorStruct;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderCropVideoView;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderInterceptHorizontalLinearLayout;
import com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.FinderFeedBubbleTipsLayout;
import java.util.Iterator;
import nt0.kc;
import wq4.h24;
import wq4.q04;

/* loaded from: classes2.dex */
public final class a8 implements u8 {

    /* renamed from: d, reason: collision with root package name */
    public final float f424818d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f424819e;

    public a8(FinderVideoLayout finderVideoLayout) {
        this.f424819e = finderVideoLayout;
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        a20 a20Var = a20.f118939a;
        this.f424818d = ((Number) ((o32.g) ((oh5.n) a20.f119162od).getValue()).p()).floatValue();
    }

    @Override // xm2.pa
    public void A(ha haVar, b74.a aVar) {
        if (haVar != null) {
            dl2.w wVar = dl2.w.f214876a;
            sf2.d3 d3VarC = dl2.w.c(wVar, haVar.f424937c, false, false, false, 14, null);
            if (!d3VarC.field_hasPlayed) {
                d3VarC.field_hasPlayed = true;
                String field_mediaId = d3VarC.field_mediaId;
                kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
                sf2.d3 d3VarC2 = dl2.w.c(wVar, field_mediaId, false, false, false, 14, null);
                d3VarC2.field_hasPlayed = true;
                wVar.i(field_mediaId, d3VarC2, false);
            }
            g42.g videoPlayBehavior = this.f424819e.getVideoPlayBehavior();
            if (videoPlayBehavior != null) {
                long id6 = haVar.f424940f.getId();
                oe2.s4 video = haVar.f424939e;
                kotlin.jvm.internal.o.g(video, "video");
                g42.f fVar = new g42.f(6);
                fVar.f236022j = id6;
                fVar.f236018f = haVar.f424938d;
                fVar.f236019g = video;
                fVar.f236034v = aVar;
                ((g42.h) videoPlayBehavior).f236039a.a(fVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6, types: [android.view.View] */
    @Override // xm2.pa
    public void C(q04 q04Var, long j16) {
        gn2.m videoScaleCleanHelper;
        Size size;
        FinderVideoLayout finderVideoLayout = this.f424819e;
        m7 playInfo = finderVideoLayout.getPlayInfo();
        if (playInfo != null) {
            fk2.g5 g5Var = fk2.g5.f230342a;
            oe2.p4 p4Var = playInfo.f425063c;
            String string = p4Var.f319079e.getString(9);
            if (string == null) {
                string = "";
            }
            g5Var.a(string, true);
            finderVideoLayout.i2("", playInfo.f425062b);
            g42.g videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior();
            if (videoPlayBehavior != null) {
                long expectId = playInfo.f425061a.getExpectId();
                q04 q04Var2 = p4Var.f319079e;
                g42.f fVar = new g42.f(12);
                fVar.f236018f = q04Var2;
                fVar.f236022j = expectId;
                fVar.f236019g = p4Var;
                fVar.f236032t = j16;
                ((g42.h) videoPlayBehavior).f236039a.a(fVar);
            }
            Object videoView = finderVideoLayout.getVideoView();
            FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof View ? (View) videoView : null;
            if (finderThumbPlayerProxy == null || (videoScaleCleanHelper = finderVideoLayout.getVideoScaleCleanHelper()) == null || !((Boolean) ((o32.g) ((oh5.n) a20.f119311yc).getValue()).p()).booleanValue() || videoScaleCleanHelper.e() == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderVideoScaleCleanUIC", "onFirstFrameRender", null);
            videoScaleCleanHelper.f254695k = true;
            Context context = videoScaleCleanHelper.f254685a.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            videoScaleCleanHelper.f254686b = new gn2.o(context);
            FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE = videoScaleCleanHelper.e();
            if (finderFeedBubbleTipsLayoutE != null) {
                finderFeedBubbleTipsLayoutE.setOnInterceptTouchEventCallback(new gn2.e(videoScaleCleanHelper));
                FinderFullSeekBarLayout finderFullSeekBarLayoutF = videoScaleCleanHelper.f();
                FinderInterceptHorizontalLinearLayout newSeekBarTouchArea = finderFullSeekBarLayoutF != null ? finderFullSeekBarLayoutF.getNewSeekBarTouchArea() : null;
                if (newSeekBarTouchArea != null) {
                    newSeekBarTouchArea.setOnInterceptTouchEventCallback(new gn2.f(videoScaleCleanHelper));
                }
                finderFeedBubbleTipsLayoutE.setOnScaleDetector(new gn2.g(videoScaleCleanHelper, finderFeedBubbleTipsLayoutE));
            }
            FinderThumbPlayerProxy finderThumbPlayerProxy2 = finderThumbPlayerProxy instanceof FinderThumbPlayerProxy ? finderThumbPlayerProxy : null;
            if (finderThumbPlayerProxy2 == null || (size = finderThumbPlayerProxy2.getVideoResolutionSize()) == null) {
                size = new Size(finderThumbPlayerProxy.getWidth(), finderThumbPlayerProxy.getHeight());
            }
            gn2.o oVar = videoScaleCleanHelper.f254686b;
            if (oVar != null) {
                oVar.a("bindAnimateView view: " + finderThumbPlayerProxy);
                oVar.f254715p = finderThumbPlayerProxy;
                oVar.L = size;
                finderThumbPlayerProxy.post(new gn2.n(oVar, finderThumbPlayerProxy, size));
            }
            gn2.o oVar2 = videoScaleCleanHelper.f254686b;
            if (oVar2 != null) {
                oVar2.f();
            }
            gn2.o oVar3 = videoScaleCleanHelper.f254686b;
            if (oVar3 != null) {
                oVar3.f254707h = new gn2.h(videoScaleCleanHelper);
            }
            if (oVar3 != null) {
                oVar3.f254706g = videoScaleCleanHelper.f254695k && videoScaleCleanHelper.f254694j;
            }
        }
    }

    @Override // xm2.pa
    public void E(q04 q04Var) {
        x3 x3Var;
        FinderVideoLayout finderVideoLayout = this.f424819e;
        m7 playInfo = finderVideoLayout.getPlayInfo();
        if (playInfo != null) {
            g42.g videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior();
            FeedData feedData = playInfo.f425061a;
            if (videoPlayBehavior != null) {
                long expectId = feedData.getExpectId();
                oe2.p4 p4Var = playInfo.f425063c;
                q04 q04Var2 = p4Var.f319079e;
                g42.f fVar = new g42.f(2);
                fVar.f236022j = expectId;
                fVar.f236019g = p4Var;
                fVar.f236018f = q04Var2;
                ((g42.h) videoPlayBehavior).f236039a.a(fVar);
            }
            FeedMegaVideoAnimPlayEvent feedMegaVideoAnimPlayEvent = new FeedMegaVideoAnimPlayEvent();
            long expectId2 = feedData.getExpectId();
            dl.ga gaVar = feedMegaVideoAnimPlayEvent.f51596g;
            gaVar.f212917a = expectId2;
            gaVar.f212920d = true;
            feedMegaVideoAnimPlayEvent.e();
            FinderLongVideoPlayerSeekBar longVideoSeekBar = finderVideoLayout.getLongVideoSeekBar();
            if (longVideoSeekBar != null && (x3Var = longVideoSeekBar.playStatusListener) != null) {
                x3Var.d();
            }
            finderVideoLayout.f122932g.I3(feedData.getExpectId());
        }
        e32.e1 bulletLifecycle = finderVideoLayout.getBulletLifecycle();
        if (bulletLifecycle != null) {
            bulletLifecycle.E(q04Var);
        }
    }

    @Override // xm2.pa
    public void G(q04 q04Var, b74.a aVar) {
        FinderVideoLayout finderVideoLayout = this.f424819e;
        m7 playInfo = finderVideoLayout.getPlayInfo();
        if (playInfo != null) {
            g42.g videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior();
            FeedData feedData = playInfo.f425061a;
            if (videoPlayBehavior != null) {
                long expectId = feedData.getExpectId();
                oe2.p4 p4Var = playInfo.f425063c;
                ((g42.h) videoPlayBehavior).a(expectId, p4Var.f319079e, playInfo.f425065e, p4Var, aVar);
            }
            Iterator it = finderVideoLayout.getVideoCallBackList().iterator();
            while (it.hasNext()) {
                ((p9) it.next()).onVideoPause();
            }
            finderVideoLayout.Y(feedData.getFeedId(), true, 1);
        }
        e32.e1 bulletLifecycle = finderVideoLayout.getBulletLifecycle();
        if (bulletLifecycle != null) {
            bulletLifecycle.G(q04Var, aVar);
        }
    }

    @Override // xm2.pa
    public void H(q04 q04Var, long j16, aq2.a aVar) {
        FeedData feedData;
        FinderVideoLayout finderVideoLayout = this.f424819e;
        m7 playInfo = finderVideoLayout.getPlayInfo();
        if (playInfo != null) {
            fk2.g5 g5Var = fk2.g5.f230342a;
            oe2.p4 video = playInfo.f425063c;
            String string = video.f319079e.getString(9);
            if (string == null) {
                string = "";
            }
            boolean z16 = false;
            g5Var.a(string, false);
            String fTPPTag = finderVideoLayout.getFTPPTag();
            StringBuilder sb6 = new StringBuilder("[onFirstVideoFrameRendered] videoView=");
            o9 videoView = finderVideoLayout.getVideoView();
            sb6.append(videoView != null ? Integer.valueOf(videoView.hashCode()) : null);
            sb6.append(" mediaId=");
            sb6.append(playInfo.f425062b);
            com.tencent.mm.sdk.platformtools.m2.j(fTPPTag, sb6.toString(), null);
            fk2.z0 z0Var = fk2.z0.f230706a;
            m7 playInfo2 = finderVideoLayout.getPlayInfo();
            Long lValueOf = (playInfo2 == null || (feedData = playInfo2.f425061a) == null) ? null : Long.valueOf(feedData.getId());
            if (lValueOf != null) {
                lValueOf.longValue();
                fk2.y0 y0VarA = z0Var.a(lValueOf.longValue());
                if ((y0VarA.f230694c > 0 || y0VarA.f230692a > 0) && y0VarA.f230697f == 0) {
                    z16 = true;
                }
                fk2.y0 y0Var = z16 ? y0VarA : null;
                if (y0Var != null) {
                    y0Var.f230697f = kc.c();
                    fk2.z0.f230708c.add(y0Var);
                    fk2.z0.f230707b.clear();
                }
            }
            g42.g videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior();
            if (videoPlayBehavior != null) {
                long expectId = playInfo.f425061a.getExpectId();
                q04 q04Var2 = video.f319079e;
                kotlin.jvm.internal.o.g(video, "video");
                g42.f fVar = new g42.f(19);
                fVar.f236018f = q04Var2;
                fVar.f236022j = expectId;
                fVar.f236019g = video;
                fVar.f236032t = j16;
                fVar.f236035w = aVar;
                ((g42.h) videoPlayBehavior).f236039a.a(fVar);
            }
        }
        e32.e1 bulletLifecycle = finderVideoLayout.getBulletLifecycle();
        if (bulletLifecycle != null) {
            bulletLifecycle.H(q04Var, j16, aVar);
        }
    }

    @Override // xm2.pa
    public void b(float f16) {
        FinderVideoLayout finderVideoLayout = this.f424819e;
        e32.e1 bulletLifecycle = finderVideoLayout.getBulletLifecycle();
        if (bulletLifecycle != null) {
            bulletLifecycle.b(f16);
        }
        n9 seekBarLayout = finderVideoLayout.getSeekBarLayout();
        if (seekBarLayout != null) {
            seekBarLayout.b(f16);
        }
    }

    @Override // xm2.u8
    public void c(b74.i data) {
        g42.g videoPlayBehavior;
        kotlin.jvm.internal.o.g(data, "data");
        FinderVideoLayout finderVideoLayout = this.f424819e;
        if (finderVideoLayout.getPlayInfo() == null || (videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior()) == null) {
            return;
        }
        g42.f fVar = new g42.f(30);
        fVar.f236022j = data.f12960a;
        fVar.f258918c = data;
        ((g42.h) videoPlayBehavior).f236039a.a(fVar);
    }

    @Override // xm2.pa
    public void d(q04 q04Var) {
        String string;
        FinderVideoLayout finderVideoLayout = this.f424819e;
        finderVideoLayout.setPreRenderFirstFrame(true);
        finderVideoLayout.y("onBgPrepared");
        String fTPPTag = finderVideoLayout.getFTPPTag();
        if (q04Var == null || (string = q04Var.getString(9)) == null) {
            string = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j(fTPPTag, "onBgPrepared ".concat(string), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    @Override // xm2.pa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(wq4.q04 r17, xm2.ha r18, int r19, b74.d r20) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xm2.a8.g(wq4.q04, xm2.ha, int, b74.d):void");
    }

    @Override // xm2.u8
    public void i(b74.c data) {
        g42.g videoPlayBehavior;
        kotlin.jvm.internal.o.g(data, "data");
        FinderVideoLayout finderVideoLayout = this.f424819e;
        if (finderVideoLayout.getPlayInfo() == null || (videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior()) == null) {
            return;
        }
        g42.f fVar = new g42.f(31);
        fVar.f236022j = data.f12960a;
        fVar.f258918c = data;
        ((g42.h) videoPlayBehavior).f236039a.a(fVar);
    }

    @Override // xm2.pa
    public void j(q04 q04Var, b74.s sVar) {
        g42.g videoPlayBehavior;
        FinderVideoLayout finderVideoLayout = this.f424819e;
        m7 playInfo = finderVideoLayout.getPlayInfo();
        if (playInfo == null || (videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior()) == null) {
            return;
        }
        long expectId = playInfo.f425061a.getExpectId();
        oe2.p4 video = playInfo.f425063c;
        q04 q04Var2 = video.f319079e;
        kotlin.jvm.internal.o.g(video, "video");
        g42.f fVar = new g42.f(20);
        fVar.f236018f = q04Var2;
        fVar.f236019g = video;
        fVar.f236022j = expectId;
        fVar.f236024l = playInfo.f425065e;
        fVar.f236033u = sVar;
        ((g42.h) videoPlayBehavior).f236039a.a(fVar);
    }

    @Override // xm2.pa
    public void p(q04 q04Var, ha haVar, int i16) {
        g42.g videoPlayBehavior;
        FinderVideoLayout finderVideoLayout = this.f424819e;
        m7 playInfo = finderVideoLayout.getPlayInfo();
        if (playInfo == null || (videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior()) == null) {
            return;
        }
        long id6 = playInfo.f425061a.getId();
        oe2.p4 video = playInfo.f425063c;
        q04 q04Var2 = video.f319079e;
        int playAdapterPosition = finderVideoLayout.getPlayAdapterPosition();
        kotlin.jvm.internal.o.g(video, "video");
        g42.f fVar = new g42.f(23);
        fVar.f236017e = haVar;
        fVar.f236022j = id6;
        fVar.f236018f = q04Var2;
        fVar.f236025m = playAdapterPosition;
        fVar.f236019g = video;
        fVar.f236031s = i16;
        ((g42.h) videoPlayBehavior).f236039a.a(fVar);
    }

    @Override // xm2.pa
    public void s(q04 q04Var, long j16, long j17) {
        FinderVideoLayout finderVideoLayout = this.f424819e;
        m7 playInfo = finderVideoLayout.getPlayInfo();
        if (playInfo != null) {
            finderVideoLayout.f122941p1 = j16;
            long j18 = finderVideoLayout.f122943q1;
            if (j16 >= j18) {
                j18 = j16;
            }
            finderVideoLayout.f122943q1 = j18;
            finderVideoLayout.c0(j16, j17);
            g42.g videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior();
            if (videoPlayBehavior != null) {
                long expectId = playInfo.f425061a.getExpectId();
                oe2.p4 video = playInfo.f425063c;
                q04 q04Var2 = video.f319079e;
                kotlin.jvm.internal.o.g(video, "video");
                g42.f fVar = new g42.f(24);
                fVar.f236020h = (int) j16;
                fVar.f236021i = (int) j17;
                fVar.f236019g = video;
                fVar.f236022j = expectId;
                fVar.f236018f = q04Var2;
                ((g42.h) videoPlayBehavior).f236039a.a(fVar);
            }
        }
        e32.e1 bulletLifecycle = finderVideoLayout.getBulletLifecycle();
        if (bulletLifecycle != null) {
            bulletLifecycle.s(q04Var, j16, j17);
        }
    }

    @Override // xm2.pa
    public void t(q04 q04Var, ha haVar, int i16) {
        g42.g videoPlayBehavior;
        FinderVideoLayout finderVideoLayout = this.f424819e;
        m7 playInfo = finderVideoLayout.getPlayInfo();
        if (playInfo == null || (videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior()) == null) {
            return;
        }
        long id6 = playInfo.f425061a.getId();
        oe2.p4 video = playInfo.f425063c;
        q04 q04Var2 = video.f319079e;
        int playAdapterPosition = finderVideoLayout.getPlayAdapterPosition();
        kotlin.jvm.internal.o.g(video, "video");
        g42.f fVar = new g42.f(22);
        fVar.f236017e = haVar;
        fVar.f236022j = id6;
        fVar.f236018f = q04Var2;
        fVar.f236025m = playAdapterPosition;
        fVar.f236019g = video;
        fVar.f236031s = i16;
        ((g42.h) videoPlayBehavior).f236039a.a(fVar);
    }

    @Override // xm2.pa
    public void u(long j16, long j17, int i16, int i17, long j18, int i18, float f16, String specFormat) {
        boolean z16;
        g42.g videoPlayBehavior;
        kotlin.jvm.internal.o.g(specFormat, "specFormat");
        Float fValueOf = Float.valueOf(f16);
        if (j17 <= 0 || j16 <= 0 || fValueOf == null) {
            z16 = false;
        } else {
            double d16 = j17 / j16;
            z16 = d16 - ((double) fValueOf.floatValue()) > ((double) this.f424818d);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoLayout", "checkNeedResizeVideoView: videoRatio: %s, mediaHWRatio: %s, needResize: %s", String.valueOf(d16), fValueOf.toString(), String.valueOf(z16));
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoLayout", "needResizeAndNotify: width: %s, height: %s, feedId: %s, feedPosition: %d", Long.valueOf(j16), Long.valueOf(j17), ah0.v.t(j18), Integer.valueOf(i18));
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            a20 a20Var = a20.f118939a;
            if (((Boolean) ((o32.g) ((oh5.n) a20.f119177pd).getValue()).p()).booleanValue() && (videoPlayBehavior = this.f424819e.getVideoPlayBehavior()) != null) {
                g42.f fVar = new g42.f(32);
                fVar.f236022j = j18;
                fVar.C = new Size((int) j16, (int) j17);
                ((g42.h) videoPlayBehavior).f236039a.a(fVar);
            }
            bv4.m mVarC2 = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            if (((Boolean) ((o32.g) ((oh5.n) a20.f119147nd).getValue()).p()).booleanValue()) {
                FinderVideoPlayerSizeMonitorStruct finderVideoPlayerSizeMonitorStruct = new FinderVideoPlayerSizeMonitorStruct();
                finderVideoPlayerSizeMonitorStruct.f55239d = finderVideoPlayerSizeMonitorStruct.b("feed_id", ah0.v.t(j18), true);
                finderVideoPlayerSizeMonitorStruct.f55240e = finderVideoPlayerSizeMonitorStruct.b("feed_bitrate_level", specFormat, true);
                finderVideoPlayerSizeMonitorStruct.f55241f = i16;
                finderVideoPlayerSizeMonitorStruct.f55242g = i17;
                finderVideoPlayerSizeMonitorStruct.f55243h = (int) j16;
                finderVideoPlayerSizeMonitorStruct.f55244i = (int) j17;
                finderVideoPlayerSizeMonitorStruct.f55245j = j16 != 0 ? (int) ((f16 - (j17 / j16)) * 100) : Integer.MIN_VALUE;
                finderVideoPlayerSizeMonitorStruct.k();
            }
        }
    }

    @Override // xm2.u8
    public void w(b74.p data) {
        g42.g videoPlayBehavior;
        kotlin.jvm.internal.o.g(data, "data");
        FinderVideoLayout finderVideoLayout = this.f424819e;
        if (finderVideoLayout.getPlayInfo() == null || (videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior()) == null) {
            return;
        }
        g42.f fVar = new g42.f(29);
        fVar.f236022j = data.f12960a;
        fVar.f258918c = data;
        ((g42.h) videoPlayBehavior).f236039a.a(fVar);
    }

    @Override // xm2.pa
    public void x(q04 q04Var) {
        FinderVideoLayout finderVideoLayout = this.f424819e;
        m7 playInfo = finderVideoLayout.getPlayInfo();
        if (playInfo != null) {
            g42.g videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior();
            oe2.p4 p4Var = playInfo.f425063c;
            if (videoPlayBehavior != null) {
                long expectId = playInfo.f425061a.getExpectId();
                q04 q04Var2 = p4Var.f319079e;
                g42.f fVar = new g42.f(1);
                fVar.f236018f = q04Var2;
                fVar.f236019g = p4Var;
                fVar.f236022j = expectId;
                fVar.f236024l = playInfo.f425065e;
                ((g42.h) videoPlayBehavior).f236039a.a(fVar);
            }
            if (finderVideoLayout.f122945r1 > 0) {
                fk2.g5 g5Var = fk2.g5.f230342a;
                String string = p4Var.f319079e.getString(9);
                if (string == null) {
                    string = "";
                }
                s.e.a(fk2.g5.f230343b.get(string));
                if (finderVideoLayout.getVideoView() instanceof FinderThumbPlayerProxy) {
                    o9 videoView = finderVideoLayout.getVideoView();
                    FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
                    if (finderThumbPlayerProxy != null) {
                        finderThumbPlayerProxy.b0(finderVideoLayout.f122945r1, true, finderVideoLayout.f122947s1);
                    }
                } else {
                    o9 videoView2 = finderVideoLayout.getVideoView();
                    if (videoView2 != null) {
                        videoView2.w(finderVideoLayout.f122945r1 / 1000.0d, true, finderVideoLayout.f122947s1);
                    }
                }
                e32.e1 bulletLifecycle = finderVideoLayout.getBulletLifecycle();
                if (bulletLifecycle != null) {
                    bulletLifecycle.a((int) (finderVideoLayout.f122945r1 / 1000));
                }
                finderVideoLayout.f122945r1 = 0L;
                finderVideoLayout.f122947s1 = 1;
                o9 videoView3 = finderVideoLayout.getVideoView();
                FinderThumbPlayerProxy finderThumbPlayerProxy2 = videoView3 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView3 : null;
                if (finderThumbPlayerProxy2 != null) {
                    finderThumbPlayerProxy2.setPlaySpeed(finderVideoLayout.f122949t1);
                }
                finderVideoLayout.f122949t1 = 1.0f;
            }
            Iterator it = finderVideoLayout.getVideoCallBackList().iterator();
            while (it.hasNext()) {
                ((p9) it.next()).onVideoPlay();
            }
        }
        e32.e1 bulletLifecycle2 = finderVideoLayout.getBulletLifecycle();
        if (bulletLifecycle2 != null) {
            bulletLifecycle2.x(q04Var);
        }
    }

    @Override // xm2.pa
    public void y(q04 q04Var, int i16, int i17, b74.q qVar) {
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var;
        n9 seekBarLayout;
        FinderVideoLayout finderVideoLayout = this.f424819e;
        m7 playInfo = finderVideoLayout.getPlayInfo();
        if (playInfo != null) {
            o9 videoView = finderVideoLayout.getVideoView();
            int currentPlaySecond = videoView != null ? videoView.getCurrentPlaySecond() : 0;
            g42.g videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior();
            FeedData feedData = playInfo.f425061a;
            if (videoPlayBehavior != null) {
                long expectId = feedData.getExpectId();
                oe2.p4 p4Var = playInfo.f425063c;
                q04 q04Var2 = p4Var.f319079e;
                g42.f fVar = new g42.f(3);
                fVar.f236020h = i16;
                fVar.f236021i = i17;
                fVar.f236019g = p4Var;
                fVar.f236022j = expectId;
                fVar.f236018f = q04Var2;
                fVar.f258918c = qVar;
                ((g42.h) videoPlayBehavior).f236039a.a(fVar);
            }
            if (i16 >= 20) {
                n9 seekBarLayout2 = finderVideoLayout.getSeekBarLayout();
                if (((seekBarLayout2 == null || seekBarLayout2.d()) ? false : true) && (seekBarLayout = finderVideoLayout.getSeekBarLayout()) != null) {
                    seekBarLayout.p(false);
                }
            }
            h24 h24Var = playInfo.f425070j;
            if (h24Var != null) {
                if (!(h24Var.getInteger(3) > 0 && h24Var.getInteger(2) >= 0 && h24Var.getInteger(3) > h24Var.getInteger(2))) {
                    h24Var = null;
                }
                if (h24Var != null && currentPlaySecond >= h24Var.getInteger(3) / 1000) {
                    o9 videoView2 = finderVideoLayout.getVideoView();
                    FinderCropVideoView finderCropVideoView = videoView2 instanceof FinderCropVideoView ? (FinderCropVideoView) videoView2 : null;
                    if (finderCropVideoView != null && (w3Var = finderCropVideoView.f179449q) != null) {
                        w3Var.a(0.0d, true);
                    }
                    FeedMegaVideoAnimPlayEvent feedMegaVideoAnimPlayEvent = new FeedMegaVideoAnimPlayEvent();
                    dl.ga gaVar = feedMegaVideoAnimPlayEvent.f51596g;
                    gaVar.f212918b = true;
                    gaVar.f212917a = feedData.getLocalId();
                    gaVar.f212920d = true;
                    feedMegaVideoAnimPlayEvent.e();
                }
            }
            if (!(q04Var != null && q04Var.getInteger(10) == 3) && currentPlaySecond == a20.f118939a.S0() - ((Number) ((oh5.n) a20.F).getValue()).intValue()) {
                FeedMegaVideoAnimPlayEvent feedMegaVideoAnimPlayEvent2 = new FeedMegaVideoAnimPlayEvent();
                boolean z16 = feedData.getLocalId() != 0;
                dl.ga gaVar2 = feedMegaVideoAnimPlayEvent2.f51596g;
                gaVar2.f212918b = z16;
                gaVar2.f212917a = z16 ? feedData.getLocalId() : feedData.getFeedId();
                feedMegaVideoAnimPlayEvent2.e();
            }
            finderVideoLayout.c0(-1L, -1L);
        }
        e32.e1 bulletLifecycle = finderVideoLayout.getBulletLifecycle();
        if (bulletLifecycle != null) {
            pa.e(bulletLifecycle, q04Var, i16, i17, null, 8, null);
        }
    }
}
