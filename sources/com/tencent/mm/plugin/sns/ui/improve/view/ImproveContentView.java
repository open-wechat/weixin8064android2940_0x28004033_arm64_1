package com.tencent.mm.plugin.sns.ui.improve.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.span.w0;
import is4.a;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nz3.p;
import qz3.g;
import rz3.e;
import rz3.f;
import rz3.h;
import rz3.m;
import rz3.n;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0004B\u001d\b\u0016\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016B%\b\u0016\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\b\u0015\u0010\u0019J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\b\u0010\t\u001a\u0004\u0018\u00010\bR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8\u0006@BX\u0086.\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveContentView;", "Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveTranslateLayout;", "Landroid/view/View;", "getContentView", "Lrz3/e;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setStateChangeListener", "", "getContent", "Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveTextView;", "<set-?>", "q", "Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveTextView;", "getContentTv", "()Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveTextView;", "contentTv", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveContentView extends ImproveTranslateLayout {

    /* renamed from: y, reason: collision with root package name */
    public static int f159215y;

    /* renamed from: m, reason: collision with root package name */
    public final String f159216m;

    /* renamed from: n, reason: collision with root package name */
    public final String f159217n;

    /* renamed from: o, reason: collision with root package name */
    public final String f159218o;

    /* renamed from: p, reason: collision with root package name */
    public ImproveTextView f159219p;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public ImproveTextView contentTv;

    /* renamed from: r, reason: collision with root package name */
    public ImproveTextView f159221r;

    /* renamed from: s, reason: collision with root package name */
    public e f159222s;

    /* renamed from: t, reason: collision with root package name */
    public p f159223t;

    /* renamed from: u, reason: collision with root package name */
    public CharSequence f159224u;

    /* renamed from: v, reason: collision with root package name */
    public CharSequence f159225v;

    /* renamed from: w, reason: collision with root package name */
    public int f159226w;

    /* renamed from: x, reason: collision with root package name */
    public final Runnable f159227x;

    public ImproveContentView(Context context) {
        super(context);
        this.f159216m = "MicroMsg.Improve.ContentView[" + hashCode() + ']';
        String string = getContext().getString(R.string.j_3);
        o.f(string, "getString(...)");
        this.f159217n = string;
        String string2 = getContext().getString(R.string.j_2);
        o.f(string2, "getString(...)");
        this.f159218o = string2;
        o();
        this.f159227x = new m(this);
    }

    public static final void l(ImproveContentView improveContentView) {
        SnsMethodCalculate.markStartTimeMs("access$changeContentState", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        improveContentView.getClass();
        SnsMethodCalculate.markStartTimeMs("changeContentState", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        ImproveTextView improveTextView = improveContentView.f159221r;
        if (improveTextView == null) {
            o.o("opTv");
            throw null;
        }
        if (o.b(improveTextView.getTag(), 2)) {
            SnsMethodCalculate.markStartTimeMs("spreadContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
            ImproveTextView improveTextView2 = improveContentView.f159221r;
            if (improveTextView2 == null) {
                o.o("opTv");
                throw null;
            }
            improveTextView2.setTag(1);
            ImproveTextView improveTextView3 = improveContentView.f159221r;
            if (improveTextView3 == null) {
                o.o("opTv");
                throw null;
            }
            improveTextView3.setText(improveContentView.f159218o);
            improveContentView.getContentTv().setMaxLines(Integer.MAX_VALUE);
            SnsMethodCalculate.markEndTimeMs("spreadContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        } else if (improveContentView.f159222s == null) {
            improveContentView.p();
        } else {
            ImproveTextView view = improveContentView.getContentTv();
            int i16 = improveContentView.f159226w;
            Runnable extraActionRunnable = improveContentView.f159227x;
            SnsMethodCalculate.markStartTimeMs("onShrink", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$buildContentTextView$1");
            o.g(view, "view");
            o.g(extraActionRunnable, "extraActionRunnable");
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int i17 = iArr[1];
            g.f341232a.b(view, i17 + i16, i17 + view.getHeight(), 0, extraActionRunnable);
            SnsMethodCalculate.markEndTimeMs("onShrink", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$buildContentTextView$1");
        }
        ImproveTextView improveTextView4 = improveContentView.f159221r;
        if (improveTextView4 == null) {
            o.o("opTv");
            throw null;
        }
        Objects.toString(improveTextView4.getTag());
        SnsMethodCalculate.markEndTimeMs("changeContentState", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        SnsMethodCalculate.markEndTimeMs("access$changeContentState", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
    }

    public static final /* synthetic */ CharSequence m(ImproveContentView improveContentView) {
        SnsMethodCalculate.markStartTimeMs("access$getContent$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        CharSequence charSequence = improveContentView.f159224u;
        SnsMethodCalculate.markEndTimeMs("access$getContent$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        return charSequence;
    }

    public static final /* synthetic */ p n(ImproveContentView improveContentView) {
        SnsMethodCalculate.markStartTimeMs("access$getSnsInfo$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        p pVar = improveContentView.f159223t;
        SnsMethodCalculate.markEndTimeMs("access$getSnsInfo$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        return pVar;
    }

    public final CharSequence getContent() {
        SnsMethodCalculate.markStartTimeMs("getContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        CharSequence charSequence = this.f159224u;
        SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        return charSequence;
    }

    public final ImproveTextView getContentTv() {
        SnsMethodCalculate.markStartTimeMs("getContentTv", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        ImproveTextView improveTextView = this.contentTv;
        if (improveTextView != null) {
            SnsMethodCalculate.markEndTimeMs("getContentTv", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
            return improveTextView;
        }
        o.o("contentTv");
        throw null;
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout
    public View getContentView() {
        SnsMethodCalculate.markStartTimeMs("getContentView", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        SnsMethodCalculate.markEndTimeMs("getContentView", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        return null;
    }

    public final void o() {
        SnsMethodCalculate.markStartTimeMs("inflateXml", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        setPadding(0, -3, 0, 0);
        ImproveTextView improveTextView = new ImproveTextView(getContext());
        this.f159219p = improveTextView;
        improveTextView.setId(R.id.cuu);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iB = a.b(getContext(), 1);
        layoutParams.topMargin = iB;
        layoutParams.gravity = 16;
        ImproveTextView improveTextView2 = this.f159219p;
        if (improveTextView2 == null) {
            o.o("singleTv");
            throw null;
        }
        improveTextView2.setTextSize(0, a.p(getContext(), R.dimen.f36708ia));
        ImproveTextView improveTextView3 = this.f159219p;
        if (improveTextView3 == null) {
            o.o("singleTv");
            throw null;
        }
        int i16 = iB * 2;
        int i17 = iB * 5;
        improveTextView3.setPadding(i16, i17, i16, i17);
        ImproveTextView improveTextView4 = this.f159219p;
        if (improveTextView4 == null) {
            o.o("singleTv");
            throw null;
        }
        improveTextView4.setMaxLines(1);
        ImproveTextView improveTextView5 = this.f159219p;
        if (improveTextView5 == null) {
            o.o("singleTv");
            throw null;
        }
        improveTextView5.setTextColor(a.d(getContext(), R.color.a0c));
        ImproveTextView improveTextView6 = this.f159219p;
        if (improveTextView6 == null) {
            o.o("singleTv");
            throw null;
        }
        improveTextView6.setBackground(a.i(getContext(), R.drawable.b26));
        View view = this.f159219p;
        if (view == null) {
            o.o("singleTv");
            throw null;
        }
        addView(view, layoutParams);
        this.contentTv = new ImproveTextView(getContext());
        getContentTv().setId(R.id.cut);
        getContentTv().setBackground(a.i(getContext(), R.drawable.b2i));
        getContentTv().setTextColor(a.d(getContext(), R.color.a0c));
        getContentTv().setTextSize(0, a.p(getContext(), R.dimen.f36708ia));
        getContentTv().setLineSpacing(a.a(getContext(), 4.75f), 1.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = iB;
        layoutParams2.gravity = 16;
        addView(getContentTv(), layoutParams2);
        w0 w0Var = new w0(getContext());
        w0Var.f180838q = new f(this);
        getContentTv().setOnTouchListener(w0Var);
        ImproveTextView improveTextView7 = new ImproveTextView(getContext());
        this.f159221r = improveTextView7;
        improveTextView7.setId(R.id.cup);
        ImproveTextView improveTextView8 = this.f159221r;
        if (improveTextView8 == null) {
            o.o("opTv");
            throw null;
        }
        improveTextView8.setBackground(a.i(getContext(), R.drawable.b1h));
        ImproveTextView improveTextView9 = this.f159221r;
        if (improveTextView9 == null) {
            o.o("opTv");
            throw null;
        }
        improveTextView9.setGravity(17);
        ImproveTextView improveTextView10 = this.f159221r;
        if (improveTextView10 == null) {
            o.o("opTv");
            throw null;
        }
        improveTextView10.setMaxLines(1);
        ImproveTextView improveTextView11 = this.f159221r;
        if (improveTextView11 == null) {
            o.o("opTv");
            throw null;
        }
        improveTextView11.setTextColor(a.d(getContext(), R.color.f36137vo));
        ImproveTextView improveTextView12 = this.f159221r;
        if (improveTextView12 == null) {
            o.o("opTv");
            throw null;
        }
        improveTextView12.setTextSize(0, a.p(getContext(), R.dimen.f36708ia));
        ImproveTextView improveTextView13 = this.f159219p;
        if (improveTextView13 == null) {
            o.o("singleTv");
            throw null;
        }
        improveTextView13.setTextSize(0, a.p(getContext(), R.dimen.f36708ia));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = iB * 4;
        View view2 = this.f159221r;
        if (view2 == null) {
            o.o("opTv");
            throw null;
        }
        addView(view2, layoutParams3);
        ImproveTextView improveTextView14 = this.f159219p;
        if (improveTextView14 == null) {
            o.o("singleTv");
            throw null;
        }
        improveTextView14.setVisibility(8);
        ImproveTextView improveTextView15 = this.f159221r;
        if (improveTextView15 == null) {
            o.o("opTv");
            throw null;
        }
        improveTextView15.setVisibility(8);
        ImproveTextView improveTextView16 = this.f159221r;
        if (improveTextView16 == null) {
            o.o("opTv");
            throw null;
        }
        improveTextView16.setOnClickListener(new rz3.g(this));
        ImproveTextView improveTextView17 = this.f159219p;
        if (improveTextView17 == null) {
            o.o("singleTv");
            throw null;
        }
        improveTextView17.setOnClickListener(new h(this));
        SnsMethodCalculate.markEndTimeMs("inflateXml", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = i18 - i16;
        if (i26 > 0) {
            f159215y = i26;
        }
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
    }

    public final void p() {
        SnsMethodCalculate.markStartTimeMs("shrinkContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        ImproveTextView improveTextView = this.f159221r;
        if (improveTextView == null) {
            o.o("opTv");
            throw null;
        }
        improveTextView.setTag(2);
        ImproveTextView improveTextView2 = this.f159221r;
        if (improveTextView2 == null) {
            o.o("opTv");
            throw null;
        }
        improveTextView2.setText(this.f159217n);
        getContentTv().setMaxLines(5);
        getContentTv().post(new n(this));
        SnsMethodCalculate.markEndTimeMs("shrinkContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
    }

    public final void setStateChangeListener(e listener) {
        SnsMethodCalculate.markStartTimeMs("setStateChangeListener", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        o.g(listener, "listener");
        this.f159222s = listener;
        SnsMethodCalculate.markEndTimeMs("setStateChangeListener", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
    }

    public ImproveContentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f159216m = "MicroMsg.Improve.ContentView[" + hashCode() + ']';
        String string = getContext().getString(R.string.j_3);
        o.f(string, "getString(...)");
        this.f159217n = string;
        String string2 = getContext().getString(R.string.j_2);
        o.f(string2, "getString(...)");
        this.f159218o = string2;
        o();
        this.f159227x = new m(this);
    }

    public ImproveContentView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f159216m = "MicroMsg.Improve.ContentView[" + hashCode() + ']';
        String string = getContext().getString(R.string.j_3);
        o.f(string, "getString(...)");
        this.f159217n = string;
        String string2 = getContext().getString(R.string.j_2);
        o.f(string2, "getString(...)");
        this.f159218o = string2;
        o();
        this.f159227x = new m(this);
    }
}
