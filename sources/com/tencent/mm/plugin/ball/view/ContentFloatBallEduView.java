package com.tencent.mm.plugin.ball.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import ki1.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018B#\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0019\u001a\u00020\t\u00a2\u0006\u0004\b\u0017\u0010\u001aJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\tJ\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/plugin/ball/view/ContentFloatBallEduView;", "Landroid/widget/FrameLayout;", "Landroid/widget/PopupWindow$OnDismissListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setDismissListener", "", MimeTypes.BASE_TYPE_TEXT, "setEduText", "", "marginOfRight", "setArrowIconPosition", "marginEnd", "setMarginEnd", "topOffsetY", "setTopOffsetY", "Landroid/view/ViewGroup$LayoutParams;", "params", "setLayoutParams", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ball-impl-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class ContentFloatBallEduView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public WeImageView f87981d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f87982e;

    /* renamed from: f, reason: collision with root package name */
    public View f87983f;

    /* renamed from: g, reason: collision with root package name */
    public int f87984g;

    /* renamed from: h, reason: collision with root package name */
    public int f87985h;

    /* renamed from: i, reason: collision with root package name */
    public PopupWindow.OnDismissListener f87986i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContentFloatBallEduView(Context context) {
        this(context, null);
        o.g(context, "context");
    }

    public final void setArrowIconPosition(int i16) {
        ViewGroup.LayoutParams layoutParams;
        WeImageView weImageView = this.f87981d;
        if (weImageView == null) {
            return;
        }
        if (weImageView == null || (layoutParams = weImageView.getLayoutParams()) == null) {
            layoutParams = null;
        } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(i16 + lk.a(getContext(), 21));
        }
        weImageView.setLayoutParams(layoutParams);
    }

    public final void setDismissListener(PopupWindow.OnDismissListener listener) {
        o.g(listener, "listener");
        this.f87986i = listener;
    }

    public final void setEduText(String text) {
        o.g(text, "text");
        TextView textView = this.f87982e;
        if (textView == null) {
            return;
        }
        textView.setText(text);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginEnd(this.f87985h - lk.a(getContext(), 13));
            marginLayoutParams.topMargin = this.f87984g - lk.a(getContext(), 21);
        }
        super.setLayoutParams(layoutParams);
    }

    public final void setMarginEnd(int i16) {
        this.f87985h = i16;
    }

    public final void setTopOffsetY(int i16) {
        this.f87984g = i16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContentFloatBallEduView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentFloatBallEduView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        ad.b(context).inflate(R.layout.f45246e93, this);
        this.f87981d = (WeImageView) findViewById(R.id.t6a);
        this.f87982e = (TextView) findViewById(R.id.t6e);
        View viewFindViewById = findViewById(R.id.t6b);
        this.f87983f = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new b(this));
        }
    }
}
