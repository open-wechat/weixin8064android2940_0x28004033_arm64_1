package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RingProgressView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0019\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderPostRemindLayout;", "Landroid/widget/FrameLayout;", "", "margin", "Loh5/f0;", "setTipsLayoutMargin", "textResId", "setTitle", "rootWidth", "setCapsuleSize", "progress", "setProgress", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/plugin/finder/view/wf", "com/tencent/mm/plugin/finder/view/xf", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FinderPostRemindLayout extends FrameLayout {
    public xf A;
    public wf B;

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f123579d;

    /* renamed from: e, reason: collision with root package name */
    public final FrameLayout f123580e;

    /* renamed from: f, reason: collision with root package name */
    public final RingProgressView f123581f;

    /* renamed from: g, reason: collision with root package name */
    public final LinearLayout f123582g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f123583h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f123584i;

    /* renamed from: m, reason: collision with root package name */
    public final WeImageView f123585m;

    /* renamed from: n, reason: collision with root package name */
    public final WeImageView f123586n;

    /* renamed from: o, reason: collision with root package name */
    public final int f123587o;

    /* renamed from: p, reason: collision with root package name */
    public final int f123588p;

    /* renamed from: q, reason: collision with root package name */
    public final int f123589q;

    /* renamed from: r, reason: collision with root package name */
    public final int f123590r;

    /* renamed from: s, reason: collision with root package name */
    public final int f123591s;

    /* renamed from: t, reason: collision with root package name */
    public final int f123592t;

    /* renamed from: u, reason: collision with root package name */
    public final int f123593u;

    /* renamed from: v, reason: collision with root package name */
    public final int f123594v;

    /* renamed from: w, reason: collision with root package name */
    public final int f123595w;

    /* renamed from: x, reason: collision with root package name */
    public final int f123596x;

    /* renamed from: y, reason: collision with root package name */
    public final int f123597y;

    /* renamed from: z, reason: collision with root package name */
    public final int f123598z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderPostRemindLayout(Context context) throws Resources.NotFoundException {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(getContext());
        this.f123587o = pgVarA.f196354a - getContext().getResources().getDimensionPixelSize(R.dimen.f36526d7);
        this.f123588p = getContext().getResources().getDimensionPixelSize(R.dimen.am6);
        this.f123589q = getContext().getResources().getDimensionPixelSize(R.dimen.f36543dn);
        this.f123590r = getContext().getResources().getDimensionPixelSize(R.dimen.f36520d1);
        this.f123591s = getContext().getResources().getDimensionPixelSize(R.dimen.f36526d7);
        this.f123592t = getContext().getResources().getDimensionPixelSize(R.dimen.f36511cs);
        this.f123593u = getContext().getResources().getDimensionPixelSize(R.dimen.f36506cn);
        this.f123594v = getContext().getResources().getDimensionPixelSize(R.dimen.f36490c9);
        this.f123595w = getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv);
        this.f123596x = getContext().getResources().getDimensionPixelSize(R.dimen.f36462bl);
        getContext().getResources().getDimensionPixelSize(R.dimen.f36459bj);
        this.f123597y = getContext().getResources().getDimensionPixelSize(R.dimen.f36518cz);
        this.f123598z = getContext().getResources().getDimensionPixelSize(R.dimen.f36460am3);
        this.A = xf.f125313d;
        this.B = wf.f125257d;
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.e1z, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.t5o);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        this.f123579d = viewGroup;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 1;
        View viewFindViewById2 = findViewById(R.id.t5n);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f123580e = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.t5p);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f123581f = (RingProgressView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.t5r);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f123582g = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.t5s);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        this.f123583h = textView;
        View viewFindViewById6 = findViewById(R.id.t5q);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f123584i = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.t5l);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f123585m = (WeImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.t5m);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f123586n = (WeImageView) viewFindViewById8;
        com.tencent.mm.ui.sj.b(textView);
    }

    private final void setCapsuleSize(int i16) {
        if (this.A != xf.f125313d) {
            return;
        }
        this.A = xf.f125315f;
        e(i16, this.f123590r);
        FrameLayout frameLayout = this.f123580e;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        int i17 = this.f123592t;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = i17;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = i17;
        int i18 = this.f123596x;
        layoutParams2.setMarginStart(i18);
        frameLayout.setLayoutParams(layoutParams2);
        this.f123581f.setStrokeWidth(this.f123598z);
        int i19 = this.f123595w;
        setTipsLayoutMargin(i19);
        this.f123583h.setTextSize(1, 14.0f);
        WeImageView weImageView = this.f123585m;
        ViewGroup.LayoutParams layoutParams3 = weImageView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        ((ViewGroup.MarginLayoutParams) layoutParams4).width = i19;
        ((ViewGroup.MarginLayoutParams) layoutParams4).height = this.f123594v;
        layoutParams4.setMarginEnd(i18);
        weImageView.setLayoutParams(layoutParams4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTipsLayoutMargin(int i16) {
        LinearLayout linearLayout = this.f123582g;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginStart(i16);
        linearLayout.setLayoutParams(layoutParams2);
    }

    private final void setTitle(int i16) {
        TextView textView = this.f123583h;
        if (i16 > 0) {
            textView.setText(getContext().getResources().getString(i16));
        }
        com.tencent.mm.ui.sj.c(textView);
    }

    public final void b() {
        this.B = wf.f125259f;
        c(R.raw.exclamation_mark_circle_filled, R.color.Red_100);
        setTitle(R.string.nqt);
        this.f123584i.setVisibility(this.A == xf.f125315f ? 8 : 0);
        e(getContext().getResources().getDimensionPixelSize(R.dimen.f36482c2), this.f123590r);
        setTipsLayoutMargin(this.f123596x);
    }

    public final void c(int i16, int i17) {
        this.f123581f.setVisibility(8);
        WeImageView weImageView = this.f123586n;
        weImageView.setVisibility(0);
        weImageView.setImageResource(i16);
        Context context = getContext();
        Object obj = u3.j.f369215a;
        weImageView.setIconColor(u3.f.a(context, i17));
    }

    public final void d() {
        setTitle(R.string.nqs);
        this.f123584i.setVisibility(this.A == xf.f125315f ? 8 : 0);
        setTipsLayoutMargin(this.f123595w);
    }

    public final void e(int i16, int i17) {
        ViewGroup viewGroup = this.f123579d;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.f(layoutParams, "getLayoutParams(...)");
        layoutParams.width = i16;
        layoutParams.height = i17;
        viewGroup.setLayoutParams(layoutParams);
    }

    public final void f() {
        this.B = wf.f125258e;
        c(R.raw.checkmark_circle_filled, R.color.Brand_100);
        setTitle(R.string.nqu);
        this.f123584i.setVisibility(this.A == xf.f125315f ? 8 : 0);
        setTipsLayoutMargin(this.f123596x);
    }

    public final void g(boolean z16) {
        if (this.A != xf.f125313d) {
            return;
        }
        if (!z16) {
            setCapsuleSize(this.f123588p);
            d();
        } else {
            this.A = xf.f125314e;
            vi2.t tVar = vi2.t.f382381d;
            oh5.g gVar = c70.f119444a;
            ah0.v.T(((Number) ((o32.g) ((oh5.n) c70.K).getValue()).p()).longValue() * 1000, new ag(this));
        }
    }

    public final void h() {
        setCapsuleSize(getContext().getResources().getDimensionPixelSize(R.dimen.f36482c2));
        b();
    }

    public final void i() {
        setCapsuleSize(getContext().getResources().getDimensionPixelSize(R.dimen.f36478am5));
        f();
    }

    public final void setProgress(int i16) {
        RingProgressView ringProgressView = this.f123581f;
        if (ringProgressView.getProgress() != i16) {
            ringProgressView.progress = i16;
            ringProgressView.invalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderPostRemindLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attributeSet, "attributeSet");
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(getContext());
        this.f123587o = pgVarA.f196354a - getContext().getResources().getDimensionPixelSize(R.dimen.f36526d7);
        this.f123588p = getContext().getResources().getDimensionPixelSize(R.dimen.am6);
        this.f123589q = getContext().getResources().getDimensionPixelSize(R.dimen.f36543dn);
        this.f123590r = getContext().getResources().getDimensionPixelSize(R.dimen.f36520d1);
        this.f123591s = getContext().getResources().getDimensionPixelSize(R.dimen.f36526d7);
        this.f123592t = getContext().getResources().getDimensionPixelSize(R.dimen.f36511cs);
        this.f123593u = getContext().getResources().getDimensionPixelSize(R.dimen.f36506cn);
        this.f123594v = getContext().getResources().getDimensionPixelSize(R.dimen.f36490c9);
        this.f123595w = getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv);
        this.f123596x = getContext().getResources().getDimensionPixelSize(R.dimen.f36462bl);
        getContext().getResources().getDimensionPixelSize(R.dimen.f36459bj);
        this.f123597y = getContext().getResources().getDimensionPixelSize(R.dimen.f36518cz);
        this.f123598z = getContext().getResources().getDimensionPixelSize(R.dimen.f36460am3);
        this.A = xf.f125313d;
        this.B = wf.f125257d;
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.e1z, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.t5o);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        this.f123579d = viewGroup;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 1;
        View viewFindViewById2 = findViewById(R.id.t5n);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f123580e = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.t5p);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f123581f = (RingProgressView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.t5r);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f123582g = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.t5s);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        this.f123583h = textView;
        View viewFindViewById6 = findViewById(R.id.t5q);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f123584i = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.t5l);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f123585m = (WeImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.t5m);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f123586n = (WeImageView) viewFindViewById8;
        com.tencent.mm.ui.sj.b(textView);
    }
}
