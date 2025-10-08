package com.tencent.mm.mj_publisher.finder.shoot_composing.more_template;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.ui.wj;
import dr0.b;
import dr0.d;
import dr0.e;
import dr0.f;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import qt2.g6;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010(\u001a\u00020'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\b\b\u0002\u0010+\u001a\u00020\u0002\u00a2\u0006\u0004\b,\u0010-J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\u0010\u001a\u00020\u0002R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0019\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\u0013\u001a\u0004\b$\u0010%\u00a8\u0006."}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/more_template/MoreTemplateFakeView;", "Landroid/widget/FrameLayout;", "", "marginBottom", "Loh5/f0;", "setMarginBottom", "Landroid/view/View$OnClickListener;", "onClickListener", "setSwitchOnClickListener", "setShootOnClickListener", "visibility", "setImportVisibility", "Lcom/tencent/mm/plugin/gallery/model/GalleryItem$MediaItem;", "item", "setImportMediaItem", "setImportOnClickListener", "getFakeShootButtonSize", "Landroid/view/View;", "d", "Loh5/g;", "getSwitchBtn", "()Landroid/view/View;", "switchBtn", "e", "getShootingBtn", "shootingBtn", "f", "getImportBtn", "importBtn", "Landroid/widget/ImageView;", "g", "getMaterialImg", "()Landroid/widget/ImageView;", "materialImg", "Landroidx/constraintlayout/widget/ConstraintLayout;", "h", "getBottomContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "bottomContainer", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class MoreTemplateFakeView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g switchBtn;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g shootingBtn;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g importBtn;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g materialImg;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g bottomContainer;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MoreTemplateFakeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    private final ConstraintLayout getBottomContainer() {
        Object value = this.bottomContainer.getValue();
        o.f(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    private final View getImportBtn() {
        Object value = this.importBtn.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final ImageView getMaterialImg() {
        Object value = this.materialImg.getValue();
        o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    private final View getShootingBtn() {
        Object value = this.shootingBtn.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final View getSwitchBtn() {
        Object value = this.switchBtn.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final int getFakeShootButtonSize() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.air);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            return onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    public final void setImportMediaItem(GalleryItem$MediaItem galleryItem$MediaItem) {
        if (galleryItem$MediaItem == null) {
            return;
        }
        g6.c(getMaterialImg(), galleryItem$MediaItem.getType(), galleryItem$MediaItem.n(), galleryItem$MediaItem.f130043d, galleryItem$MediaItem.f130047h, -1, new d(), null, galleryItem$MediaItem.f130048i);
    }

    public final void setImportOnClickListener(View.OnClickListener onClickListener) {
        o.g(onClickListener, "onClickListener");
        getImportBtn().setOnClickListener(onClickListener);
    }

    public final void setImportVisibility(int i16) {
        View importBtn = getImportBtn();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        a.d(importBtn, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/more_template/MoreTemplateFakeView", "setImportVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        importBtn.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(importBtn, "com/tencent/mm/mj_publisher/finder/shoot_composing/more_template/MoreTemplateFakeView", "setImportVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void setMarginBottom(int i16) {
        wj.d(getBottomContainer(), i16);
    }

    public final void setShootOnClickListener(View.OnClickListener onClickListener) {
        o.g(onClickListener, "onClickListener");
        getShootingBtn().setOnClickListener(onClickListener);
    }

    public final void setSwitchOnClickListener(View.OnClickListener onClickListener) {
        o.g(onClickListener, "onClickListener");
        getSwitchBtn().setOnClickListener(onClickListener);
    }

    public /* synthetic */ MoreTemplateFakeView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreTemplateFakeView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        oh5.i iVar = oh5.i.f319905f;
        this.switchBtn = h.b(iVar, new f(this));
        this.shootingBtn = h.b(iVar, new e(this));
        this.importBtn = h.b(iVar, new b(this));
        this.materialImg = h.b(iVar, new dr0.c(this));
        this.bottomContainer = h.b(iVar, new dr0.a(this));
        LayoutInflater.from(context).inflate(R.layout.f45471dy0, this);
    }
}
