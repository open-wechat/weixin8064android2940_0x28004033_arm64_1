package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u00a2\u0006\u0004\b\u001f\u0010 B#\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010\"\u001a\u00020!\u00a2\u0006\u0004\b\u001f\u0010#R\u001b\u0010\u0007\u001a\u00020\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\n\u001a\u00020\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001b\u0010\u000f\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u00108FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0017\u001a\u00020\u00108FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00108FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0013\u00a8\u0006$"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveAfterRecommendPanelView;", "Landroid/widget/FrameLayout;", "Landroid/widget/TextView;", "d", "Loh5/g;", "getTitleView", "()Landroid/widget/TextView;", "titleView", "e", "getJumpBtnText", "jumpBtnText", "Landroid/view/View;", "f", "getJumpBtn", "()Landroid/view/View;", "jumpBtn", "Landroid/view/ViewGroup;", "g", "getCardOne", "()Landroid/view/ViewGroup;", "cardOne", "h", "getCardTwo", "cardTwo", "i", "getCardThree", "cardThree", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveAfterRecommendPanelView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final oh5.g titleView;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final oh5.g jumpBtnText;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final oh5.g jumpBtn;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final oh5.g cardOne;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final oh5.g cardTwo;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final oh5.g cardThree;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveAfterRecommendPanelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.al9, (ViewGroup) this, true);
        this.titleView = oh5.h.a(new h1(this));
        this.jumpBtnText = oh5.h.a(new g1(this));
        this.jumpBtn = oh5.h.a(new f1(this));
        this.cardOne = oh5.h.a(new c1(this));
        this.cardTwo = oh5.h.a(new e1(this));
        this.cardThree = oh5.h.a(new d1(this));
    }

    public final ViewGroup getCardOne() {
        Object value = this.cardOne.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup getCardThree() {
        Object value = this.cardThree.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup getCardTwo() {
        Object value = this.cardTwo.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final View getJumpBtn() {
        Object value = this.jumpBtn.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final TextView getJumpBtnText() {
        Object value = this.jumpBtnText.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView getTitleView() {
        Object value = this.titleView.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveAfterRecommendPanelView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.al9, (ViewGroup) this, true);
        this.titleView = oh5.h.a(new h1(this));
        this.jumpBtnText = oh5.h.a(new g1(this));
        this.jumpBtn = oh5.h.a(new f1(this));
        this.cardOne = oh5.h.a(new c1(this));
        this.cardTwo = oh5.h.a(new e1(this));
        this.cardThree = oh5.h.a(new d1(this));
    }
}
