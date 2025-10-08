package com.tencent.mm.plugin.recordvideo.plugin.parent;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.ui.MMSightTopCountdownCoverView;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import uh3.y;
import ui3.a;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0014R#\u0010\n\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/AppBrandRecordPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/CameraKitPluginLayout;", "", "getLayoutId", "Lcom/tencent/mm/plugin/mmsight/ui/MMSightTopCountdownCoverView;", "kotlin.jvm.PlatformType", "B", "Loh5/g;", "getTopCountdownCover", "()Lcom/tencent/mm/plugin/mmsight/ui/MMSightTopCountdownCoverView;", "topCountdownCover", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class AppBrandRecordPluginLayout extends CameraKitPluginLayout {

    /* renamed from: B, reason: from kotlin metadata */
    public final g topCountdownCover;
    public boolean C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandRecordPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.topCountdownCover = h.a(new a(this));
    }

    private final MMSightTopCountdownCoverView getTopCountdownCover() {
        return (MMSightTopCountdownCoverView) ((n) this.topCountdownCover).getValue();
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout
    public int getLayoutId() {
        return R.layout.if_res_0x7f0c0181;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) {
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        super.k(navigator, configProvider);
        this.C = configProvider.M.getBoolean("key_show_top_countdown_cover", false);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, ui3.z
    public void l(ui3.y status, Bundle bundle) {
        o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 5) {
            if (getConfigProvider() == null) {
                return;
            }
            if (this.C) {
                getTopCountdownCover().c(r0.f146462n.f66757h);
            }
        } else if (iOrdinal == 6 && this.C) {
            getTopCountdownCover().b();
        }
        super.l(status, bundle);
    }
}
