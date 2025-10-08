package com.tencent.mm.plugin.finder.live.mic.voiceroom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.custom.LiveCustomRoomLayoutView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveScrollView;
import com.tencent.mm.sdk.platformtools.a3;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u00101\u001a\u000200\u0012\b\u00103\u001a\u0004\u0018\u000102\u00a2\u0006\u0004\b4\u00105B#\b\u0016\u0012\u0006\u00101\u001a\u000200\u0012\b\u00103\u001a\u0004\u0018\u000102\u0012\u0006\u00107\u001a\u000206\u00a2\u0006\u0004\b4\u00108J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\b\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u0017\u0010\u0014\u001a\u00020\u00068\u0006\u00a2\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u001a\u001a\u00020\u00158\u0006\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006\u00a2\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010&\u001a\u00020!8\u0006\u00a2\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010)\u001a\u00020\u00158\u0006\u00a2\u0006\f\n\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010\u0019R\u0017\u0010/\u001a\u00020*8\u0006\u00a2\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\u00a8\u00069"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/mic/voiceroom/LiveVoiceRoomLayoutView;", "Lcom/tencent/mm/plugin/finder/live/mic/custom/LiveCustomRoomLayoutView;", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setOnSongListClickListener", "Landroid/view/View;", "x", "Landroid/view/View;", "getSingleBattleBarViewLayout", "()Landroid/view/View;", "setSingleBattleBarViewLayout", "(Landroid/view/View;)V", "singleBattleBarViewLayout", "y", "getTeamBattleBarViewLayout", "setTeamBattleBarViewLayout", "teamBattleBarViewLayout", "z", "getBottomLinkSpace", "bottomLinkSpace", "Landroid/widget/FrameLayout;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/widget/FrameLayout;", "getSingContentLayout", "()Landroid/widget/FrameLayout;", "singContentLayout", "Landroid/widget/LinearLayout;", "B", "Landroid/widget/LinearLayout;", "getContentLayout", "()Landroid/widget/LinearLayout;", "contentLayout", "Lcom/tencent/mm/plugin/finder/live/view/FinderLiveScrollView;", "C", "Lcom/tencent/mm/plugin/finder/live/view/FinderLiveScrollView;", "getContentScrollLayout", "()Lcom/tencent/mm/plugin/finder/live/view/FinderLiveScrollView;", "contentScrollLayout", "D", "getSongListLayout", "songListLayout", "Landroid/widget/RelativeLayout;", ExifInterface.LONGITUDE_EAST, "Landroid/widget/RelativeLayout;", "getContentScrollWrapperLayout", "()Landroid/widget/RelativeLayout;", "contentScrollWrapperLayout", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class LiveVoiceRoomLayoutView extends LiveCustomRoomLayoutView {

    /* renamed from: A, reason: from kotlin metadata */
    public final FrameLayout singContentLayout;

    /* renamed from: B, reason: from kotlin metadata */
    public final LinearLayout contentLayout;

    /* renamed from: C, reason: from kotlin metadata */
    public final FinderLiveScrollView contentScrollLayout;

    /* renamed from: D, reason: from kotlin metadata */
    public final FrameLayout songListLayout;

    /* renamed from: E, reason: from kotlin metadata */
    public final RelativeLayout contentScrollWrapperLayout;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public View singleBattleBarViewLayout;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public View teamBattleBarViewLayout;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public final View bottomLinkSpace;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveVoiceRoomLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.bottomLinkSpace = new View(a3.f181960a);
        FrameLayout frameLayout = new FrameLayout(a3.f181960a);
        frameLayout.setId(View.generateViewId());
        frameLayout.setClipChildren(false);
        this.singContentLayout = frameLayout;
        LinearLayout linearLayout = new LinearLayout(a3.f181960a);
        linearLayout.setId(View.generateViewId());
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.contentLayout = linearLayout;
        Context context2 = a3.f181960a;
        o.f(context2, "getContext(...)");
        FinderLiveScrollView finderLiveScrollView = new FinderLiveScrollView(context2);
        finderLiveScrollView.setId(View.generateViewId());
        finderLiveScrollView.setHorizontalScrollBarEnabled(false);
        finderLiveScrollView.setOverScrollMode(2);
        finderLiveScrollView.setClipChildren(false);
        finderLiveScrollView.setHorizontalFadingEdgeEnabled(true);
        finderLiveScrollView.setFadingEdgeLength(finderLiveScrollView.getResources().getDimensionPixelSize(R.dimen.f36518cz));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, a.b(finderLiveScrollView.getContext(), 12), 0, 0);
        finderLiveScrollView.addView(linearLayout, layoutParams);
        this.contentScrollLayout = finderLiveScrollView;
        FrameLayout frameLayout2 = new FrameLayout(a3.f181960a);
        frameLayout2.setId(View.generateViewId());
        frameLayout2.setClipChildren(false);
        this.songListLayout = frameLayout2;
        RelativeLayout relativeLayout = new RelativeLayout(a3.f181960a);
        relativeLayout.setId(View.generateViewId());
        relativeLayout.setTag("KTV_LINK_MIC_CONTENT_SCROLL_LAYOUT");
        relativeLayout.setClipChildren(true);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(21);
        layoutParams2.addRule(11);
        relativeLayout.addView(frameLayout2, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(0, frameLayout2.getId());
        relativeLayout.addView(finderLiveScrollView, layoutParams3);
        this.contentScrollWrapperLayout = relativeLayout;
        setClipChildren(false);
    }

    public final View getBottomLinkSpace() {
        return this.bottomLinkSpace;
    }

    public final LinearLayout getContentLayout() {
        return this.contentLayout;
    }

    public final FinderLiveScrollView getContentScrollLayout() {
        return this.contentScrollLayout;
    }

    public final RelativeLayout getContentScrollWrapperLayout() {
        return this.contentScrollWrapperLayout;
    }

    public final FrameLayout getSingContentLayout() {
        return this.singContentLayout;
    }

    public final View getSingleBattleBarViewLayout() {
        return this.singleBattleBarViewLayout;
    }

    public final FrameLayout getSongListLayout() {
        return this.songListLayout;
    }

    public final View getTeamBattleBarViewLayout() {
        return this.teamBattleBarViewLayout;
    }

    public final void setOnSongListClickListener(View.OnClickListener listener) {
        o.g(listener, "listener");
        this.songListLayout.setOnClickListener(listener);
    }

    public final void setSingleBattleBarViewLayout(View view) {
        this.singleBattleBarViewLayout = view;
    }

    public final void setTeamBattleBarViewLayout(View view) {
        this.teamBattleBarViewLayout = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveVoiceRoomLayoutView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.bottomLinkSpace = new View(a3.f181960a);
        FrameLayout frameLayout = new FrameLayout(a3.f181960a);
        frameLayout.setId(View.generateViewId());
        frameLayout.setClipChildren(false);
        this.singContentLayout = frameLayout;
        LinearLayout linearLayout = new LinearLayout(a3.f181960a);
        linearLayout.setId(View.generateViewId());
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.contentLayout = linearLayout;
        Context context2 = a3.f181960a;
        o.f(context2, "getContext(...)");
        FinderLiveScrollView finderLiveScrollView = new FinderLiveScrollView(context2);
        finderLiveScrollView.setId(View.generateViewId());
        finderLiveScrollView.setHorizontalScrollBarEnabled(false);
        finderLiveScrollView.setOverScrollMode(2);
        finderLiveScrollView.setClipChildren(false);
        finderLiveScrollView.setHorizontalFadingEdgeEnabled(true);
        finderLiveScrollView.setFadingEdgeLength(finderLiveScrollView.getResources().getDimensionPixelSize(R.dimen.f36518cz));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, a.b(finderLiveScrollView.getContext(), 12), 0, 0);
        finderLiveScrollView.addView(linearLayout, layoutParams);
        this.contentScrollLayout = finderLiveScrollView;
        FrameLayout frameLayout2 = new FrameLayout(a3.f181960a);
        frameLayout2.setId(View.generateViewId());
        frameLayout2.setClipChildren(false);
        this.songListLayout = frameLayout2;
        RelativeLayout relativeLayout = new RelativeLayout(a3.f181960a);
        relativeLayout.setId(View.generateViewId());
        relativeLayout.setTag("KTV_LINK_MIC_CONTENT_SCROLL_LAYOUT");
        relativeLayout.setClipChildren(true);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(21);
        layoutParams2.addRule(11);
        relativeLayout.addView(frameLayout2, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(0, frameLayout2.getId());
        relativeLayout.addView(finderLiveScrollView, layoutParams3);
        this.contentScrollWrapperLayout = relativeLayout;
        setClipChildren(false);
    }
}
