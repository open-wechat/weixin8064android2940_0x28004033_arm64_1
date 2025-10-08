package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0014J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0002H\u0016R8\u0010\u0016\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00040\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/tools/RedesignVideoPlayerSeekBarWithSeekbarAnimation;", "Lcom/tencent/mm/pluginsdk/ui/tools/RedesignVideoPlayerSeekBarWithAlphaAnimation;", "", "newHeight", "Loh5/f0;", "setSeekBarHeight", "getLayoutId", "", "speedRatio", "setSpeedRatio", "playTime", "setPlayTimeText", "_len", "setVideoTotalTime", "Lkotlin/Function2;", "", "q1", "Ldi5/p;", "getOnPlayTextUpdate", "()Ldi5/p;", "setOnPlayTextUpdate", "(Ldi5/p;)V", "onPlayTextUpdate", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-playvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class RedesignVideoPlayerSeekBarWithSeekbarAnimation extends RedesignVideoPlayerSeekBarWithAlphaAnimation {

    /* renamed from: q1, reason: from kotlin metadata */
    public di5.p onPlayTextUpdate;

    /* renamed from: r1 */
    public String f180995r1;

    /* renamed from: s1 */
    public String f180996s1;

    /* renamed from: t1 */
    public boolean f180997t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedesignVideoPlayerSeekBarWithSeekbarAnimation(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.onPlayTextUpdate = x6.f181508d;
        this.f180995r1 = "";
        this.f180996s1 = "";
    }

    private final void setSeekBarHeight(int i16) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ImageView imageView = this.f152722g;
        ViewGroup.LayoutParams layoutParams4 = null;
        if (imageView != null) {
            if (imageView == null || (layoutParams3 = imageView.getLayoutParams()) == null) {
                layoutParams3 = null;
            } else {
                layoutParams3.height = i16;
            }
            imageView.setLayoutParams(layoutParams3);
        }
        ImageView imageView2 = this.f152721f;
        if (imageView2 != null) {
            if (imageView2 == null || (layoutParams2 = imageView2.getLayoutParams()) == null) {
                layoutParams2 = null;
            } else {
                layoutParams2.height = i16;
            }
            imageView2.setLayoutParams(layoutParams2);
        }
        ImageView imageView3 = this.E;
        if (imageView3 == null) {
            return;
        }
        if (imageView3 != null && (layoutParams = imageView3.getLayoutParams()) != null) {
            layoutParams.height = i16;
            layoutParams4 = layoutParams;
        }
        imageView3.setLayoutParams(layoutParams4);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation
    public void D() {
        this.f180997t1 = false;
        setSeekBarHeight(fi5.d.b(getContext().getResources().getDimension(R.dimen.ais)));
        getSpeedRatioTextView().setVisibility(0);
        getSeekbarTimeArea().setVisibility(0);
        this.onPlayTextUpdate.invoke(null, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAlphaAnimation, com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation, com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public int getLayoutId() {
        return R.layout.eai;
    }

    public final di5.p getOnPlayTextUpdate() {
        return this.onPlayTextUpdate;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAlphaAnimation, com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation, com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public void m() {
        super.m();
        getSpeedRatioTextView().setOnTouchListener(new w6(this, getSpeedRatioTextView().getTextSize()));
    }

    public final void setOnPlayTextUpdate(di5.p pVar) {
        kotlin.jvm.internal.o.g(pVar, "<set-?>");
        this.onPlayTextUpdate = pVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar
    public void setPlayTimeText(int i16) {
        super.setPlayTimeText(i16);
        String str = String.valueOf(i16 / 60) + ':' + n(i16 % 60);
        if (this.f180997t1) {
            this.onPlayTextUpdate.invoke(str, this.f180996s1);
        }
        this.f180995r1 = str;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation
    public void setSpeedRatio(float f16) {
        super.setSpeedRatio(f16);
        if (f16 > 1.0f) {
            getSpeedRatioTextView().setShadowLayer(8.0f, 0.0f, 0.0f, getContext().getColor(R.color.BW_100_Alpha_0_8));
        } else {
            getSpeedRatioTextView().setShadowLayer(1.0f, 3.0f, 3.0f, getContext().getColor(R.color.BW_0_Alpha_0_2));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, oq3.d, com.tencent.mm.pluginsdk.ui.f1
    public void setVideoTotalTime(int i16) {
        super.setVideoTotalTime(i16);
        String str = String.valueOf(this.f152727o / 60) + ':' + n(this.f152727o % 60);
        if (this.f180997t1) {
            this.onPlayTextUpdate.invoke(this.f180995r1, str);
        }
        this.f180996s1 = str;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation
    public void z() {
        this.f180997t1 = true;
        setSeekBarHeight(fi5.d.b(getContext().getResources().getDimension(R.dimen.aih)));
        getSpeedRatioTextView().setVisibility(4);
        getSeekbarTimeArea().setVisibility(4);
        this.onPlayTextUpdate.invoke(this.f180995r1, this.f180996s1);
    }
}
