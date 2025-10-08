package com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.MCProgressImageView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.ad;
import cp0.r6;
import cp0.s6;
import cq0.a;
import gq0.b;
import gq0.d;
import gq0.e;
import gq0.f;
import gq0.h;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import mr0.s;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B'\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView;", "Landroid/widget/FrameLayout;", "Lcq0/a;", "callback", "Loh5/f0;", "setCaptionCallback", "Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/timeline/CaptionTimelineView;", "d", "Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/timeline/CaptionTimelineView;", "getTimelineView", "()Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/timeline/CaptionTimelineView;", "timelineView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "gq0/g", "gq0/h", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class CaptionView extends FrameLayout {

    /* renamed from: s */
    public static final /* synthetic */ int f65237s = 0;

    /* renamed from: d, reason: from kotlin metadata */
    public final CaptionTimelineView timelineView;

    /* renamed from: e */
    public final TextView f65239e;

    /* renamed from: f */
    public final View f65240f;

    /* renamed from: g */
    public final View f65241g;

    /* renamed from: h */
    public final TextView f65242h;

    /* renamed from: i */
    public final MCProgressImageView f65243i;

    /* renamed from: m */
    public final View f65244m;

    /* renamed from: n */
    public final View f65245n;

    /* renamed from: o */
    public final View f65246o;

    /* renamed from: p */
    public final ViewGroup f65247p;

    /* renamed from: q */
    public final int f65248q;

    /* renamed from: r */
    public a f65249r;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CaptionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public static final boolean a(CaptionView captionView, qo0.a aVar) {
        captionView.getClass();
        r6 r6Var = s6.f205032d;
        View viewFindViewWithTag = captionView.f65247p.findViewWithTag(aVar);
        r6Var.getClass();
        return o.a(viewFindViewWithTag != null ? Float.valueOf(viewFindViewWithTag.getAlpha()) : null, 1.0f);
    }

    public final void b(View view, boolean z16) {
        float f16;
        if (z16) {
            r6 r6Var = s6.f205032d;
            f16 = 1.0f;
        } else {
            r6 r6Var2 = s6.f205032d;
            f16 = 0.3f;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "setEditItemEnabled", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "setEditItemEnabled", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setEnabled(z16);
    }

    public final void c(float f16) {
        int i16 = (int) (f16 * 100);
        this.f65243i.setProgress(i16);
        this.f65242h.setText(getContext().getString(R.string.m_a, Integer.valueOf(i16)));
    }

    public final CaptionTimelineView getTimelineView() {
        return this.timelineView;
    }

    public final void setCaptionCallback(a callback) {
        o.g(callback, "callback");
        this.f65249r = callback;
    }

    public /* synthetic */ CaptionView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CaptionView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f65248q = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 40);
        ad.b(context).inflate(R.layout.doi, this);
        View viewFindViewById = findViewById(R.id.qbw);
        o.f(viewFindViewById, "findViewById(...)");
        this.timelineView = (CaptionTimelineView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.r9a);
        o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f65239e = textView;
        View viewFindViewById3 = findViewById(R.id.r5a);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f65240f = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.r7f);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f65241g = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.r97);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f65242h = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.r7c);
        o.f(viewFindViewById6, "findViewById(...)");
        MCProgressImageView mCProgressImageView = (MCProgressImageView) viewFindViewById6;
        this.f65243i = mCProgressImageView;
        mCProgressImageView.setProgressColor(R.color.ac8);
        View viewFindViewById7 = findViewById(R.id.r95);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f65244m = viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.r7g);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f65245n = viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.r7h);
        o.f(viewFindViewById9, "findViewById(...)");
        this.f65246o = viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.r5g);
        o.f(viewFindViewById10, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById10;
        this.f65247p = viewGroup;
        s sVar = s.f306316a;
        viewGroup.addView(sVar.a(viewGroup, qo0.a.f338309e, R.string.ll8, R.drawable.cmv, context.getResources().getDimensionPixelSize(R.dimen.dv), new gq0.a(this)));
        View view = new View(context);
        view.setTag(h.f255314d);
        LinearLayoutCompat.LayoutParams layoutParams = new LinearLayoutCompat.LayoutParams(context.getResources().getDimensionPixelSize(R.dimen.bh), context.getResources().getDimensionPixelSize(R.dimen.cs));
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.c8);
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = context.getResources().getDimensionPixelSize(R.dimen.dv);
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(-1);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(0.1f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewGroup.addView(view);
        viewGroup.addView(sVar.a(viewGroup, qo0.a.f338322u, R.string.hk, R.drawable.lr, context.getResources().getDimensionPixelSize(R.dimen.dv), new b(this)));
        viewGroup.addView(sVar.a(viewGroup, qo0.a.f338323v, R.string.iu, R.drawable.n3, context.getResources().getDimensionPixelSize(R.dimen.dv), new gq0.c(this)));
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        if (layoutParams2 != null) {
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
            ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = sVar.b(this) + m.a(context).getDimensionPixelSize(R.dimen.ag2);
            viewGroup.setLayoutParams(layoutParams3);
            textView.setOnClickListener(new d(this));
            viewFindViewById7.setOnClickListener(new e(this));
            viewFindViewById3.setOnClickListener(new f(this));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }
}
