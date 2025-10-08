package com.tencent.mm.plugin.finder.video;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import aq2.a;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.sight.base.b;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.ui.widget.cropview.CropLayout;
import j55.k;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oe2.s4;
import ph5.n0;
import pp2.ma;
import sb5.m;
import st2.p;
import wq4.h24;
import wq4.q04;
import wq4.xt2;
import x10.c0;
import xm2.ha;
import xm2.ia;
import xm2.j9;
import xm2.o9;
import xm2.pa;
import xm2.y;
import y10.r0;
import y72.n;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010K\u001a\u0004\u0018\u00010J\u0012\b\u0010M\u001a\u0004\u0018\u00010L\u00a2\u0006\u0004\bN\u0010OJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0012\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001f\u001a\u00020\u0003H\u0016J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0003H\u0016J\u0010\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0003H\u0016J\u0010\u0010%\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0003H\u0016J\b\u0010&\u001a\u00020\u0003H\u0016J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010(\u001a\u00020'H\u0016J\b\u0010*\u001a\u00020'H\u0016J\b\u0010+\u001a\u00020'H\u0016J\b\u0010-\u001a\u00020,H\u0016J\b\u0010.\u001a\u00020'H\u0016J\b\u0010/\u001a\u00020,H\u0016J\n\u00101\u001a\u0004\u0018\u000100H\u0016J\b\u00103\u001a\u000202H\u0016J\b\u00104\u001a\u00020,H\u0016J\u000e\u00107\u001a\u00020\u00052\u0006\u00106\u001a\u000205R\"\u0010>\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010E\u001a\u00020'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010I\u001a\u00020'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bF\u0010@\u001a\u0004\bG\u0010B\"\u0004\bH\u0010D\u00a8\u0006P"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderCropVideoView;", "Lcom/tencent/mm/plugin/finder/video/FinderVideoView;", "Lxm2/o9;", "", "banRequestAudioFocus", "Loh5/f0;", "setBanRequestAudioFocus", "isFull", "setFullScreenEnjoy", "Lxm2/ia;", "onMuteListener", "setVideoMuteListener", "Laq2/a;", "videoPlayTrace", "setFinderVideoPlayTrace", "Lxm2/j9;", "getVideoAdapter", "", "getPlayer", "Lpp2/ma;", "_callback", "setIMMVideoViewCallback", "Landroid/graphics/SurfaceTexture;", "texture", "setCustomSurfaceTexture", "Lxm2/pa;", "videoPlayLifecycle", "setVideoPlayLifecycle", "getIsNeverStart", "Lxm2/ha;", "getVideoMediaInfo", "getIsShouldPlayResume", "shouldPlayResume", "setIsShouldPlayResume", "focused", "setVideoViewFocused", "isPreview", "setPreview", "getVideoViewFocused", "", "tag", "setContextTag", "getContextTag", "getCurrentPlaySecond", "", "getCurrentPlayMs", "getVideoDuration", "getVideoDurationMs", "Landroid/view/ViewParent;", "getParentView", "Landroid/view/View;", "getVideoView", "getCurrentStartPlayMs", "Landroid/graphics/Matrix;", "matrix", "setRootMatrix", "Z1", "Z", "B", "()Z", "setPreloadedView", "(Z)V", "isPreloadedView", "c2", "I", "getVideoRootWidth", "()I", "setVideoRootWidth", "(I)V", "videoRootWidth", "d2", "getVideoRootHeight", "setVideoRootHeight", "videoRootHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class FinderCropVideoView extends FinderVideoView implements o9 {
    public boolean X1;
    public int Y1;

    /* renamed from: Z1, reason: from kotlin metadata */
    public boolean isPreloadedView;

    /* renamed from: a2, reason: collision with root package name */
    public boolean f122735a2;

    /* renamed from: b2, reason: collision with root package name */
    public CropLayout f122736b2;

    /* renamed from: c2, reason: collision with root package name and from kotlin metadata */
    public int videoRootWidth;

    /* renamed from: d2, reason: collision with root package name and from kotlin metadata */
    public int videoRootHeight;

    public FinderCropVideoView(Context context) {
        super(context);
        this.Y1 = -1;
    }

    @Override // xm2.o9
    /* renamed from: B, reason: from getter */
    public boolean getIsPreloadedView() {
        return this.isPreloadedView;
    }

    @Override // xm2.o9
    public n C(long j16, long j17) {
        return null;
    }

    @Override // xm2.o9
    public boolean D() {
        return false;
    }

    @Override // xm2.o9
    public void E() {
    }

    @Override // pp2.k4
    public boolean H(Integer num) {
        boolean z16 = this.isNeverStart;
        start();
        return z16;
    }

    @Override // xm2.o9
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void K() {
        super.K();
        View viewFindViewById = findViewById(R.id.ebm);
        o.f(viewFindViewById, "findViewById(...)");
        CropLayout cropLayout = (CropLayout) viewFindViewById;
        this.f122736b2 = cropLayout;
        cropLayout.setEnableTouch(false);
        CropLayout cropLayout2 = this.f122736b2;
        if (cropLayout2 == null) {
            o.o("cropLayout");
            throw null;
        }
        cropLayout2.setEnableScale(false);
        CropLayout cropLayout3 = this.f122736b2;
        if (cropLayout3 == null) {
            o.o("cropLayout");
            throw null;
        }
        cropLayout3.setEnableFling(false);
        CropLayout cropLayout4 = this.f122736b2;
        if (cropLayout4 != null) {
            cropLayout4.setEnableOverScroll(false);
        } else {
            o.o("cropLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public int M() {
        return R.layout.aas;
    }

    @Override // pp2.k4
    public void b() {
    }

    @Override // xm2.o9
    /* renamed from: getContextTag, reason: from getter */
    public int getY1() {
        return this.Y1;
    }

    @Override // xm2.o9
    public /* bridge */ /* synthetic */ ImageView getCoverImage() {
        return null;
    }

    @Override // pp2.k4
    public long getCurrentPlayMs() {
        return getCurrPosMs();
    }

    @Override // pp2.k4
    public int getCurrentPlaySecond() {
        return getCurrPosSec();
    }

    @Override // pp2.k4
    public long getCurrentStartPlayMs() {
        return 0L;
    }

    @Override // xm2.o9
    public /* bridge */ /* synthetic */ m getEventDetector() {
        return null;
    }

    @Override // xm2.o9
    public boolean getIsNeverStart() {
        return this.isNeverStart;
    }

    @Override // xm2.o9
    public boolean getIsShouldPlayResume() {
        return this.isShouldPlayResume;
    }

    @Override // xm2.o9
    public ViewParent getParentView() {
        return getParent();
    }

    @Override // xm2.o9
    public Object getPlayer() {
        return this;
    }

    @Override // xm2.o9
    public j9 getVideoAdapter() {
        return null;
    }

    @Override // pp2.k4
    public int getVideoDuration() {
        s4 s4Var;
        q04 q04VarE;
        h24 h24Var;
        ha mediaInfo = getMediaInfo();
        return (mediaInfo == null || (s4Var = mediaInfo.f424939e) == null || (q04VarE = s4Var.e()) == null || (h24Var = (h24) q04VarE.getCustom(14)) == null) ? getVideoDurationSec() : getVideoDurationSec() > (h24Var.getInteger(3) - h24Var.getInteger(2)) / 1000 ? (h24Var.getInteger(3) - h24Var.getInteger(2)) / 1000 : getVideoDurationSec();
    }

    @Override // pp2.k4
    public long getVideoDurationMs() {
        s4 s4Var;
        q04 q04VarE;
        h24 h24Var;
        ha mediaInfo = getMediaInfo();
        if (mediaInfo != null && (s4Var = mediaInfo.f424939e) != null && (q04VarE = s4Var.e()) != null && (h24Var = (h24) q04VarE.getCustom(14)) != null && getVideoDurationSec() > (h24Var.getInteger(3) - h24Var.getInteger(2)) / 1000) {
            return h24Var.getInteger(3) - h24Var.getInteger(2);
        }
        int videoDurationSec = getVideoDurationSec();
        return videoDurationSec * 1000;
    }

    @Override // xm2.o9
    /* renamed from: getVideoMediaInfo */
    public ha getF122832n() {
        return getMediaInfo();
    }

    public final int getVideoRootHeight() {
        return this.videoRootHeight;
    }

    public final int getVideoRootWidth() {
        return this.videoRootWidth;
    }

    @Override // pp2.k4
    public View getVideoView() {
        return this;
    }

    @Override // pp2.k4
    /* renamed from: getVideoViewFocused */
    public boolean getIsViewFocused() {
        return this.isViewFocused;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderVideoView
    /* renamed from: l0, reason: from getter */
    public boolean getF122735a2() {
        return this.f122735a2;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderVideoView
    public void m0() {
        if (this.X1) {
            return;
        }
        CropLayout cropLayout = this.f122736b2;
        if (cropLayout == null) {
            o.o("cropLayout");
            throw null;
        }
        cropLayout.D();
        xt2 videoMatrix = getVideoMatrix();
        if (videoMatrix == null || videoMatrix.getList(0).size() != 9) {
            return;
        }
        Matrix matrix = new Matrix();
        LinkedList list = videoMatrix.getList(0);
        o.f(list, "getValue(...)");
        matrix.setValues(n0.N0(list));
        setRootMatrix(matrix);
    }

    public final void setBanRequestAudioFocus(boolean z16) {
        this.f122735a2 = z16;
    }

    @Override // xm2.o9
    public void setContextTag(int i16) {
        this.Y1 = i16;
    }

    @Override // pp2.k4
    public void setCustomSurfaceTexture(SurfaceTexture texture) {
        o.g(texture, "texture");
    }

    @Override // xm2.o9
    public void setFinderVideoPlayTrace(a aVar) {
    }

    @Override // xm2.o9
    public void setFullScreenEnjoy(boolean z16) {
        this.X1 = z16;
    }

    @Override // pp2.k4
    public void setIMMVideoViewCallback(ma _callback) {
        o.g(_callback, "_callback");
        super.setIMMVideoViewCallback((h1) _callback);
    }

    @Override // xm2.o9
    public void setIsShouldPlayResume(boolean z16) {
        setShouldPlayResume(z16);
    }

    @Override // xm2.o9
    public void setPreloadedView(boolean z16) {
        this.isPreloadedView = z16;
    }

    public void setPreview(boolean z16) {
        set_isPreviewing(z16);
    }

    public final void setRootMatrix(Matrix matrix) {
        o.g(matrix, "matrix");
        if (getMediaInfo() == null) {
            return;
        }
        r0 r0Var = (r0) bv4.n0.c(r0.class);
        ha mediaInfo = getMediaInfo();
        o.d(mediaInfo);
        ((c0) r0Var).getClass();
        b bVarC = p.f358923a.c(mediaInfo.f424936b);
        Matrix matrix2 = new Matrix(matrix);
        CropLayout cropLayout = this.f122736b2;
        if (cropLayout == null) {
            o.o("cropLayout");
            throw null;
        }
        RelativeLayout videoRoot = this.f179444i;
        o.f(videoRoot, "videoRoot");
        int i16 = this.videoRootWidth;
        if (i16 <= 0) {
            i16 = bVarC.f152632c;
        }
        int i17 = i16;
        int i18 = this.videoRootHeight;
        if (i18 <= 0) {
            i18 = bVarC.f152633d;
        }
        cropLayout.E(videoRoot, i17, i18, new Matrix(), k.f277377d, new y(matrix2));
    }

    @Override // xm2.o9
    public void setVideoMuteListener(ia onMuteListener) {
        o.g(onMuteListener, "onMuteListener");
        setMuteListener(onMuteListener);
    }

    @Override // xm2.o9
    public void setVideoPlayLifecycle(pa paVar) {
        setLifecycle(paVar);
    }

    public final void setVideoRootHeight(int i16) {
        this.videoRootHeight = i16;
    }

    public final void setVideoRootWidth(int i16) {
        this.videoRootWidth = i16;
    }

    @Override // pp2.k4
    public void setVideoViewFocused(boolean z16) {
        setViewFocused(z16);
    }

    @Override // xm2.o9
    public void u() {
    }

    @Override // xm2.o9
    public void v(s4 video, boolean z16, FeedData feedData) {
        o.g(video, "video");
        o.g(feedData, "feedData");
        o0(video, z16, feedData);
    }

    @Override // pp2.k4
    /* renamed from: x */
    public boolean getQ() {
        return this.f179456x;
    }

    public FinderCropVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Y1 = -1;
    }
}
