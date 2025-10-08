package com.tencent.mm.plugin.finder.video;

import ah0.v;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dc5.f;
import dz0.qa;
import g42.i;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md2.j4;
import oe2.o1;
import oe2.p1;
import oe2.p4;
import oe2.z3;
import oh5.g;
import oh5.h;
import org.chromium.base.BaseSwitches;
import pp2.k4;
import s65.a1;
import v52.d5;
import wq4.jp1;
import wq4.q04;
import wq4.vh1;
import xh0.y;
import xm2.a3;
import xm2.b3;
import xm2.c3;
import xm2.h9;
import xm2.k9;
import xm2.m7;
import xm2.o9;
import xm2.p9;
import xm2.t2;
import xm2.u2;
import xm2.u8;
import xm2.v2;
import xm2.w2;
import xm2.x2;
import xm2.z2;
import xo2.m;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010h\u001a\u00020g\u0012\b\u0010j\u001a\u0004\u0018\u00010i\u00a2\u0006\u0004\bk\u0010lB#\b\u0016\u0012\u0006\u0010h\u001a\u00020g\u0012\b\u0010j\u001a\u0004\u0018\u00010i\u0012\u0006\u0010m\u001a\u00020/\u00a2\u0006\u0004\bk\u0010nJ\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005R*\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b8\u0010\u0013\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b=\u0010\u0013\u001a\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bB\u0010\u0013\u001a\u0004\bC\u0010DR\u001b\u0010J\u001a\u00020F8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bG\u0010\u0013\u001a\u0004\bH\u0010IR\"\u0010L\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bK\u0010\n\u001a\u0004\bL\u0010\f\"\u0004\bM\u0010\u000eR\"\u0010Q\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bN\u0010\n\u001a\u0004\bO\u0010\f\"\u0004\bP\u0010\u000eR\u0017\u0010W\u001a\u00020R8\u0006\u00a2\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR$\u0010_\u001a\u0004\u0018\u00010X8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\ba\u0010\u0013\u001a\u0004\bb\u0010cR\"\u0010e\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\be\u0010\n\u001a\u0004\be\u0010\f\"\u0004\bf\u0010\u000e\u00a8\u0006o"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderLiveCardMediaLayout;", "Landroid/widget/FrameLayout;", "Lxm2/h9;", "Lg42/g;", "getVideoPlayBehavior", "Landroid/graphics/Bitmap;", "getBitmap", "", "value", "d", "Z", "getRequestNotPlay", "()Z", "setRequestNotPlay", "(Z)V", "requestNotPlay", "Ljava/util/LinkedList;", "Lxm2/p9;", "e", "Loh5/g;", "getVideoCallBackList", "()Ljava/util/LinkedList;", "videoCallBackList", "Lxm2/o9;", "f", "Lxm2/o9;", "getVideoView", "()Lxm2/o9;", "setVideoView", "(Lxm2/o9;)V", "videoView", "Lxm2/k9;", "g", "Lxm2/k9;", "getVideoCore", "()Lxm2/k9;", "setVideoCore", "(Lxm2/k9;)V", "videoCore", "Lxh0/y;", "i", "Lxh0/y;", "getScene", "()Lxh0/y;", "setScene", "(Lxh0/y;)V", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", "m", "I", "getPlayerItemScene", "()I", "setPlayerItemScene", "(I)V", "playerItemScene", "Landroid/widget/ImageView;", "n", "getThumbIv", "()Landroid/widget/ImageView;", "thumbIv", "Landroid/widget/TextView;", "o", "getBansTv", "()Landroid/widget/TextView;", "bansTv", "Lcom/tencent/mm/plugin/finder/view/FinderLiveOnliveWidget;", "p", "getLiveFinishView", "()Lcom/tencent/mm/plugin/finder/view/FinderLiveOnliveWidget;", "liveFinishView", "Landroid/widget/RelativeLayout;", "q", "getLiveCoverContainer", "()Landroid/widget/RelativeLayout;", "liveCoverContainer", "r", "isMute", "setMute", "s", "b", "setPreRenderFirstFrame", "isPreRenderFirstFrame", "Lxm2/u8;", "u", "Lxm2/u8;", "getLifecycle", "()Lxm2/u8;", "lifecycle", "Lxm2/m7;", BaseSwitches.V, "Lxm2/m7;", "getPlayInfo", "()Lxm2/m7;", "setPlayInfo", "(Lxm2/m7;)V", "playInfo", "Lxo2/m;", "x", "getTeenModeTempAuthUIC", "()Lxo2/m;", "teenModeTempAuthUIC", "isSelectedToPlay", "setSelectedToPlay", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLiveCardMediaLayout extends FrameLayout implements h9 {

    /* renamed from: d, reason: from kotlin metadata */
    public boolean requestNotPlay;

    /* renamed from: e, reason: from kotlin metadata */
    public final g videoCallBackList;

    /* renamed from: f, reason: from kotlin metadata */
    public o9 videoView;

    /* renamed from: g, reason: from kotlin metadata */
    public k9 videoCore;

    /* renamed from: h */
    public LinkedList f122808h;

    /* renamed from: i, reason: from kotlin metadata */
    public y com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;

    /* renamed from: m, reason: from kotlin metadata */
    public int playerItemScene;

    /* renamed from: n, reason: from kotlin metadata */
    public final g thumbIv;

    /* renamed from: o, reason: from kotlin metadata */
    public final g bansTv;

    /* renamed from: p, reason: from kotlin metadata */
    public final g liveFinishView;

    /* renamed from: q, reason: from kotlin metadata */
    public final g liveCoverContainer;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean isMute;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean isPreRenderFirstFrame;

    /* renamed from: t */
    public int f122817t;

    /* renamed from: u, reason: from kotlin metadata */
    public final u8 lifecycle;

    /* renamed from: v */
    public m7 playInfo;

    /* renamed from: w */
    public final boolean f122820w;

    /* renamed from: x, reason: from kotlin metadata */
    public final g teenModeTempAuthUIC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCardMediaLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        setTag("FinderLiveCardMediaLayout");
        setId(R.id.svt);
        setImportantForAccessibility(2);
        this.videoCallBackList = h.a(c3.f424847d);
        this.f122808h = new LinkedList();
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = y.f423695e;
        this.thumbIv = h.a(new b3(this));
        this.bansTv = h.a(new t2(this));
        this.liveFinishView = h.a(new x2(this));
        this.liveCoverContainer = h.a(new w2(this));
        this.lifecycle = new v2(this);
        this.f122820w = true;
        this.teenModeTempAuthUIC = h.a(new a3(this));
    }

    private final TextView getBansTv() {
        Object value = this.bansTv.getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    private final RelativeLayout getLiveCoverContainer() {
        Object value = this.liveCoverContainer.getValue();
        o.f(value, "getValue(...)");
        return (RelativeLayout) value;
    }

    private final FinderLiveOnliveWidget getLiveFinishView() {
        Object value = this.liveFinishView.getValue();
        o.f(value, "getValue(...)");
        return (FinderLiveOnliveWidget) value;
    }

    private final m getTeenModeTempAuthUIC() {
        return (m) this.teenModeTempAuthUIC.getValue();
    }

    private final ImageView getThumbIv() {
        Object value = this.thumbIv.getValue();
        o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    public final LinkedList<p9> getVideoCallBackList() {
        return (LinkedList) this.videoCallBackList.getValue();
    }

    @Override // xm2.h9
    public String a() {
        m7 playInfo = getPlayInfo();
        if (playInfo != null) {
            StringBuilder sb6 = new StringBuilder("[FinderLiveCardMediaLayout#loginfo] layout=[");
            sb6.append(getWidth());
            sb6.append(':');
            sb6.append(getHeight());
            sb6.append("] videoView=[");
            sb6.append(getWidth());
            sb6.append(':');
            sb6.append(getHeight());
            sb6.append("] video=[");
            p4 p4Var = playInfo.f425063c;
            sb6.append(p4Var.f319079e.getFloat(4));
            sb6.append(':');
            sb6.append(p4Var.f319079e.getFloat(5));
            sb6.append("] ");
            sb6.append(l());
            sb6.append(" media=");
            sb6.append(p4Var);
            sb6.append(" mediaList=");
            sb6.append(playInfo.f425065e.size());
            String string = sb6.toString();
            if (string != null) {
                return string;
            }
        }
        return "[FinderLiveCardMediaLayout#loginfo] playInfo is null";
    }

    @Override // xm2.h9
    /* renamed from: b, reason: from getter */
    public boolean getIsPreRenderFirstFrame() {
        return this.isPreRenderFirstFrame;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0209  */
    @Override // xm2.h9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(int r21, aq2.a r22, com.tencent.mm.plugin.finder.model.BaseFinderFeed r23) {
        /*
            Method dump skipped, instructions count: 727
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout.e(int, aq2.a, com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }

    @Override // xm2.h9
    public void f(boolean z16) {
        g42.g videoPlayBehavior;
        m7 playInfo = getPlayInfo();
        if (!((playInfo == null || playInfo.f425067g) ? false : true) || z16) {
            StringBuilder sb6 = new StringBuilder("[FinderLiveCardMediaLayout#pause] ");
            sb6.append(l());
            sb6.append(" isForceRemoveVideoView=");
            sb6.append(z16);
            sb6.append(" isSeekMode=");
            m7 playInfo2 = getPlayInfo();
            sb6.append(playInfo2 != null ? Boolean.valueOf(playInfo2.f425068h) : null);
            sb6.append(" media=");
            m7 playInfo3 = getPlayInfo();
            sb6.append(playInfo3 != null ? playInfo3.f425062b : null);
            m2.j("FinderLiveCardMediaLayout", sb6.toString(), null);
            ((FinderVideoRecycler) getVideoCore().v()).O3(this, z16, false);
            m7 playInfo4 = getPlayInfo();
            if (playInfo4 != null) {
                playInfo4.f425067g = false;
            }
            m7 playInfo5 = getPlayInfo();
            if (playInfo5 != null && (videoPlayBehavior = getVideoPlayBehavior()) != null) {
                long expectId = playInfo5.f425061a.getExpectId();
                p4 p4Var = playInfo5.f425063c;
                ((g42.h) videoPlayBehavior).a(expectId, p4Var.f319079e, playInfo5.f425065e, p4Var, null);
            }
            o9 videoView = getVideoView();
            f fVar = videoView instanceof f ? (f) videoView : null;
            if (o.b(fVar != null ? Boolean.valueOf(fVar.getIsPauseToRemovePlayer()) : null, Boolean.TRUE)) {
                return;
            }
            a1.f(new u2(this, "pause"));
        }
    }

    public final Bitmap getBitmap() {
        o9 videoView = getVideoView();
        if (videoView != null) {
            return videoView.getBitmap();
        }
        return null;
    }

    public final u8 getLifecycle() {
        return this.lifecycle;
    }

    @Override // xm2.h9
    public m7 getPlayInfo() {
        return this.playInfo;
    }

    public final int getPlayerItemScene() {
        return this.playerItemScene;
    }

    public final boolean getRequestNotPlay() {
        return this.requestNotPlay;
    }

    /* renamed from: getScene, reason: from getter */
    public final y getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String() {
        return this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;
    }

    public final k9 getVideoCore() {
        k9 k9Var = this.videoCore;
        if (k9Var != null) {
            return k9Var;
        }
        o.o("videoCore");
        throw null;
    }

    public final g42.g getVideoPlayBehavior() {
        i iVarX = getVideoCore().x();
        if (iVarX != null) {
            return new g42.h(iVarX);
        }
        return null;
    }

    @Override // xm2.h9
    public o9 getVideoView() {
        return this.videoView;
    }

    public final void h(q04 q04Var, FeedData feedData) {
        vh1 vh1Var;
        String string;
        vh1 vh1Var2;
        String strY = j4.f304079a.y(q04Var, 1);
        String str = "";
        if (strY.length() > 0) {
            String string2 = q04Var.getString(16);
            boolean z16 = x8.f182599a;
            if (string2 == null) {
                string2 = "";
            }
            String string3 = q04Var.getString(20);
            if (string3 == null) {
                string3 = "";
            }
            strY = string2.concat(string3);
        }
        if (x8.K0(strY)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(q04Var.getString(1));
            String string4 = q04Var.getString(19);
            if (string4 == null) {
                string4 = "";
            }
            sb6.append(string4);
            strY = sb6.toString();
        }
        String str2 = strY;
        getThumbIv().setTag(Long.valueOf(feedData.getFeedId()));
        jp1 liveInfo = feedData.getLiveInfo();
        if (!(liveInfo != null && liveInfo.getInteger(2) == 1)) {
            bv4.m mVarC = n0.c(qa.class);
            o.f(mVarC, "getService(...)");
            qa.ye((qa) mVarC, getThumbIv(), str2, 0, 4, null);
            getBansTv().setVisibility(8);
            return;
        }
        jp1 liveInfo2 = feedData.getLiveInfo();
        if (!((liveInfo2 == null || (vh1Var2 = (vh1) liveInfo2.getCustom(43)) == null || vh1Var2.getInteger(0) != 1) ? false : true)) {
            p1 p1Var = p1.f319052a;
            p1Var.e().b(new z3(str2, f40.f119621e), p1Var.h(o1.f319025d)).c(getThumbIv());
            getBansTv().setVisibility(8);
            return;
        }
        bv4.m mVarC2 = n0.c(d5.class);
        o.f(mVarC2, "getService(...)");
        d5.U7((d5) mVarC2, str2, getThumbIv(), null, 4, null);
        TextView bansTv = getBansTv();
        jp1 liveInfo3 = feedData.getLiveInfo();
        if (liveInfo3 != null && (vh1Var = (vh1) liveInfo3.getCustom(43)) != null && (string = vh1Var.getString(1)) != null) {
            str = string;
        }
        bansTv.setText(str);
        getBansTv().setVisibility(0);
    }

    @Override // xm2.h9
    public void i(int i16) {
    }

    @Override // xm2.h9
    /* renamed from: isMute, reason: from getter */
    public boolean getIsMute() {
        return this.isMute;
    }

    public final void j(o9 o9Var, p4 p4Var, LinkedList linkedList) {
        FeedData feedData;
        m2.j("FinderLiveCardMediaLayout", "checkVideoLivePlay", null);
        boolean z16 = true;
        o9Var.setVideoViewFocused(true);
        fk2.p1 p1Var = fk2.p1.f230543a;
        int i16 = this.f122817t;
        m7 playInfo = getPlayInfo();
        p1Var.i(i16, "FinderLiveCardMediaLayout", (playInfo == null || (feedData = playInfo.f425061a) == null) ? 0L : feedData.getId(), true);
        if (k4.o(o9Var, null, 1, null)) {
            m2.j("FinderLiveCardMediaLayout", "[FinderLiveCardMediaLayout#start] layout=[" + getWidth() + ':' + getHeight() + "] videoView=[" + getWidth() + ':' + getHeight() + "] video=[" + p4Var.f319079e.getFloat(4) + ':' + p4Var.f319079e.getFloat(5) + "] " + l() + " media=" + p4Var + " mediaList=" + linkedList.size() + ' ', null);
        }
        if (!getVideoCore().r() && !this.isMute) {
            z16 = false;
        }
        o9Var.setMute(z16);
    }

    public final void k(FeedData feed, int i16) {
        boolean z16;
        o.g(feed, "feed");
        if (feed.isLiveFeed()) {
            m2.j("FinderLiveCardMediaLayout", "convert feedTime=" + feed.getTimestamps() + " urlValidDuration=" + feed.getUrlValidDuration() + "s ", null);
            this.f122817t = i16;
            LinkedList<q04> mediaList = feed.getMediaList();
            this.f122808h = mediaList;
            if (mediaList.isEmpty()) {
                return;
            }
            q04 q04Var = (q04) this.f122808h.getFirst();
            long id6 = feed.getId();
            String string = q04Var.getString(9);
            if (string == null) {
                string = "";
            }
            p4 p4VarC = ej2.h.f221756a.c(id6, q04Var, false);
            m2.j("FinderLiveCardMediaLayout", "[findBestVideo] feedId=" + v.t(id6) + " mediaId=" + string + " videoFlag=" + p4VarC.g(), null);
            setPlayInfo(new m7(feed, p4VarC.m(), p4VarC, 0, this.f122808h, false, false, false, false, null, false, 1920, null));
            try {
                h(q04Var, feed);
            } catch (Throwable unused) {
                m2.s("FinderLiveCardMediaLayout", "bindCover throw Throwable.", null);
            }
            jp1 liveInfo = feed.getLiveInfo();
            if (liveInfo != null && liveInfo.getInteger(2) == 1) {
                getLiveFinishView().setVisibility(8);
                z16 = false;
            } else {
                z16 = false;
                getLiveFinishView().setVisibility(0);
            }
            o9 videoView = getVideoView();
            if ((videoView == null || !videoView.isPlaying()) ? z16 : true) {
                a1.f(new z2(this, "convert"));
            } else {
                a1.f(new u2(this, "convert"));
            }
        }
    }

    public final String l() {
        StringBuilder sb6 = new StringBuilder("mediaId:");
        o9 videoView = getVideoView();
        sb6.append(videoView != null ? videoView.getVideoMediaId() : null);
        sb6.append(' ');
        sb6.append(hashCode());
        sb6.append(':');
        o9 videoView2 = getVideoView();
        sb6.append(videoView2 != null ? videoView2.hashCode() : 0);
        sb6.append(" alpha=");
        o9 videoView3 = getVideoView();
        sb6.append(videoView3 != null ? Float.valueOf(videoView3.getAlpha()) : null);
        return sb6.toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        StringBuilder sb6 = new StringBuilder("onAttachedToWindow ");
        m7 playInfo = getPlayInfo();
        sb6.append(playInfo != null ? playInfo.f425062b : null);
        m2.j("FinderLiveCardMediaLayout", sb6.toString(), null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        StringBuilder sb6 = new StringBuilder("[onDetachedFromWindow] ");
        m7 playInfo = getPlayInfo();
        sb6.append(playInfo != null ? playInfo.f425062b : null);
        m2.j("FinderLiveCardMediaLayout", sb6.toString(), null);
        f(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public void onViewAdded(View child) {
        o.g(child, "child");
        super.onViewAdded(child);
        if (child instanceof o9) {
            StringBuilder sb6 = new StringBuilder("[onViewAdded] isPreviewing=");
            o9 o9Var = (o9) child;
            sb6.append(o9Var.getF118006t());
            sb6.append(' ');
            sb6.append(l());
            m2.j("FinderLiveCardMediaLayout", sb6.toString(), null);
            if (o9Var.getF118006t()) {
                setVisibility(0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public void onViewRemoved(View child) {
        o.g(child, "child");
        super.onViewRemoved(child);
        if (o.b(child, getVideoView()) && (child instanceof o9)) {
            StringBuilder sb6 = new StringBuilder("[onViewRemoved] isPreviewing=");
            o9 o9Var = (o9) child;
            sb6.append(o9Var.getF118006t());
            sb6.append(' ');
            sb6.append(l());
            m2.j("FinderLiveCardMediaLayout", sb6.toString(), null);
            if (o9Var.getF118006t()) {
                setVisibility(4);
                return;
            }
            StringBuilder sb7 = new StringBuilder("[videoView = null] mediaId=");
            m7 playInfo = getPlayInfo();
            sb7.append(playInfo != null ? playInfo.f425062b : null);
            m2.j("FinderLiveCardMediaLayout", sb7.toString(), null);
            a1.f(new u2(this, "onViewRemoved"));
            setVideoView(null);
        }
    }

    @Override // xm2.h9
    public void setMute(boolean z16) {
        this.isMute = z16;
    }

    public void setPlayInfo(m7 m7Var) {
        this.playInfo = m7Var;
    }

    public final void setPlayerItemScene(int i16) {
        this.playerItemScene = i16;
    }

    public void setPreRenderFirstFrame(boolean z16) {
        this.isPreRenderFirstFrame = z16;
    }

    public final void setRequestNotPlay(boolean z16) {
        this.requestNotPlay = z16;
        m2.j("FinderLiveCardMediaLayout", "requestNotPlay: " + z16, null);
    }

    public final void setScene(y yVar) {
        o.g(yVar, "<set-?>");
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = yVar;
    }

    @Override // xm2.h9
    public void setSelectedToPlay(boolean z16) {
    }

    public final void setVideoCore(k9 k9Var) {
        o.g(k9Var, "<set-?>");
        this.videoCore = k9Var;
    }

    public void setVideoView(o9 o9Var) {
        this.videoView = o9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCardMediaLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        setTag("FinderLiveCardMediaLayout");
        setId(R.id.svt);
        setImportantForAccessibility(2);
        this.videoCallBackList = h.a(c3.f424847d);
        this.f122808h = new LinkedList();
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = y.f423695e;
        this.thumbIv = h.a(new b3(this));
        this.bansTv = h.a(new t2(this));
        this.liveFinishView = h.a(new x2(this));
        this.liveCoverContainer = h.a(new w2(this));
        this.lifecycle = new v2(this);
        this.f122820w = true;
        this.teenModeTempAuthUIC = h.a(new a3(this));
    }
}
