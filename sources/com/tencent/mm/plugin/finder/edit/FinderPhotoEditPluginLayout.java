package com.tencent.mm.plugin.finder.edit;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout;
import com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout;
import fn0.b;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qq4.n;
import qq4.q;
import uh3.y;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/edit/FinderPhotoEditPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/EditPhotoPluginLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderPhotoEditPluginLayout extends EditPhotoPluginLayout {

    /* renamed from: w, reason: collision with root package name */
    public final WxCropOperationLayout f99538w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderPhotoEditPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        WxCropOperationLayout wxCropOperationLayout = new WxCropOperationLayout(context);
        this.f99538w = wxCropOperationLayout;
        wxCropOperationLayout.setStyle(cj3.o.f24219f);
        ((ViewGroup) findViewById(R.id.kva)).addView(wxCropOperationLayout, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) {
        Rect rect;
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        super.k(navigator, configProvider);
        Bundle bundle = configProvider.M;
        if (bundle == null || (rect = (Rect) bundle.getParcelable("cropRect")) == null) {
            return;
        }
        this.f99538w.getVisibilityRect().set(rect);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(b bVar) throws IOException {
        super.q(bVar);
        q qVar = getEditPhotoWrapper().f290184o;
        if (qVar != null) {
            ((n) qVar).f339136h = false;
        }
        this.f99538w.bringToFront();
    }
}
