package com.tencent.mm.plugin.finder.video;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import di5.a;
import fi5.d;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import xm2.k7;
import xm2.m9;
import xm2.n9;
import xm2.x3;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u00a2\u0006\u0004\b/\u00100B%\b\u0016\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u0012\u0006\u00101\u001a\u00020\u0003\u00a2\u0006\u0004\b/\u00102J\b\u0010\u0004\u001a\u00020\u0003H\u0014J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\"\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR(\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)\u00a8\u00063"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderVideoGreenSeekBar;", "Lcom/tencent/mm/plugin/finder/video/FinderLongVideoPlayerSeekBar;", "Lxm2/n9;", "", "getLayoutId", "Landroid/widget/ImageView;", "imgView", "Loh5/f0;", "setPlayButton", "", "isPlay", "setIsPlay", "_len", "setVideoTotalTime", "playTime", "setPlayTimeText", "target", "setProgress", "getCurrentProgress", "getMaxProgress", "Lxm2/m9;", "callback", "setSeekBarCallback", "Landroid/widget/TextView;", ExifInterface.LONGITUDE_WEST, "Landroid/widget/TextView;", "getRelativeTotalTimeTv", "()Landroid/widget/TextView;", "setRelativeTotalTimeTv", "(Landroid/widget/TextView;)V", "relativeTotalTimeTv", "p0", "getRelativeCurrentTimeTv", "setRelativeCurrentTimeTv", "relativeCurrentTimeTv", "Lkotlin/Function0;", "x0", "Ldi5/a;", "getOnPauseClickListener", "()Ldi5/a;", "setOnPauseClickListener", "(Ldi5/a;)V", "onPauseClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderVideoGreenSeekBar extends FinderLongVideoPlayerSeekBar implements n9 {
    public String V;

    /* renamed from: W, reason: from kotlin metadata */
    public TextView relativeTotalTimeTv;

    /* renamed from: l1, reason: collision with root package name */
    public final int f122921l1;

    /* renamed from: p0, reason: collision with root package name and from kotlin metadata */
    public TextView relativeCurrentTimeTv;

    /* renamed from: p1, reason: collision with root package name */
    public int f122923p1;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f122924q1;

    /* renamed from: x0, reason: collision with root package name and from kotlin metadata */
    public a onPauseClickListener;

    /* renamed from: y0, reason: collision with root package name */
    public m9 f122926y0;

    public FinderVideoGreenSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.V = "";
        this.onPauseClickListener = k7.f425024d;
        this.f122921l1 = 500;
    }

    @Override // xm2.n9
    public void b(float f16) {
        x3 playStatusListener = getPlayStatusListener();
        if (playStatusListener != null) {
            playStatusListener.b(f16);
        }
    }

    @Override // xm2.n9
    public boolean d() {
        return true;
    }

    @Override // xm2.n9
    public void f(String source, boolean z16) {
        o.g(source, "source");
        if (this.f122924q1) {
            return;
        }
        this.onPauseClickListener.invoke();
        setIsPlay(false);
        this.f122924q1 = true;
    }

    @Override // xm2.n9
    /* renamed from: getCurrentProgress, reason: from getter */
    public int getF122923p1() {
        return this.f122923p1;
    }

    @Override // xm2.n9
    public /* bridge */ /* synthetic */ int getDragStyle() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public int getLayoutId() {
        return R.layout.b_w;
    }

    /* renamed from: getMaxProgress, reason: from getter */
    public int getF122921l1() {
        return this.f122921l1;
    }

    public final a getOnPauseClickListener() {
        return this.onPauseClickListener;
    }

    public final TextView getRelativeCurrentTimeTv() {
        return this.relativeCurrentTimeTv;
    }

    public final TextView getRelativeTotalTimeTv() {
        return this.relativeTotalTimeTv;
    }

    @Override // xm2.n9
    public void h(float f16, long j16, long j17) {
        A(j16);
        setProgress(d.b(f16 * this.f122921l1));
    }

    @Override // xm2.n9
    /* renamed from: i */
    public boolean getIsSeekBarTrackingTouch() {
        return false;
    }

    @Override // xm2.n9
    public void k(int i16, int i17) {
    }

    @Override // xm2.n9
    public boolean l() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar, xm2.n9
    public void onVideoEnded() {
        super.onVideoEnded();
        setProgress(0);
    }

    @Override // xm2.n9
    public void p(boolean z16) {
    }

    @Override // xm2.n9
    public void r(FeedData feed) {
        o.g(feed, "feed");
    }

    @Override // xm2.n9
    public void s(float f16, int i16, int i17) {
        setVideoTotalTime(i17);
        a(i16);
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, oq3.d
    public void setIsPlay(boolean z16) {
        if (this.f181004z == z16) {
            return;
        }
        super.setIsPlay(z16);
        this.f152724i.setImageResource(z16 ? R.drawable.f38463c45 : R.drawable.c46);
    }

    public final void setOnPauseClickListener(a aVar) {
        o.g(aVar, "<set-?>");
        this.onPauseClickListener = aVar;
    }

    public final void setPlayButton(ImageView imgView) {
        o.g(imgView, "imgView");
        this.f152724i = imgView;
        imgView.setImageResource(R.drawable.f38463c45);
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar
    public void setPlayTimeText(int i16) {
        String str = n(i16 / 60) + ':' + n(i16 % 60);
        TextView textView = this.relativeCurrentTimeTv;
        if (textView != null) {
            textView.setText(str);
        }
        this.f152725m.setText(str + this.V);
    }

    @Override // xm2.n9
    public void setProgress(int i16) {
        this.f122923p1 = Math.max(0, i16);
    }

    public final void setRelativeCurrentTimeTv(TextView textView) {
        this.relativeCurrentTimeTv = textView;
    }

    public final void setRelativeTotalTimeTv(TextView textView) {
        this.relativeTotalTimeTv = textView;
    }

    @Override // xm2.n9
    public void setSeekBarCallback(m9 callback) {
        o.g(callback, "callback");
        this.f122926y0 = callback;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, oq3.d, com.tencent.mm.pluginsdk.ui.f1
    public void setVideoTotalTime(int i16) {
        boolean z16 = this.f152727o != i16;
        super.setVideoTotalTime(i16);
        this.f152726n.setVisibility(8);
        TextView textView = this.relativeTotalTimeTv;
        if (textView != null) {
            textView.setText(this.f152726n.getText());
        }
        if (z16) {
            this.V = "/" + n(this.f152727o / 60) + ':' + n(this.f152727o % 60);
        }
    }

    @Override // xm2.n9
    /* renamed from: t, reason: from getter */
    public boolean getF122924q1() {
        return this.f122924q1;
    }

    @Override // xm2.n9
    public void u() {
    }

    @Override // xm2.n9
    public void v(String reason) {
        o.g(reason, "reason");
        if (this.f122924q1) {
            this.onPauseClickListener.invoke();
            setIsPlay(true);
            this.f122924q1 = false;
        }
    }

    public FinderVideoGreenSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.V = "";
        this.onPauseClickListener = k7.f425024d;
        this.f122921l1 = 500;
    }
}
