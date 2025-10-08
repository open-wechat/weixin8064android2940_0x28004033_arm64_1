package com.tencent.mm.plugin.backup.roambackup.ui.component;

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import ph1.l1;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u00a2\u0006\u0004\b\u001e\u0010\u001fB\u001b\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\b\u001e\u0010 J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0002J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0002J\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R#\u0010\u0018\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/component/StatusWithIconView;", "Landroid/widget/LinearLayout;", "", "dimId", "Loh5/f0;", "setIconSize", "setTextSize", "Landroid/widget/TextView;", "getStatusTv", "", "str", "setText", "resId", "color", "setTextColor", "colorId", "setTextColorRes", "setPaddingBetween", "Landroid/view/animation/Animation;", "kotlin.jvm.PlatformType", "f", "Loh5/g;", "getAnim", "()Landroid/view/animation/Animation;", "anim", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class StatusWithIconView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f87335d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f87336e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g anim;

    /* renamed from: g, reason: collision with root package name */
    public boolean f87338g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusWithIconView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        WeImageView weImageView = new WeImageView(context);
        this.f87335d = weImageView;
        TextView textView = new TextView(context);
        this.f87336e = textView;
        this.anim = h.a(new l1(context));
        setOrientation(0);
        setGravity(48);
        addView(weImageView);
        addView(textView);
        setIconSize(R.dimen.f36491ca);
        setTextSize(R.dimen.f36736j4);
        setPaddingBetween(R.dimen.f36462bl);
    }

    public static void e(StatusWithIconView statusWithIconView, int i16, Integer num, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            num = null;
        }
        statusWithIconView.a();
        WeImageView weImageView = statusWithIconView.f87335d;
        weImageView.setVisibility(0);
        if (num != null) {
            weImageView.s(i16, num.intValue());
        } else {
            weImageView.setImageResource(i16);
            weImageView.setClearColorFilter(true);
        }
    }

    private final Animation getAnim() {
        return (Animation) ((n) this.anim).getValue();
    }

    public final void a() {
        this.f87338g = false;
        WeImageView weImageView = this.f87335d;
        weImageView.clearAnimation();
        weImageView.setVisibility(8);
    }

    public final void b() {
        Integer numValueOf = Integer.valueOf(R.color.a9e);
        a();
        WeImageView weImageView = this.f87335d;
        weImageView.setVisibility(0);
        if (numValueOf == null) {
            weImageView.setImageResource(R.raw.spinner_green_16_outer_holo);
            weImageView.setClearColorFilter(true);
        } else {
            weImageView.s(R.raw.spinner_green_16_outer_holo, numValueOf.intValue());
        }
        weImageView.startAnimation(getAnim());
        this.f87338g = true;
    }

    public final void c() {
        Integer numValueOf = Integer.valueOf(R.color.a9e);
        a();
        WeImageView weImageView = this.f87335d;
        weImageView.setVisibility(0);
        if (numValueOf == null) {
            weImageView.setImageResource(R.raw.spinner_16_outer_holo);
            weImageView.setClearColorFilter(true);
        } else {
            weImageView.s(R.raw.spinner_16_outer_holo, numValueOf.intValue());
        }
        weImageView.startAnimation(getAnim());
        this.f87338g = true;
    }

    public final void d(int i16, ColorFilter colorFilter) {
        o.g(colorFilter, "colorFilter");
        a();
        WeImageView weImageView = this.f87335d;
        weImageView.setVisibility(0);
        weImageView.setImageResource(i16);
        weImageView.setColorFilter(colorFilter);
        weImageView.setEnableColorFilter(true);
    }

    /* renamed from: getStatusTv, reason: from getter */
    public final TextView getF87336e() {
        return this.f87336e;
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z16) {
        super.onVisibilityAggregated(z16);
        if (z16 && this.f87338g) {
            WeImageView weImageView = this.f87335d;
            if (weImageView.getVisibility() == 0 && weImageView.getAnimation() == null) {
                weImageView.startAnimation(getAnim());
            }
        }
    }

    public final void setIconSize(int i16) {
        int dimension = (int) getResources().getDimension(i16);
        WeImageView weImageView = this.f87335d;
        weImageView.getLayoutParams().height = dimension;
        weImageView.getLayoutParams().width = dimension;
    }

    public final void setPaddingBetween(int i16) {
        ViewGroup.LayoutParams layoutParams = this.f87336e.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).setMarginStart((int) getResources().getDimension(i16));
        ViewGroup.LayoutParams layoutParams2 = this.f87335d.getLayoutParams();
        o.e(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams2).topMargin = (int) getResources().getDimension(R.dimen.f36461bk);
    }

    public final void setText(CharSequence str) {
        o.g(str, "str");
        TextView textView = this.f87336e;
        textView.setText(str);
        textView.setVisibility(0);
    }

    public final void setTextColor(int i16) {
        this.f87336e.setTextColor(i16);
    }

    public final void setTextColorRes(int i16) {
        setTextColor(getContext().getColor(i16));
    }

    public final void setTextSize(int i16) {
        this.f87336e.setTextSize(0, getResources().getDimension(i16));
    }

    public final void setText(int i16) {
        TextView textView = this.f87336e;
        textView.setText(i16);
        textView.setVisibility(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StatusWithIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
