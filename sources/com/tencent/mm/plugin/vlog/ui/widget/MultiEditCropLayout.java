package com.tencent.mm.plugin.vlog.ui.widget;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.widget.cropview.CropLayout;
import j55.h;
import j55.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/widget/MultiEditCropLayout;", "Lcom/tencent/mm/ui/widget/cropview/CropLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class MultiEditCropLayout extends CropLayout {

    /* renamed from: p1, reason: collision with root package name */
    public boolean f166059p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiEditCropLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.ui.widget.cropview.CropLayout, com.tencent.mm.ui.widget.cropview.BaseCropLayout, com.tencent.mm.ui.widget.cropview.TouchEventLayout
    public void c(MotionEvent e16) {
        o.g(e16, "e1");
        if (!this.f166059p1) {
            super.c(e16);
            return;
        }
        h onChangeListener = getOnChangeListener();
        i iVar = onChangeListener instanceof i ? (i) onChangeListener : null;
        if (iVar != null) {
            iVar.b();
        }
    }

    @Override // com.tencent.mm.ui.widget.cropview.CropLayout
    public void m(boolean z16, int i16, int i17, int i18, int i19) {
        if (!this.f166059p1) {
            super.m(z16, i16, i17, i18, i19);
            return;
        }
        View contentView = getContentView();
        if (contentView == null || !this.isShouldLayout) {
            return;
        }
        setShouldLayout(false);
        getContentBaseRect().set(contentView.getLeft(), contentView.getTop(), contentView.getRight(), contentView.getBottom());
        contentView.setPivotX(getContentBaseRect().exactCenterX());
        contentView.setPivotY(getContentBaseRect().exactCenterY());
        getTmpRectF().set(getContentBaseRect());
        getMainMatrix().mapRect(getTmpRectF());
        getTmpRectF().round(getContentRect());
        getContentRectF().set(getTmpRectF());
        if (((Boolean) getInitFinish().invoke(getMainMatrix())).booleanValue()) {
            w();
            getContentRectF().round(getContentCenterRect());
        }
    }

    @Override // com.tencent.mm.ui.widget.cropview.CropLayout
    public void x(RectF rectF, boolean z16) {
        o.g(rectF, "rectF");
        if (this.f166059p1) {
            getVisibilityRect().set(rectF);
        } else {
            super.x(rectF, z16);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiEditCropLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
