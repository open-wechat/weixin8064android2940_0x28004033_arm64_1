package com.tencent.mm.plugin.story.ui.view.gallery;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\b \u0010!R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryPostTip;", "Landroid/widget/RelativeLayout;", "Landroid/widget/LinearLayout;", "d", "Landroid/widget/LinearLayout;", "getPostTipLayout", "()Landroid/widget/LinearLayout;", "setPostTipLayout", "(Landroid/widget/LinearLayout;)V", "postTipLayout", "Landroid/widget/ImageView;", "e", "Landroid/widget/ImageView;", "getPostTipIv", "()Landroid/widget/ImageView;", "setPostTipIv", "(Landroid/widget/ImageView;)V", "postTipIv", "Landroid/widget/TextView;", "f", "Landroid/widget/TextView;", "getPostTipTv", "()Landroid/widget/TextView;", "setPostTipTv", "(Landroid/widget/TextView;)V", "postTipTv", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class StoryGalleryPostTip extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public LinearLayout postTipLayout;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public ImageView postTipIv;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public TextView postTipTv;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryGalleryPostTip(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View.inflate(context, R.layout.cwp, this);
        View viewFindViewById = findViewById(R.id.no7);
        o.f(viewFindViewById, "findViewById(...)");
        this.postTipIv = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.no8);
        o.f(viewFindViewById2, "findViewById(...)");
        this.postTipTv = (TextView) viewFindViewById2;
        ImageView imageView = this.postTipIv;
        Drawable drawable = getResources().getDrawable(R.raw.icons_outlined_error);
        gk.f(drawable, -65536);
        imageView.setImageDrawable(drawable);
        setVisibility(8);
    }

    public final ImageView getPostTipIv() {
        return this.postTipIv;
    }

    public final LinearLayout getPostTipLayout() {
        return this.postTipLayout;
    }

    public final TextView getPostTipTv() {
        return this.postTipTv;
    }

    public final void setPostTipIv(ImageView imageView) {
        o.g(imageView, "<set-?>");
        this.postTipIv = imageView;
    }

    public final void setPostTipLayout(LinearLayout linearLayout) {
        this.postTipLayout = linearLayout;
    }

    public final void setPostTipTv(TextView textView) {
        o.g(textView, "<set-?>");
        this.postTipTv = textView;
    }
}
