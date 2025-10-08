package com.tencent.mm.plugin.music.ui.view;

import android.content.Context;
import android.content.res.Resources;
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
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import oa3.g;
import oa3.h;
import oa3.i;
import oa3.j;
import oa3.k;
import q5.b;
import wc0.a;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001a\u0002B!\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0017\u0010\u0018B\u0019\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b\u0017\u0010\u0019J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006R\"\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/plugin/music/ui/view/MusicMainSeekBar;", "Landroid/widget/FrameLayout;", "Loa3/h;", "onSeekBarChange", "Loh5/f0;", "setOnSeekBarChange", "", "currentPos", "setProgress", "totalDuration", "setMaxProgress", "", "d", "Z", "isSeeking", "()Z", "setSeeking", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "oa3/g", "music-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MusicMainSeekBar extends FrameLayout {

    /* renamed from: h, reason: collision with root package name */
    public static final g f141999h = new g(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public boolean isSeeking;

    /* renamed from: e, reason: collision with root package name */
    public h f142001e;

    /* renamed from: f, reason: collision with root package name */
    public String f142002f;

    /* renamed from: g, reason: collision with root package name */
    public a f142003g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMainSeekBar(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f142002f = "04:00";
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.c4i, (ViewGroup) this, false);
        addView(viewInflate);
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        int i17 = R.id.mha;
        SeekBar seekBar = (SeekBar) b.a(viewInflate, R.id.mha);
        if (seekBar != null) {
            i17 = R.id.o7k;
            TextView textView = (TextView) b.a(viewInflate, R.id.o7k);
            if (textView != null) {
                i17 = R.id.o7l;
                TextView textView2 = (TextView) b.a(viewInflate, R.id.o7l);
                if (textView2 != null) {
                    this.f142003g = new a(linearLayout, linearLayout, seekBar, textView, textView2);
                    Drawable drawable = getResources().getDrawable(R.drawable.aqz);
                    h0 h0Var = new h0();
                    h0Var.f292782d = getResources().getDrawable(R.drawable.f38755ar0);
                    a aVar = this.f142003g;
                    if (aVar == null) {
                        o.o("seekBarBinding");
                        throw null;
                    }
                    aVar.f390420b.setOnTouchListener(new i(this));
                    a aVar2 = this.f142003g;
                    if (aVar2 == null) {
                        o.o("seekBarBinding");
                        throw null;
                    }
                    aVar2.f390421c.setOnSeekBarChangeListener(new j(this, h0Var, drawable));
                    a aVar3 = this.f142003g;
                    if (aVar3 == null) {
                        o.o("seekBarBinding");
                        throw null;
                    }
                    aVar3.f390421c.setOnTouchListener(k.f317532d);
                    return;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i17)));
    }

    public final void a(int i16) {
        a aVar = this.f142003g;
        if (aVar == null) {
            o.o("seekBarBinding");
            throw null;
        }
        TextView textView = aVar.f390423e;
        if (textView != null) {
            textView.setText(f141999h.a(i16));
        }
        a aVar2 = this.f142003g;
        if (aVar2 == null) {
            o.o("seekBarBinding");
            throw null;
        }
        TextView textView2 = aVar2.f390422d;
        if (textView2 == null) {
            return;
        }
        textView2.setText(String.valueOf(this.f142002f));
    }

    public final void setMaxProgress(int i16) {
        this.f142002f = f141999h.a(i16);
        a aVar = this.f142003g;
        if (aVar == null) {
            o.o("seekBarBinding");
            throw null;
        }
        aVar.f390421c.setMax(i16);
        m2.j("MicroMsg.MusicMainSeekBar", "maxDuration:" + this.f142002f + ", " + i16, null);
    }

    public final void setOnSeekBarChange(h onSeekBarChange) {
        o.g(onSeekBarChange, "onSeekBarChange");
        this.f142001e = onSeekBarChange;
    }

    public final void setProgress(int i16) {
        if (this.isSeeking) {
            return;
        }
        a(i16);
        a aVar = this.f142003g;
        if (aVar != null) {
            aVar.f390421c.setProgress(i16);
        } else {
            o.o("seekBarBinding");
            throw null;
        }
    }

    public final void setSeeking(boolean z16) {
        this.isSeeking = z16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicMainSeekBar(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }
}
