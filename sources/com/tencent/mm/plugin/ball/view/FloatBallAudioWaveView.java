package com.tencent.mm.plugin.ball.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import is4.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ki1.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0017B\u001b\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013B#\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b\u0012\u0010\u0016R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\b\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/ball/view/FloatBallAudioWaveView;", "Landroid/view/View;", "", "m", "F", "getWaveWidth", "()F", "setWaveWidth", "(F)V", "waveWidth", "n", "getArcWidth", "setArcWidth", "arcWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ki1/d0", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FloatBallAudioWaveView extends View {

    /* renamed from: d */
    public int f88031d;

    /* renamed from: e */
    public final int f88032e;

    /* renamed from: f */
    public final long f88033f;

    /* renamed from: g */
    public long f88034g;

    /* renamed from: h */
    public boolean f88035h;

    /* renamed from: i */
    public final List f88036i;

    /* renamed from: m, reason: from kotlin metadata */
    public float waveWidth;

    /* renamed from: n, reason: from kotlin metadata */
    public float arcWidth;

    /* renamed from: o */
    public final Paint f88039o;

    /* renamed from: p */
    public boolean f88040p;

    /* renamed from: q */
    public boolean f88041q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatBallAudioWaveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a(Canvas canvas, float f16) {
        int i16 = (int) (f16 <= 0.4f ? 637.5f * f16 : (0.6f - f16) * 1274.9999f);
        boolean z16 = this.f88040p;
        Paint paint = this.f88039o;
        if (z16) {
            if (i16 < 0) {
                i16 = 0;
            }
            paint.setAlpha(i16);
            float f17 = this.waveWidth;
            paint.setStrokeWidth((f17 / 3.0f) + (((f17 * 2.0f) / 3.0f) * f16));
            paint.setStyle(Paint.Style.STROKE);
            float width = getWidth() * f16;
            canvas.drawArc(width, (getHeight() / 2.0f) - ((getHeight() / 2.0f) * f16), width + (this.arcWidth * f16), (getHeight() / 2.0f) + ((getHeight() / 2.0f) * f16), -80.0f, 160.0f, false, paint);
            return;
        }
        if (i16 < 0) {
            i16 = 0;
        }
        paint.setAlpha(i16);
        float f18 = this.waveWidth;
        paint.setStrokeWidth((f18 / 3.0f) + (((f18 * 2.0f) / 3.0f) * f16));
        paint.setStyle(Paint.Style.STROKE);
        float width2 = getWidth() * (1.0f - f16);
        canvas.drawArc(width2 - (this.arcWidth * f16), (getHeight() / 2.0f) - ((getHeight() / 2.0f) * f16), width2, (getHeight() / 2.0f) + ((getHeight() / 2.0f) * f16), 100.0f, 160.0f, false, paint);
    }

    public final void b(boolean z16, boolean z17) {
        this.f88040p = z17;
        boolean z18 = this.f88035h;
        if (z16 != z18) {
            if (!z18 || z16) {
                List list = this.f88036i;
                if (z16) {
                    if (z18) {
                        return;
                    }
                    this.f88035h = true;
                    ((ArrayList) list).add(new d0(this, true));
                    return;
                }
                this.f88035h = false;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((d0) it.next()).f289704a.cancel();
                }
                ((ArrayList) list).clear();
            }
        }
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
        this.f88035h = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        this.f88039o.setAntiAlias(true);
        if (!this.f88035h) {
            for (int i16 = 1; i16 < 4; i16++) {
                a(canvas, i16 * 0.13f);
            }
        } else {
            Iterator it = this.f88036i.iterator();
            while (it.hasNext()) {
                ((d0) it.next()).getClass();
                a(canvas, 0.0f);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        int iMin = (int) (Math.min(i16, i17) / 2.0f);
        if (iMin < this.f88031d) {
            this.f88031d = iMin;
        }
    }

    public final void setArcWidth(float f16) {
        this.arcWidth = f16;
    }

    public final void setWaveWidth(float f16) {
        this.waveWidth = f16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallAudioWaveView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        a.a(getContext(), 4.0f);
        this.f88031d = a.a(getContext(), 14.0f);
        this.f88032e = 800;
        this.f88033f = 3000L;
        this.f88034g = 3000L;
        this.f88036i = new ArrayList();
        this.waveWidth = a3.f181960a.getResources().getDimension(R.dimen.bl);
        this.arcWidth = a3.f181960a.getResources().getDimension(R.dimen.cs);
        Paint paint = new Paint();
        this.f88039o = paint;
        this.f88040p = true;
        paint.setColor(getResources().getColor(R.color.an));
    }
}
