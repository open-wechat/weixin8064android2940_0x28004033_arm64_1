package com.tencent.mm.plugin.finder.live.plugin.view.audio;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveReplayUI;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wi0.h;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001@B\u0011\b\u0016\u0012\u0006\u00108\u001a\u000207\u00a2\u0006\u0004\b9\u0010:B\u001b\b\u0016\u0012\u0006\u00108\u001a\u000207\u0012\b\u0010<\u001a\u0004\u0018\u00010;\u00a2\u0006\u0004\b9\u0010=B#\b\u0016\u0012\u0006\u00108\u001a\u000207\u0012\b\u0010<\u001a\u0004\u0018\u00010;\u0012\u0006\u0010>\u001a\u00020\u0011\u00a2\u0006\u0004\b9\u0010?J\u001c\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u00060\u0004R\u00020\u0000H\u0002J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bJ\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000bJ(\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0014J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u000e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bJ\b\u0010\u0019\u001a\u00020\u0006H\u0014R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u00118\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b$\u0010\u001eR\u0016\u0010%\u001a\u00020!8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010&\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b&\u0010'R \u0010)\u001a\f\u0012\b\u0012\u00060\u0004R\u00020\u00000(8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b)\u0010*R\"\u0010+\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00101\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010\u000f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000f\u0010'R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\f\u0010'\u00a8\u0006A"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/plugin/view/audio/FinderLiveAudioWaveView;", "Landroid/view/View;", "Landroid/graphics/Canvas;", "canvas", "Lcom/tencent/mm/plugin/finder/live/plugin/view/audio/FinderLiveAudioWaveView$Wave;", "wave", "Loh5/f0;", "drawWave", "", "percent", "drawWaveInternal", "", "isQuickMode", "changeMode", "waveStart", "leftToRight", "setWaveStart", "", "w", "h", "oldw", "oldh", "onSizeChanged", "onDraw", "getAlpha", "onDetachedFromWindow", "", "TAG", "Ljava/lang/String;", "centerRadius", "I", "maxRadius", "NORMAL_INTERVAL", "", "NORMAL_DURATION", "J", "waveIntervalTime", "waveDuration", "running", "Z", "", "waveList", "Ljava/util/List;", "waveWidth", "F", "getWaveWidth", "()F", "setWaveWidth", "(F)V", "arcWidth", "getArcWidth", "setArcWidth", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Paint;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attributeSet", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Wave", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FinderLiveAudioWaveView extends View {
    private final long NORMAL_DURATION;
    private final int NORMAL_INTERVAL;
    private final String TAG;
    private float arcWidth;
    private int centerRadius;
    private boolean isQuickMode;
    private boolean leftToRight;
    private int maxRadius;
    private final Paint paint;
    private boolean running;
    private long waveDuration;
    private int waveIntervalTime;
    private List<Wave> waveList;
    private float waveWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveAudioWaveView(Context context) {
        this(context, null);
        o.g(context, "context");
    }

    private final void drawWave(Canvas canvas, Wave wave) {
        drawWaveInternal(canvas, wave.getPercent());
    }

    private final void drawWaveInternal(Canvas canvas, float f16) {
        int alpha = getAlpha(f16);
        if (!this.leftToRight) {
            Paint paint = this.paint;
            if (alpha < 0) {
                alpha = 0;
            }
            paint.setAlpha(alpha);
            Paint paint2 = this.paint;
            float f17 = this.waveWidth;
            paint2.setStrokeWidth((f17 / 3.0f) + (((f17 * 2.0f) / 3.0f) * f16));
            this.paint.setStyle(Paint.Style.STROKE);
            float width = getWidth() * (1.0f - f16);
            canvas.drawArc(width - (this.arcWidth * f16), (getHeight() / 2.0f) - ((getHeight() / 2.0f) * f16), width, (getHeight() / 2.0f) + ((getHeight() / 2.0f) * f16), 100.0f, 160.0f, false, this.paint);
            return;
        }
        Paint paint3 = this.paint;
        if (alpha < 0) {
            alpha = 0;
        }
        paint3.setAlpha(alpha);
        Paint paint4 = this.paint;
        float f18 = this.waveWidth;
        paint4.setStrokeWidth((f18 / 3.0f) + (((f18 * 2.0f) / 3.0f) * f16));
        this.paint.setStyle(Paint.Style.STROKE);
        float width2 = getWidth() * f16;
        canvas.drawArc(width2, (getHeight() / 2.0f) - ((getHeight() / 2.0f) * f16), width2 + (this.arcWidth * f16), (getHeight() / 2.0f) + ((getHeight() / 2.0f) * f16), -80.0f, 160.0f, false, this.paint);
    }

    public static /* synthetic */ void setWaveStart$default(FinderLiveAudioWaveView finderLiveAudioWaveView, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z17 = true;
        }
        finderLiveAudioWaveView.setWaveStart(z16, z17);
    }

    public final void changeMode(boolean z16) {
        if (this.isQuickMode != z16) {
            if (z16) {
                this.waveIntervalTime = this.NORMAL_INTERVAL / 2;
                this.waveDuration = this.NORMAL_DURATION / 2;
            } else {
                this.waveIntervalTime = this.NORMAL_INTERVAL;
                this.waveDuration = this.NORMAL_DURATION;
            }
        }
        this.isQuickMode = z16;
    }

    public final int getAlpha(float percent) {
        return percent <= 0.4f ? (int) (637.5f * percent) : (int) (1274.9999f * (0.6f - percent));
    }

    public final float getArcWidth() {
        return this.arcWidth;
    }

    public final float getWaveWidth() {
        return this.waveWidth;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.running = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        this.paint.setAntiAlias(true);
        if (this.running) {
            Iterator<T> it = this.waveList.iterator();
            while (it.hasNext()) {
                drawWave(canvas, (Wave) it.next());
            }
        } else {
            for (int i16 = 1; i16 < 4; i16++) {
                drawWaveInternal(canvas, i16 * 0.13f);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        int iMin = (int) (Math.min(i16, i17) / 2.0f);
        if (iMin < this.maxRadius) {
            this.maxRadius = iMin;
        }
    }

    public final void setArcWidth(float f16) {
        this.arcWidth = f16;
    }

    public final void setWaveStart(boolean z16, boolean z17) {
        this.leftToRight = z17;
        if (!(getContext() instanceof FinderLiveReplayUI)) {
            boolean z18 = this.running;
            if (z16 == z18) {
                return;
            }
            if (z18 && !z16) {
                return;
            }
        }
        if (z16) {
            if (this.running) {
                return;
            }
            this.running = true;
            this.waveList.add(new Wave(true));
            return;
        }
        this.running = false;
        Iterator<T> it = this.waveList.iterator();
        while (it.hasNext()) {
            ((Wave) it.next()).cancelAnimation();
        }
        this.waveList.clear();
    }

    public final void setWaveWidth(float f16) {
        this.waveWidth = f16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveAudioWaveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveAudioWaveView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.TAG = "FinderLiveAudioWaveView";
        this.centerRadius = h.a(getContext(), 4.0f);
        this.maxRadius = h.a(getContext(), 14.0f);
        this.NORMAL_INTERVAL = 800;
        this.NORMAL_DURATION = 3000L;
        this.waveIntervalTime = 800;
        this.waveDuration = 3000L;
        this.waveList = new ArrayList();
        this.waveWidth = a3.f181960a.getResources().getDimension(R.dimen.f36462bl);
        this.arcWidth = a3.f181960a.getResources().getDimension(R.dimen.f36511cs);
        Paint paint = new Paint();
        this.paint = paint;
        this.leftToRight = true;
        paint.setColor(getResources().getColor(R.color.f35393an));
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\n\u0010\bR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\r\u0010\u000eR*\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00048\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/plugin/view/audio/FinderLiveAudioWaveView$Wave;", "", "Loh5/f0;", "cancelAnimation", "", "getCurrentRadius", "", "isAnim", "Z", "()Z", "hasCreateNewWave", "Landroid/animation/ObjectAnimator;", "kotlin.jvm.PlatformType", "createWaveAnimation", "Landroid/animation/ObjectAnimator;", "value", "percent", "F", "getPercent", "()F", "setPercent", "(F)V", "<init>", "(Lcom/tencent/mm/plugin/finder/live/plugin/view/audio/FinderLiveAudioWaveView;Z)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
    public final class Wave {
        private final ObjectAnimator createWaveAnimation;
        private boolean hasCreateNewWave;
        private final boolean isAnim;
        private float percent;

        public Wave(boolean z16) {
            this.isAnim = z16;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "percent", 0.1f, 1.0f);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.setDuration(FinderLiveAudioWaveView.this.waveDuration);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.tencent.mm.plugin.finder.live.plugin.view.audio.FinderLiveAudioWaveView$Wave$createWaveAnimation$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    o.g(animation, "animation");
                    if (finderLiveAudioWaveView.running) {
                        finderLiveAudioWaveView.waveList.remove(this);
                    }
                }
            });
            this.createWaveAnimation = objectAnimatorOfFloat;
            if (z16) {
                objectAnimatorOfFloat.start();
            }
        }

        public final void cancelAnimation() {
            this.createWaveAnimation.cancel();
        }

        public final float getCurrentRadius() {
            return FinderLiveAudioWaveView.this.centerRadius + (this.percent * (FinderLiveAudioWaveView.this.maxRadius - FinderLiveAudioWaveView.this.centerRadius));
        }

        public final float getPercent() {
            return this.percent;
        }

        /* renamed from: isAnim, reason: from getter */
        public final boolean getIsAnim() {
            return this.isAnim;
        }

        public final void setPercent(float f16) {
            this.percent = f16;
            if (FinderLiveAudioWaveView.this.running && f16 >= FinderLiveAudioWaveView.this.waveIntervalTime / FinderLiveAudioWaveView.this.waveDuration && !this.hasCreateNewWave) {
                if (FinderLiveAudioWaveView.this.isShown()) {
                    FinderLiveAudioWaveView.this.waveList.add(FinderLiveAudioWaveView.this.new Wave(this.isAnim));
                } else {
                    FinderLiveAudioWaveView.this.waveList.clear();
                    FinderLiveAudioWaveView.this.running = false;
                    cancelAnimation();
                }
                this.hasCreateNewWave = true;
            }
            FinderLiveAudioWaveView.this.invalidate();
        }

        public /* synthetic */ Wave(FinderLiveAudioWaveView finderLiveAudioWaveView, boolean z16, int i16, i iVar) {
            this((i16 & 1) != 0 ? false : z16);
        }
    }
}
