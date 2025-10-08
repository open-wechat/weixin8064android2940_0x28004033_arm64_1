package com.tencent.mm.plugin.finder.view.indictor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import fo2.e;
import go2.b;
import go2.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import s65.n1;
import s65.o1;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u00a2\u0006\u0004\b&\u0010'B%\b\u0016\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\u0006\u0010(\u001a\u00020\u0007\u00a2\u0006\u0004\b&\u0010)J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0016R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010!\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u001d\u00a8\u0006*"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/indictor/FinderMediaBannerIndicator;", "Landroid/widget/LinearLayout;", "Ls65/o1;", "", "isShow", "Loh5/f0;", "setShowOnlyOneIndicator", "", "count", "setCount", "getCount", "i", "setCurrentIndex", "getCurrentIndex", "Landroid/view/View;", "getView", "Ls65/n1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnSelectedPageListener", "getOnSelectedPageListener", "Landroid/widget/TextView;", "d", "Loh5/g;", "getIndicatorTv", "()Landroid/widget/TextView;", "indicatorTv", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "e", "getIndicatorLeft", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "indicatorLeft", "f", "getIndicatorRight", "indicatorRight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMediaBannerIndicator extends LinearLayout implements o1 {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g indicatorTv;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g indicatorLeft;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g indicatorRight;

    /* renamed from: g, reason: collision with root package name */
    public n1 f124392g;

    /* renamed from: h, reason: collision with root package name */
    public int f124393h;

    /* renamed from: i, reason: collision with root package name */
    public int f124394i;

    public FinderMediaBannerIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(getContext()).inflate(R.layout.b2g, (ViewGroup) this, true);
        this.indicatorTv = h.a(new c(this));
        this.indicatorLeft = h.a(new go2.a(this));
        this.indicatorRight = h.a(new b(this));
    }

    private final WeImageView getIndicatorLeft() {
        Object value = this.indicatorLeft.getValue();
        o.f(value, "getValue(...)");
        return (WeImageView) value;
    }

    private final WeImageView getIndicatorRight() {
        Object value = this.indicatorRight.getValue();
        o.f(value, "getValue(...)");
        return (WeImageView) value;
    }

    private final TextView getIndicatorTv() {
        Object value = this.indicatorTv.getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // s65.o1
    /* renamed from: getCount, reason: from getter */
    public int getF124393h() {
        return this.f124393h;
    }

    /* renamed from: getCurrentIndex, reason: from getter */
    public int getF124394i() {
        return this.f124394i;
    }

    /* renamed from: getOnSelectedPageListener, reason: from getter */
    public n1 getF124392g() {
        return this.f124392g;
    }

    @Override // s65.o1
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        n1 n1Var;
        n1 n1Var2;
        o.g(event, "event");
        if (event.getAction() == 1) {
            if (event.getX() <= getWidth() / 2) {
                int i16 = this.f124394i;
                if (i16 >= 1 && (n1Var2 = this.f124392g) != null) {
                    ((e) n1Var2).a(i16 - 1);
                }
            } else {
                int i17 = this.f124394i;
                if (i17 + 1 < this.f124393h && (n1Var = this.f124392g) != null) {
                    ((e) n1Var).a(i17 + 1);
                }
            }
        }
        return true;
    }

    @Override // s65.o1
    public void setCount(int i16) {
        this.f124393h = i16;
        setCurrentIndex(0);
    }

    @Override // s65.o1
    public void setCurrentIndex(int i16) {
        int i17 = i16 + 1;
        int i18 = this.f124393h;
        int i19 = i17 > i18 ? 0 : i16;
        if (i18 == 1) {
            getIndicatorRight().setIconColor(getContext().getResources().getColor(R.color.f36078u1));
            getIndicatorLeft().setIconColor(getContext().getResources().getColor(R.color.f36078u1));
        } else if (i19 == 0) {
            getIndicatorLeft().setIconColor(getContext().getResources().getColor(R.color.f36078u1));
            getIndicatorRight().setIconColor(getContext().getResources().getColor(R.color.f36083u6));
        } else if (i19 + 1 == i18) {
            getIndicatorRight().setIconColor(getContext().getResources().getColor(R.color.f36078u1));
            getIndicatorLeft().setIconColor(getContext().getResources().getColor(R.color.f36083u6));
        }
        this.f124394i = i16;
        getIndicatorTv().setText((i19 + 1) + " / " + this.f124393h);
    }

    @Override // s65.o1
    public void setOnSelectedPageListener(n1 listener) {
        o.g(listener, "listener");
        this.f124392g = listener;
    }

    @Override // s65.o1
    public void setShowOnlyOneIndicator(boolean z16) {
    }

    public FinderMediaBannerIndicator(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        LayoutInflater.from(getContext()).inflate(R.layout.b2g, (ViewGroup) this, true);
        this.indicatorTv = h.a(new c(this));
        this.indicatorLeft = h.a(new go2.a(this));
        this.indicatorRight = h.a(new b(this));
    }
}
