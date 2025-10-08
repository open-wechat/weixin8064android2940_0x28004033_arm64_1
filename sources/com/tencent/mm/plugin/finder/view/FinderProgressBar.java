package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016B#\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\b\u0015\u0010\u0019R#\u0010\t\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00038BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderProgressBar;", "Landroid/widget/FrameLayout;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/widget/SeekBar;", "kotlin.jvm.PlatformType", "f", "Loh5/g;", "getSeekBar", "()Landroid/widget/SeekBar;", "seekBar", "g", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "getListener", "()Landroid/widget/SeekBar$OnSeekBarChangeListener;", "setListener", "(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FinderProgressBar extends FrameLayout implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f123619h = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f123620d;

    /* renamed from: e, reason: collision with root package name */
    public float f123621e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final oh5.g seekBar;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public SeekBar.OnSeekBarChangeListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.f45157ba2, (ViewGroup) this, true);
        SeekBar seekBar = (SeekBar) findViewById(R.id.mhc);
        if (seekBar != null) {
            setAlpha(0.0f);
            seekBar.setOnTouchListener(ig.f124357d);
        }
        setOnLongClickListener(new jg(this));
        this.seekBar = oh5.h.a(new kg(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SeekBar getSeekBar() {
        return (SeekBar) this.seekBar.getValue();
    }

    public final void b(boolean z16, long j16) {
        if (z16) {
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.listener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStartTrackingTouch(getSeekBar());
            }
            animate().cancel();
            animate().alpha(1.0f).withStartAction(new lg(this)).setListener(new mg(this)).setDuration(300L).alpha(1.0f).setStartDelay(j16).start();
            return;
        }
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener2 = this.listener;
        if (onSeekBarChangeListener2 != null) {
            onSeekBarChangeListener2.onStopTrackingTouch(getSeekBar());
        }
        animate().cancel();
        animate().alpha(0.0f).setListener(new ng(this)).setDuration(300L).setStartDelay(j16).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (this.f123620d && event.getAction() == 0) {
            animate().cancel();
            setAlpha(1.0f);
        } else if (event.getAction() == 1 || event.getAction() == 3) {
            if (this.f123620d) {
                b(false, 0L);
            }
        } else if (event.getAction() == 2 && this.f123620d) {
            float x16 = this.f123621e - event.getX();
            float fAbs = Math.abs(x16);
            float progress = getSeekBar().getProgress();
            if (x16 >= 0.0f) {
                fAbs = -fAbs;
            }
            getSeekBar().setProgress((int) (progress + fAbs));
        }
        this.f123621e = event.getX();
        return super.dispatchTouchEvent(event);
    }

    public final SeekBar.OnSeekBarChangeListener getListener() {
        return this.listener;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.listener;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onProgressChanged(seekBar, i16, z16);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
    }

    public final void setListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.listener = onSeekBarChangeListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProgressBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.f45157ba2, (ViewGroup) this, true);
        SeekBar seekBar = (SeekBar) findViewById(R.id.mhc);
        if (seekBar != null) {
            setAlpha(0.0f);
            seekBar.setOnTouchListener(ig.f124357d);
        }
        setOnLongClickListener(new jg(this));
        this.seekBar = oh5.h.a(new kg(this));
    }
}
