package com.tencent.mm.plugin.story.ui.view.gallery;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import d24.b;
import d24.c;
import j24.j2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s14.f;
import z14.h;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010:\u001a\u000209\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;\u0012\b\b\u0002\u0010=\u001a\u00020!\u00a2\u0006\u0004\b>\u0010?J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0086D\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006\u00a2\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u00100\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00108\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107\u00a8\u0006@"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryItemView;", "Landroid/widget/RelativeLayout;", "Lj24/j2;", "videoViewMgr", "Loh5/f0;", "setVideoViewMgr", "", "isMute", "setMute", "", "d", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Landroid/widget/ImageView;", "e", "Landroid/widget/ImageView;", "getThumbView", "()Landroid/widget/ImageView;", "thumbView", "Lcom/tencent/mm/plugin/story/ui/view/StoryCommentView;", "f", "Lcom/tencent/mm/plugin/story/ui/view/StoryCommentView;", "getCommentView", "()Lcom/tencent/mm/plugin/story/ui/view/StoryCommentView;", "commentView", "Lcom/tencent/mm/plugin/story/ui/view/StoryMsgView;", "g", "Lcom/tencent/mm/plugin/story/ui/view/StoryMsgView;", "getMsgView", "()Lcom/tencent/mm/plugin/story/ui/view/StoryMsgView;", "msgView", "", "h", "I", "getPosition", "()I", "setPosition", "(I)V", "position", "Lz14/h;", "i", "Lz14/h;", "getVideoItem", "()Lz14/h;", "setVideoItem", "(Lz14/h;)V", "videoItem", "Lcom/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryPostTip;", "m", "Lcom/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryPostTip;", "getPostTipView", "()Lcom/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryPostTip;", "setPostTipView", "(Lcom/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryPostTip;)V", "postTipView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class StoryGalleryItemView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final String TAG;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final ImageView thumbView;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final StoryCommentView commentView;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final StoryMsgView msgView;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int position;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public h videoItem;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public StoryGalleryPostTip postTipView;

    /* renamed from: n, reason: collision with root package name */
    public final ViewGroup f162185n;

    /* renamed from: o, reason: collision with root package name */
    public final FrameLayout.LayoutParams f162186o;

    /* renamed from: p, reason: collision with root package name */
    public j2 f162187p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryGalleryItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.TAG = "MircoMsg.StoryGalleryItemView";
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        this.f162186o = new FrameLayout.LayoutParams(-1, -1);
        setBackgroundColor(-16777216);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f162185n = frameLayout;
        ImageView imageView = new ImageView(context);
        this.thumbView = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(imageView, layoutParams);
        addView(frameLayout, layoutParams);
        StoryCommentView storyCommentView = new StoryCommentView(context, null);
        this.commentView = storyCommentView;
        addView(storyCommentView, layoutParams);
        StoryMsgView storyMsgView = new StoryMsgView(context, null, 0);
        this.msgView = storyMsgView;
        addView(storyMsgView, layoutParams);
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.postTipView = new StoryGalleryPostTip(context2, null, 0);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, nk.a(getContext()) + nk.j(getContext()));
        layoutParams2.addRule(10);
        addView(this.postTipView, layoutParams2);
        if (f.f351463b.f()) {
            storyMsgView.setVisibility(0);
            storyCommentView.setVisibility(8);
        } else {
            storyMsgView.setVisibility(8);
            storyCommentView.setVisibility(0);
        }
    }

    public final void a() {
        boolean zF = f.f351463b.f();
        StoryCommentView storyCommentView = this.commentView;
        StoryMsgView storyMsgView = this.msgView;
        if (zF) {
            storyMsgView.setVisibility(0);
            storyCommentView.setVisibility(8);
        } else {
            storyMsgView.setVisibility(8);
            storyCommentView.setVisibility(0);
        }
    }

    public final void b() {
        m2.j(this.TAG, "switchVideoMode", null);
        h hVar = this.videoItem;
        ViewGroup viewGroup = this.f162185n;
        if (hVar != null) {
            hVar.a();
            hVar.b();
            j2 j2Var = this.f162187p;
            if (j2Var != null) {
                j2Var.a(viewGroup, this.f162186o);
            }
            j2 j2Var2 = this.f162187p;
            if (j2Var2 != null) {
                j2Var2.b(hVar, false);
            }
        }
        viewGroup.setVisibility(0);
        boolean zF = f.f351463b.f();
        StoryCommentView storyCommentView = this.commentView;
        StoryMsgView storyMsgView = this.msgView;
        if (zF) {
            storyMsgView.setVisibility(0);
            storyCommentView.setVisibility(8);
            storyMsgView.d();
        } else {
            storyMsgView.setVisibility(8);
            storyCommentView.setVisibility(0);
            storyCommentView.I = true;
            storyCommentView.e();
        }
        h hVar2 = this.videoItem;
        if (hVar2 != null) {
            String user = hVar2.f441078d;
            o.g(user, "user");
            long j16 = c.f207619d;
            long j17 = hVar2.f441076b;
            if (j16 > 0) {
                if (0 != j17) {
                    m2.j("MicroMsg.StoryBrowseIDKeyStat", "reset storyId markStoryId: 0 storyId " + j17, null);
                } else {
                    boolean z16 = x8.f182599a;
                    System.currentTimeMillis();
                }
            }
            b bVar = b.f207609a;
            o.g(user, "user");
            if (bVar.a()) {
                b bVar2 = b.f207609a;
                b.f207610b = j17;
            }
        }
    }

    public final StoryCommentView getCommentView() {
        return this.commentView;
    }

    public final StoryMsgView getMsgView() {
        return this.msgView;
    }

    public final int getPosition() {
        return this.position;
    }

    public final StoryGalleryPostTip getPostTipView() {
        return this.postTipView;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final ImageView getThumbView() {
        return this.thumbView;
    }

    public final h getVideoItem() {
        return this.videoItem;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f162187p = null;
    }

    public final void setMute(boolean z16) {
        j2 j2Var = this.f162187p;
        if (j2Var != null) {
            m2.j("MicroMsg.Gallery.StoryVideoViewMgr", "setMute " + z16 + " ret ", null);
            j2Var.f276333c = z16;
        }
    }

    public final void setPosition(int i16) {
        this.position = i16;
    }

    public final void setPostTipView(StoryGalleryPostTip storyGalleryPostTip) {
        this.postTipView = storyGalleryPostTip;
    }

    public final void setVideoItem(h hVar) {
        this.videoItem = hVar;
    }

    public final void setVideoViewMgr(j2 j2Var) {
        this.f162187p = j2Var;
    }
}
