package com.tencent.mm.plugin.story.ui.view.gallery;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.pluginsdk.ui.tools.j8;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/gallery/StoryVideoPlayTextureView;", "Lcom/tencent/mm/pluginsdk/ui/tools/VideoPlayerTextureView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class StoryVideoPlayTextureView extends VideoPlayerTextureView {
    public StoryVideoPlayTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setScaleType(k1.COVER);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView
    public void G(SurfaceTexture surfaceTexture) {
        super.G(surfaceTexture);
        this.f181018w.p(getCurrentPosition(), getDuration());
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void f(double d16) {
        if (this.f181012q) {
            a(d16, true);
            return;
        }
        m2.o(this.f181006h, hashCode() + " error seekTo " + this.f181012q + ' ', new Object[0]);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, android.view.View
    public void onMeasure(int i16, int i17) {
        setScaleType(k1.COVER);
        int i18 = this.f181011p;
        k1 k1Var = k1.DEFAULT;
        j8 j8Var = this.f181005J;
        if (i18 == 90 || i18 == 270) {
            if (this.f181009n > this.f181010o) {
                j8Var.d(k1Var);
            }
        } else if (this.f181010o > this.f181009n) {
            j8Var.d(k1Var);
        }
        super.onMeasure(i16, i17);
    }

    public StoryVideoPlayTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        setScaleType(k1.COVER);
    }

    public StoryVideoPlayTextureView(Context context) {
        super(context, null);
        setScaleType(k1.COVER);
    }
}
