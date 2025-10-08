package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class AppCompatSeekBar extends SeekBar {

    /* renamed from: d, reason: collision with root package name */
    public final l0 f5230d;

    public AppCompatSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f35229ig);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        l0 l0Var = this.f5230d;
        Drawable drawable = l0Var.f5498e;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        SeekBar seekBar = l0Var.f5497d;
        if (drawable.setState(seekBar.getDrawableState())) {
            seekBar.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5230d.f5498e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f5230d.d(canvas);
    }

    public AppCompatSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        l0 l0Var = new l0(this);
        this.f5230d = l0Var;
        l0Var.a(attributeSet, i16);
    }
}
