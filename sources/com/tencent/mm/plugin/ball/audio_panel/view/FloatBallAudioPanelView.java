package com.tencent.mm.plugin.ball.audio_panel.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import bv4.n0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import di1.i1;
import di1.j1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import qa0.t;
import s74.m0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B#\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u00a2\u0006\u0004\b\u0011\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/ball/audio_panel/view/FloatBallAudioPanelView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setOnCoverClickListener", "setOnCloseButtonClickListener", "", "d", "Loh5/g;", "getBlurImageSize", "()I", "blurImageSize", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class FloatBallAudioPanelView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g blurImageSize;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f87625e;

    /* renamed from: f, reason: collision with root package name */
    public View f87626f;

    /* renamed from: g, reason: collision with root package name */
    public View.OnClickListener f87627g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatBallAudioPanelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final int getBlurImageSize() {
        return ((Number) ((n) this.blurImageSize).getValue()).intValue();
    }

    public final void setOnCloseButtonClickListener(View.OnClickListener onClickListener) {
        View view = this.f87626f;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public final void setOnCoverClickListener(View.OnClickListener onClickListener) {
        this.f87627g = onClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallAudioPanelView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.blurImageSize = h.a(new i1(this));
        View viewInflate = ad.b(getContext()).inflate(R.layout.f45249bo1, this);
        this.f87625e = (ImageView) viewInflate.findViewById(R.id.g8k);
        this.f87626f = viewInflate.findViewById(R.id.g8i);
        ImageView imageView = this.f87625e;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.f87625e;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new j1(this));
        }
        ImageView imageView3 = this.f87625e;
        if (imageView3 != null) {
            imageView3.setImportantForAccessibility(2);
        }
        ImageView imageView4 = this.f87625e;
        if (imageView4 != null) {
            imageView4.setImageResource(((m0) ((t) n0.c(t.class))).Ba());
        }
    }
}
