package com.tencent.mm.plugin.radar.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/radar/ui/RadarWaveView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-radar_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class RadarWaveView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f145835d;

    /* renamed from: e, reason: collision with root package name */
    public Animation f145836e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadarWaveView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }

    public final void a() {
        setVisibility(0);
        View view = this.f145835d;
        o.d(view);
        view.startAnimation(this.f145836e);
    }

    public final void b() {
        getMeasuredHeight();
        getMeasuredWidth();
        setVisibility(4);
        View view = this.f145835d;
        o.d(view);
        view.clearAnimation();
    }
}
