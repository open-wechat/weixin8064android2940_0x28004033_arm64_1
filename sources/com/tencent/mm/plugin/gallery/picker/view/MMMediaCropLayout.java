package com.tencent.mm.plugin.gallery.picker.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.pluginsdk.ui.CommonVideoView;
import com.tencent.mm.ui.widget.cropview.CropLayout;
import j55.k;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import pt2.o0;
import pt2.p0;
import pt2.q0;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u00a2\u0006\u0004\b,\u0010-B#\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\u0006\u0010/\u001a\u00020.\u00a2\u0006\u0004\b,\u00100R\u001b\u0010\u0007\u001a\u00020\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\r8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'\u00a8\u00061"}, d2 = {"Lcom/tencent/mm/plugin/gallery/picker/view/MMMediaCropLayout;", "Landroid/widget/FrameLayout;", "Landroid/widget/ImageView;", "d", "Loh5/g;", "getImageView", "()Landroid/widget/ImageView;", "imageView", "Lcom/tencent/mm/pluginsdk/ui/CommonVideoView;", "e", "getVideoView", "()Lcom/tencent/mm/pluginsdk/ui/CommonVideoView;", "videoView", "Lcom/tencent/mm/ui/widget/cropview/CropLayout;", "f", "getLayout", "()Lcom/tencent/mm/ui/widget/cropview/CropLayout;", "layout", "Lj55/k;", "g", "Lj55/k;", "getDefaultScaleType", "()Lj55/k;", "setDefaultScaleType", "(Lj55/k;)V", "defaultScaleType", "", "h", "J", "getCurrentPreviewMediaId", "()J", "setCurrentPreviewMediaId", "(J)V", "currentPreviewMediaId", "", "isLockCropWindow", "Z", "()Z", "setLockCropWindow", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MMMediaCropLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g imageView;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g videoView;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g layout;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public k defaultScaleType;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public long currentPreviewMediaId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMMediaCropLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.imageView = h.a(new o0(this));
        this.videoView = h.a(new q0(this));
        this.layout = h.a(new p0(this));
        this.defaultScaleType = k.f277378e;
        new LongSparseArray();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(getLayout(), layoutParams);
    }

    public final long getCurrentPreviewMediaId() {
        return this.currentPreviewMediaId;
    }

    public final k getDefaultScaleType() {
        return this.defaultScaleType;
    }

    public final ImageView getImageView() {
        return (ImageView) this.imageView.getValue();
    }

    public final CropLayout getLayout() {
        return (CropLayout) this.layout.getValue();
    }

    public final CommonVideoView getVideoView() {
        return (CommonVideoView) this.videoView.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getVideoView().c();
    }

    public final void setCurrentPreviewMediaId(long j16) {
        this.currentPreviewMediaId = j16;
    }

    public final void setDefaultScaleType(k kVar) {
        o.g(kVar, "<set-?>");
        this.defaultScaleType = kVar;
    }

    public final void setLockCropWindow(boolean z16) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMMediaCropLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.imageView = h.a(new o0(this));
        this.videoView = h.a(new q0(this));
        this.layout = h.a(new p0(this));
        this.defaultScaleType = k.f277378e;
        new LongSparseArray();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(getLayout(), layoutParams);
    }
}
