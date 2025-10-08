package com.tencent.mm.plugin.story.ui.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import r75.a0;
import x14.a;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u000289B!\u0012\u0006\u00100\u001a\u00020/\u0012\b\u00102\u001a\u0004\u0018\u000101\u0012\u0006\u00104\u001a\u000203\u00a2\u0006\u0004\b5\u00106B\u001b\b\u0016\u0012\u0006\u00100\u001a\u00020/\u0012\b\u00102\u001a\u0004\u0018\u000101\u00a2\u0006\u0004\b5\u00107R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\u0005\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-\u00a8\u0006:"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/CommentItemView;", "Landroid/widget/LinearLayout;", "", "Landroid/animation/ValueAnimator;", "d", "Landroid/animation/ValueAnimator;", "getNormalAnimator", "()Landroid/animation/ValueAnimator;", "setNormalAnimator", "(Landroid/animation/ValueAnimator;)V", "normalAnimator", "e", "getNormalBgAnimator", "setNormalBgAnimator", "normalBgAnimator", "Landroid/view/View;", "f", "Landroid/view/View;", "getMaskView", "()Landroid/view/View;", "setMaskView", "(Landroid/view/View;)V", "maskView", "Landroid/widget/ImageView;", "g", "Landroid/widget/ImageView;", "getAvatarView", "()Landroid/widget/ImageView;", "setAvatarView", "(Landroid/widget/ImageView;)V", "avatarView", "Landroid/view/ViewGroup;", "h", "Landroid/view/ViewGroup;", "getContentLayout", "()Landroid/view/ViewGroup;", "setContentLayout", "(Landroid/view/ViewGroup;)V", "contentLayout", "Lx14/a;", "i", "Lx14/a;", "getComment", "()Lx14/a;", "setComment", "(Lx14/a;)V", FFmpegMetadataRetriever.METADATA_KEY_COMMENT, "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "i24/b", "i24/c", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class CommentItemView extends LinearLayout implements a0 {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public ValueAnimator normalAnimator;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public ValueAnimator normalBgAnimator;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public View maskView;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public ImageView avatarView;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public ViewGroup contentLayout;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public a comment;

    /* renamed from: m, reason: collision with root package name */
    public boolean f162000m;

    /* renamed from: n, reason: collision with root package name */
    public final int f162001n;

    /* renamed from: o, reason: collision with root package name */
    public int f162002o;

    /* renamed from: p, reason: collision with root package name */
    public int f162003p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.comment = new a();
        this.f162001n = is4.a.b(context, 48);
    }

    public final ImageView getAvatarView() {
        ImageView imageView = this.avatarView;
        if (imageView != null) {
            return imageView;
        }
        o.o("avatarView");
        throw null;
    }

    public final a getComment() {
        return this.comment;
    }

    public final ViewGroup getContentLayout() {
        ViewGroup viewGroup = this.contentLayout;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("contentLayout");
        throw null;
    }

    public final View getMaskView() {
        View view = this.maskView;
        if (view != null) {
            return view;
        }
        o.o("maskView");
        throw null;
    }

    public final ValueAnimator getNormalAnimator() {
        return this.normalAnimator;
    }

    public final ValueAnimator getNormalBgAnimator() {
        return this.normalBgAnimator;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.nkf);
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.nkm);
        }
        if (viewFindViewById == null) {
            setMaskView(this);
        } else {
            setMaskView(viewFindViewById);
        }
        View viewFindViewById2 = findViewById(R.id.nkz);
        o.f(viewFindViewById2, "findViewById(...)");
        setAvatarView((ImageView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.f43333nl3);
        o.f(viewFindViewById3, "findViewById(...)");
        setContentLayout((ViewGroup) viewFindViewById3);
    }

    public final void setAvatarView(ImageView imageView) {
        o.g(imageView, "<set-?>");
        this.avatarView = imageView;
    }

    public final void setComment(a aVar) {
        o.g(aVar, "<set-?>");
        this.comment = aVar;
    }

    public final void setContentLayout(ViewGroup viewGroup) {
        o.g(viewGroup, "<set-?>");
        this.contentLayout = viewGroup;
    }

    public final void setMaskView(View view) {
        o.g(view, "<set-?>");
        this.maskView = view;
    }

    public final void setNormalAnimator(ValueAnimator valueAnimator) {
        this.normalAnimator = valueAnimator;
    }

    public final void setNormalBgAnimator(ValueAnimator valueAnimator) {
        this.normalBgAnimator = valueAnimator;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
