package com.tencent.mm.plugin.finder.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import xm2.x3;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015B%\b\u0016\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0014\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\f\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderHorizontalLongVideoPlayerSeekBar;", "Lcom/tencent/mm/plugin/finder/video/FinderLongVideoPlayerSeekBar;", "", "getLayoutId", "_len", "Loh5/f0;", "setVideoTotalTime", "playTime", "setPlayTimeText", "", "isPlay", "setIsPlay", "", "getVideoTotalTimeMs", "time", "setVideoTotalTimeMs", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderHorizontalLongVideoPlayerSeekBar extends FinderLongVideoPlayerSeekBar {
    public long V;
    public long W;

    /* renamed from: l1 */
    public View f122795l1;

    /* renamed from: p0 */
    public View f122796p0;

    /* renamed from: x0 */
    public View f122797x0;

    /* renamed from: y0 */
    public View f122798y0;

    public FinderHorizontalLongVideoPlayerSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar
    public void A(long j16) {
        x3 playStatusListener = getPlayStatusListener();
        if (playStatusListener != null) {
            playStatusListener.c(j16);
        }
        B(j16);
    }

    public final void B(long j16) {
        if (j16 < 0) {
            j16 = 0;
        }
        long j17 = this.V;
        if (j16 > j17) {
            j16 = j17;
        }
        if (this.W != j16) {
            this.W = j16;
            o();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, oq3.d
    public void a(int i16) {
        if (i16 < 0) {
            i16 = 0;
        }
        int i17 = this.f152727o;
        if (i16 > i17) {
            i16 = i17;
        }
        this.f152728p = i16;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public int getLayoutId() {
        return R.layout.e3k;
    }

    /* renamed from: getVideoTotalTimeMs, reason: from getter */
    public final long getV() {
        return this.V;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public void m() {
        super.m();
        this.f122796p0 = this.f152720e.findViewById(R.id.kxm);
        this.f122797x0 = this.f152720e.findViewById(R.id.kxi);
        this.f122798y0 = this.f152720e.findViewById(R.id.kxk);
        this.f122795l1 = this.f152720e.findViewById(R.id.kxj);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public void o() {
        int barPointWidth;
        if (this.V == 0 || this.f152731s || this.f152723h == null || getBarLen() == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f152723h.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int barLen = getBarLen();
        long j16 = this.W;
        if (j16 <= 0) {
            barPointWidth = 0;
        } else {
            long j17 = this.V;
            barPointWidth = j16 >= j17 ? barLen - (((getBarPointWidth() - this.f152723h.getPaddingLeft()) - this.f152723h.getPaddingRight()) / 2) : (int) (((j16 * 1.0d) / j17) * barLen);
        }
        layoutParams2.leftMargin = barPointWidth;
        this.f152723h.setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = this.f152721f.getLayoutParams();
        o.e(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        layoutParams4.width = (int) (((this.W * 1.0d) / this.V) * barLen);
        this.f152721f.setLayoutParams(layoutParams4);
        requestLayout();
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, oq3.d
    public void setIsPlay(boolean z16) {
        if (this.f181004z == z16) {
            return;
        }
        this.f181004z = z16;
        x3 playStatusListener = getPlayStatusListener();
        if (playStatusListener != null) {
            playStatusListener.e(z16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar
    public void setPlayTimeText(int i16) {
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, oq3.d, com.tencent.mm.pluginsdk.ui.f1
    public void setVideoTotalTime(int i16) {
        this.f152727o = i16;
        this.f152728p = 0;
    }

    public final void setVideoTotalTimeMs(long j16) {
        this.V = j16;
        this.W = 0L;
        o();
    }

    public FinderHorizontalLongVideoPlayerSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
