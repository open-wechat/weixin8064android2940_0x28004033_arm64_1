package com.tencent.mm.plugin.media.view;

import android.content.Context;
import android.util.AttributeSet;
import bv4.n0;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMediaGalleryDebug;
import com.tencent.mm.ui.base.WxImageView;
import iw1.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oy1.e;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/media/view/SampleHDImageView;", "Lcom/tencent/mm/ui/base/WxImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class SampleHDImageView extends WxImageView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SampleHDImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.ui.base.WxImageView, tw4.f0
    public void i() {
        super.i();
        setTranslationX(0.0f);
        setTranslationY(0.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SampleHDImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        if (((e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigMediaGalleryDebug()) == 1) {
            this.f64219f.setDebug(true);
        }
    }
}
