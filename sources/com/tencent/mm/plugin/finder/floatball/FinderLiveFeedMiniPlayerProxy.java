package com.tencent.mm.plugin.finder.floatball;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import aq2.a;
import com.tencent.mm.pluginsdk.ui.k1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l52.r1;
import l52.s1;
import pp2.ma;
import sb5.m;
import xm2.ha;
import xm2.ia;
import xm2.j9;
import xm2.pa;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\u0007\u0010\bB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u0007\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/floatball/FinderLiveFeedMiniPlayerProxy;", "Ll52/s1;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public abstract class FinderLiveFeedMiniPlayerProxy extends FrameLayout implements s1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFeedMiniPlayerProxy(Context context) {
        super(context);
        o.g(context, "context");
    }

    @Override // xm2.o9
    public abstract /* synthetic */ Bitmap getBitmap();

    public abstract /* synthetic */ ViewGroup getContentContainer();

    public abstract /* synthetic */ Size getContentContainerSize();

    @Override // xm2.o9
    /* renamed from: getContextTag */
    public abstract /* synthetic */ int getF118012z();

    @Override // xm2.o9
    public /* bridge */ /* synthetic */ ImageView getCoverImage() {
        return null;
    }

    @Override // pp2.k4
    public abstract /* synthetic */ long getCurrentPlayMs();

    @Override // pp2.k4
    public abstract /* synthetic */ int getCurrentPlaySecond();

    @Override // pp2.k4
    public abstract /* synthetic */ long getCurrentStartPlayMs();

    @Override // xm2.o9
    public /* bridge */ /* synthetic */ m getEventDetector() {
        return null;
    }

    @Override // xm2.o9
    public abstract /* synthetic */ boolean getIsNeverStart();

    @Override // xm2.o9
    public abstract /* synthetic */ boolean getIsShouldPlayResume();

    @Override // xm2.o9
    public abstract /* synthetic */ ViewParent getParentView();

    @Override // xm2.o9
    public abstract /* synthetic */ Object getPlayer();

    @Override // xm2.o9
    public abstract /* synthetic */ j9 getVideoAdapter();

    @Override // pp2.k4
    public abstract /* synthetic */ int getVideoDuration();

    @Override // pp2.k4
    public abstract /* synthetic */ long getVideoDurationMs();

    @Override // xm2.o9
    public abstract /* synthetic */ String getVideoMediaId();

    @Override // xm2.o9
    /* renamed from: getVideoMediaInfo */
    public abstract /* synthetic */ ha getF118002p();

    @Override // pp2.k4
    public abstract /* synthetic */ View getVideoView();

    @Override // pp2.k4
    /* renamed from: getVideoViewFocused */
    public abstract /* synthetic */ boolean getIsViewFocused();

    @Override // xm2.o9
    public abstract /* synthetic */ void setContextTag(int i16);

    @Override // pp2.k4
    public abstract /* synthetic */ void setCustomSurfaceTexture(SurfaceTexture surfaceTexture);

    @Override // xm2.o9
    public abstract /* synthetic */ void setFinderVideoPlayTrace(a aVar);

    @Override // xm2.o9
    public abstract /* synthetic */ void setFullScreenEnjoy(boolean z16);

    @Override // pp2.k4
    public abstract /* synthetic */ void setIMMVideoViewCallback(ma maVar);

    public abstract /* synthetic */ void setInterceptDetach(boolean z16);

    @Override // xm2.o9
    public abstract /* synthetic */ void setIsShouldPlayResume(boolean z16);

    @Override // xm2.o9
    public abstract /* synthetic */ void setIsShowBasicControls(boolean z16);

    @Override // pp2.k4
    public abstract /* synthetic */ void setLoop(boolean z16);

    @Override // pp2.k4
    public abstract /* synthetic */ void setMute(boolean z16);

    public abstract /* synthetic */ void setPlayCallback(r1 r1Var);

    @Override // xm2.o9
    public abstract /* synthetic */ void setPreloadedView(boolean z16);

    public abstract /* synthetic */ void setPreview(boolean z16);

    @Override // xm2.o9
    public abstract /* synthetic */ void setScaleType(k1 k1Var);

    @Override // xm2.o9
    public abstract /* synthetic */ void setVideoMuteListener(ia iaVar);

    @Override // xm2.o9
    public abstract /* synthetic */ void setVideoPlayLifecycle(pa paVar);

    @Override // pp2.k4
    public abstract /* synthetic */ void setVideoViewFocused(boolean z16);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFeedMiniPlayerProxy(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFeedMiniPlayerProxy(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
