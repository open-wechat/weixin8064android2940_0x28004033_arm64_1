package com.tencent.mm.plugin.music.ui.view;

import aa3.a;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa3.q;
import oa3.r;
import oa3.s;
import q5.b;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002&\u0002B!\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010\"\u001a\u00020\u0006\u00a2\u0006\u0004\b#\u0010$B\u0019\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u00a2\u0006\u0004\b#\u0010%J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006R\"\u0010\u0012\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u00a8\u0006'"}, d2 = {"Lcom/tencent/mm/plugin/music/ui/view/MusicPlayerSeekBar;", "Landroid/widget/FrameLayout;", "Loa3/r;", "onSeekBarChange", "Loh5/f0;", "setOnSeekBarChange", "", "textSize", "setTextSize", "color", "setColor", "currentPos", "setProgress", "totalDuration", "setMaxProgress", "", "d", "Z", "isSeeking", "()Z", "setSeeking", "(Z)V", "Landroid/graphics/drawable/Drawable;", "e", "Landroid/graphics/drawable/Drawable;", "getThumbDrawable", "()Landroid/graphics/drawable/Drawable;", "setThumbDrawable", "(Landroid/graphics/drawable/Drawable;)V", "thumbDrawable", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "oa3/q", "plugin-music_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MusicPlayerSeekBar extends FrameLayout {

    /* renamed from: g, reason: collision with root package name */
    public static final q f142024g = new q(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public boolean isSeeking;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public Drawable thumbDrawable;

    /* renamed from: f, reason: collision with root package name */
    public final a f142027f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicPlayerSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c5d, (ViewGroup) this, false);
        addView(viewInflate);
        int i17 = R.id.cnx;
        TextView textView = (TextView) b.a(viewInflate, R.id.cnx);
        if (textView != null) {
            i17 = R.id.dgd;
            TextView textView2 = (TextView) b.a(viewInflate, R.id.dgd);
            if (textView2 != null) {
                i17 = R.id.g6n;
                View viewA = b.a(viewInflate, R.id.g6n);
                if (viewA != null) {
                    i17 = R.id.js6;
                    SeekBar seekBar = (SeekBar) b.a(viewInflate, R.id.js6);
                    if (seekBar != null) {
                        this.f142027f = new a((LinearLayout) viewInflate, textView, textView2, viewA, seekBar);
                        textView.setText("00:00");
                        textView2.setText("--:--");
                        this.thumbDrawable = getResources().getDrawable(R.drawable.asb);
                        x8.q(seekBar, 100, 100, 100, 100);
                        seekBar.setOnSeekBarChangeListener(new s(this));
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i17)));
    }

    public final Drawable getThumbDrawable() {
        return this.thumbDrawable;
    }

    public final void setColor(int i16) {
        a aVar = this.f142027f;
        TextView textView = aVar.f2065b;
        o.d(textView);
        textView.setTextColor(i16);
        TextView textView2 = aVar.f2066c;
        o.d(textView2);
        textView2.setTextColor(i16);
        SeekBar seekBar = aVar.f2068e;
        o.d(seekBar);
        seekBar.getProgressDrawable().setColorFilter(i16, PorterDuff.Mode.MULTIPLY);
        SeekBar seekBar2 = aVar.f2068e;
        o.d(seekBar2);
        seekBar2.getThumb().setColorFilter(i16, PorterDuff.Mode.MULTIPLY);
        Drawable drawable = this.thumbDrawable;
        o.d(drawable);
        drawable.setColorFilter(i16, PorterDuff.Mode.MULTIPLY);
        aVar.f2067d.setBackgroundColor(i16);
    }

    public final void setMaxProgress(int i16) {
        a aVar = this.f142027f;
        TextView textView = aVar.f2066c;
        o.d(textView);
        textView.setText(f142024g.a(i16));
        SeekBar seekBar = aVar.f2068e;
        o.d(seekBar);
        seekBar.setMax(i16);
    }

    public final void setOnSeekBarChange(r onSeekBarChange) {
        o.g(onSeekBarChange, "onSeekBarChange");
    }

    public final void setProgress(int i16) {
        if (this.isSeeking) {
            return;
        }
        a aVar = this.f142027f;
        TextView textView = aVar.f2065b;
        o.d(textView);
        textView.setText(f142024g.a(i16));
        SeekBar seekBar = aVar.f2068e;
        o.d(seekBar);
        seekBar.setProgress(i16);
        if (i16 > 0) {
            View view = aVar.f2067d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/music/ui/view/MusicPlayerSeekBar", "setProgress", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/music/ui/view/MusicPlayerSeekBar", "setProgress", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
    }

    public final void setSeeking(boolean z16) {
        this.isSeeking = z16;
    }

    public final void setTextSize(int i16) {
        a aVar = this.f142027f;
        TextView textView = aVar.f2065b;
        o.d(textView);
        float f16 = i16;
        textView.setTextSize(0, f16);
        TextView textView2 = aVar.f2066c;
        o.d(textView2);
        textView2.setTextSize(0, f16);
    }

    public final void setThumbDrawable(Drawable drawable) {
        this.thumbDrawable = drawable;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicPlayerSeekBar(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }
}
