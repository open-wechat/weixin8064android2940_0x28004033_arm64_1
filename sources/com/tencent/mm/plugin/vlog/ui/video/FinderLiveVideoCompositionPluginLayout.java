package com.tencent.mm.plugin.vlog.ui.video;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import fn0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/video/FinderLiveVideoCompositionPluginLayout;", "Lcom/tencent/mm/plugin/vlog/ui/video/EditorVideoCompositionPluginLayout;", "Lui3/z;", "", "getMuteOrigin", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveVideoCompositionPluginLayout extends EditorVideoCompositionPluginLayout {
    public boolean R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVideoCompositionPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout
    public void A() {
        m2.j("MicroMsg.FinderLiveVideoCompositionPluginLayout", "afterPreviewInit >> " + this.R, null);
        getPreviewNewPlugin().d(this.R);
    }

    @Override // com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout
    /* renamed from: getMuteOrigin, reason: from getter */
    public boolean getR() {
        return this.R;
    }

    @Override // com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(b bVar) {
        Bundle bundle;
        RecordConfigProvider configProvider = getConfigProvider();
        boolean z16 = false;
        if (configProvider != null && (bundle = configProvider.M) != null) {
            z16 = bundle.getBoolean("key_mute_video", false);
        }
        this.R = z16;
        super.q(bVar);
    }

    @Override // com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout
    public void z() {
        m2.j("MicroMsg.FinderLiveVideoCompositionPluginLayout", "afterDetach", null);
        q2 previewJob = getPreviewJob();
        if (previewJob != null) {
            o2.a(previewJob, null, 1, null);
        }
    }
}
