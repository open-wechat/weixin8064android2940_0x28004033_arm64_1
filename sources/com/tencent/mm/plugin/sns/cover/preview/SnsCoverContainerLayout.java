package com.tencent.mm.plugin.sns.cover.preview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import ay3.m;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SnsCoverActionStruct;
import com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.storage.s1;
import com.tencent.mm.plugin.sns.storage.v1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMOverScrollView;
import com.tencent.mm.ui.qg;
import di5.a;
import di5.p;
import iw3.i;
import iw3.j;
import iw3.k;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u001b\u0012\u0006\u0010/\u001a\u00020.\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u00a2\u0006\u0004\b2\u00103J\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fR*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R6\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010'\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0017\u0010-\u001a\u00020(8\u0006\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\u00a8\u00064"}, d2 = {"Lcom/tencent/mm/plugin/sns/cover/preview/SnsCoverContainerLayout;", "Landroid/widget/FrameLayout;", "Liw3/k;", "Landroidx/lifecycle/k0;", "Lcom/tencent/mm/plugin/sns/storage/s1;", "", "getPreviewType", "Liw3/j;", "getStatus", "Liw3/i;", "getSnsCoverReporter", "", "isPreview", "Loh5/f0;", "setPreview", "Lcom/tencent/mm/plugin/sns/cover/api/AbsSnsBackPreview;", "getSnsBackPreView", "Lkotlin/Function0;", "q", "Ldi5/a;", "getCoverClickListener", "()Ldi5/a;", "setCoverClickListener", "(Ldi5/a;)V", "coverClickListener", "Lkotlin/Function2;", "r", "Ldi5/p;", "getOnViewSizeChanged", "()Ldi5/p;", "setOnViewSizeChanged", "(Ldi5/p;)V", "onViewSizeChanged", "t", "I", "getExternalMargin", "()I", "setExternalMargin", "(I)V", "externalMargin", "Low3/a;", "u", "Low3/a;", "getCoverReporter", "()Low3/a;", "coverReporter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsCoverContainerLayout extends FrameLayout implements k, k0 {

    /* renamed from: d, reason: collision with root package name */
    public ViewGroup f154190d;

    /* renamed from: e, reason: collision with root package name */
    public AbsSnsBackPreview f154191e;

    /* renamed from: f, reason: collision with root package name */
    public final View f154192f;

    /* renamed from: g, reason: collision with root package name */
    public final View f154193g;

    /* renamed from: h, reason: collision with root package name */
    public final j f154194h;

    /* renamed from: i, reason: collision with root package name */
    public float f154195i;

    /* renamed from: m, reason: collision with root package name */
    public float f154196m;

    /* renamed from: n, reason: collision with root package name */
    public int f154197n;

    /* renamed from: o, reason: collision with root package name */
    public final int f154198o;

    /* renamed from: p, reason: collision with root package name */
    public int f154199p;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public a coverClickListener;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public p onViewSizeChanged;

    /* renamed from: s, reason: collision with root package name */
    public s1 f154202s;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public int externalMargin;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public final ow3.a coverReporter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsCoverContainerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f154194h = new j(true, false);
        SnsMethodCalculate.markStartTimeMs("getBackWidthAndHeight", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        int[] iArr = {qg.a(context).f196354a, 0};
        iArr[1] = (int) (iArr[0] * 1.7777778f);
        SnsMethodCalculate.markEndTimeMs("getBackWidthAndHeight", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        int i16 = iArr[1];
        this.f154197n = i16;
        this.f154198o = i16;
        this.coverReporter = new ow3.a();
        View view = new View(context);
        this.f154193g = view;
        View view2 = new View(context);
        this.f154192f = view2;
        view.setBackgroundResource(R.color.BW_20);
        view2.setBackgroundResource(R.color.a5r);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, i16);
        addView(view2, layoutParams);
        addView(view, layoutParams);
        v1 v1VarRb = l4.Rb();
        v1VarRb.getClass();
        SnsMethodCalculate.markStartTimeMs("getViewModel", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        SnsMethodCalculate.markEndTimeMs("getViewModel", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        m mVar = v1VarRb.f156417f;
        mVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getUserCover", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel");
        j0 j0Var = mVar.f10356e;
        SnsMethodCalculate.markEndTimeMs("getUserCover", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel");
        j0Var.observeForever(this);
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("onPostClose", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        m2.j("MicroMsg.SnsCoverContainerLayout", "[" + hashCode() + "] onPostClose", null);
        View view = this.f154193g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/cover/preview/SnsCoverContainerLayout", "onPostClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/cover/preview/SnsCoverContainerLayout", "onPostClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f154194h.f274829a = true;
        AbsSnsBackPreview absSnsBackPreview = this.f154191e;
        if (absSnsBackPreview != null) {
            absSnsBackPreview.onPostClose();
        }
        SnsMethodCalculate.markEndTimeMs("onPostClose", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("onPreClose", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        m2.j("MicroMsg.SnsCoverContainerLayout", "[" + hashCode() + "] onPreClose", null);
        AbsSnsBackPreview absSnsBackPreview = this.f154191e;
        if (absSnsBackPreview != null) {
            absSnsBackPreview.onPreClose();
        }
        SnsMethodCalculate.markEndTimeMs("onPreClose", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
    }

    public final void c(boolean z16, String userName) {
        SnsMethodCalculate.markStartTimeMs("setCoverReportData", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        o.g(userName, "userName");
        l0 l0Var = l0.f155111l0;
        boolean z17 = !this.f154194h.f274830b;
        l0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setSnsCoverActionData", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsCoverActionStruct snsCoverActionStruct = l0Var.Y;
        if (z17) {
            snsCoverActionStruct.f57590d = 1;
        } else if (z16) {
            snsCoverActionStruct.f57590d = 2;
        } else {
            snsCoverActionStruct.f57590d = 3;
        }
        snsCoverActionStruct.f57592f = snsCoverActionStruct.b("OwnerUsername", userName, true);
        SnsMethodCalculate.markEndTimeMs("setSnsCoverActionData", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markEndTimeMs("setCoverReportData", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(com.tencent.mm.plugin.sns.storage.s1 r18) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout.d(com.tencent.mm.plugin.sns.storage.s1):void");
    }

    public final a getCoverClickListener() {
        SnsMethodCalculate.markStartTimeMs("getCoverClickListener", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        a aVar = this.coverClickListener;
        SnsMethodCalculate.markEndTimeMs("getCoverClickListener", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        return aVar;
    }

    public final ow3.a getCoverReporter() {
        SnsMethodCalculate.markStartTimeMs("getCoverReporter", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        SnsMethodCalculate.markEndTimeMs("getCoverReporter", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        return this.coverReporter;
    }

    public final int getExternalMargin() {
        SnsMethodCalculate.markStartTimeMs("getExternalMargin", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        int i16 = this.externalMargin;
        SnsMethodCalculate.markEndTimeMs("getExternalMargin", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        return i16;
    }

    public final p getOnViewSizeChanged() {
        SnsMethodCalculate.markStartTimeMs("getOnViewSizeChanged", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        p pVar = this.onViewSizeChanged;
        SnsMethodCalculate.markEndTimeMs("getOnViewSizeChanged", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        return pVar;
    }

    public final int getPreviewType() {
        SnsMethodCalculate.markStartTimeMs("getPreviewType", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        AbsSnsBackPreview absSnsBackPreview = this.f154191e;
        int type = absSnsBackPreview != null ? absSnsBackPreview.getType() : 0;
        SnsMethodCalculate.markEndTimeMs("getPreviewType", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        return type;
    }

    public final AbsSnsBackPreview getSnsBackPreView() {
        SnsMethodCalculate.markStartTimeMs("getSnsBackPreView", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        AbsSnsBackPreview absSnsBackPreview = this.f154191e;
        SnsMethodCalculate.markEndTimeMs("getSnsBackPreView", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        return absSnsBackPreview;
    }

    @Override // iw3.k
    public i getSnsCoverReporter() {
        SnsMethodCalculate.markStartTimeMs("getSnsCoverReporter", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        SnsMethodCalculate.markEndTimeMs("getSnsCoverReporter", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        return this.coverReporter;
    }

    @Override // iw3.k
    public j getStatus() {
        SnsMethodCalculate.markStartTimeMs("getStatus", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        SnsMethodCalculate.markEndTimeMs("getStatus", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        return this.f154194h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        super.onAttachedToWindow();
        ViewGroup viewGroup = this;
        do {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewParent parent = viewGroup.getParent();
            viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup == null) {
                break;
            }
        } while (!(viewGroup instanceof MMOverScrollView));
        while (viewGroup != null) {
            this.f154190d = viewGroup;
            if (viewGroup.getId() == 16908290) {
                break;
            }
            ViewParent parent2 = viewGroup.getParent();
            viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        }
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        s1 s1Var = (s1) obj;
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        m2.j("MicroMsg.SnsCoverContainerLayout", "onChanged current:" + this.f154202s + " update:" + s1Var, null);
        s1 s1Var2 = this.f154202s;
        if (o.b(s1Var2 != null ? s1Var2.field_userName : null, s1Var != null ? s1Var.field_userName : null) && s1Var != null) {
            this.f154202s = s1Var;
            d(s1Var);
        }
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        super.onDetachedFromWindow();
        this.f154190d = null;
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        super.onLayout(z16, i16, i17, i18, i19);
        SnsMethodCalculate.markStartTimeMs("updateViewSize", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        if (z16) {
            getLocationInWindow(new int[2]);
            this.f154192f.setTranslationY(getHeight());
            this.f154193g.setTranslationY(-this.f154198o);
            this.f154197n = (int) (getWidth() * 1.7777778f);
            int height = getHeight();
            ViewGroup viewGroup = this.f154190d;
            if (viewGroup != null) {
                height = viewGroup.getHeight() - getContext().getResources().getDimensionPixelSize(R.dimen.f36543dn);
            }
            if (this.f154197n > height) {
                this.f154197n = height;
            }
            if (this.f154197n < getHeight()) {
                this.f154197n = getHeight();
            }
            this.f154195i = getHeight() - this.f154197n;
            int height2 = getHeight();
            int i26 = this.f154197n;
            this.f154196m = (height2 - i26) / 2;
            this.f154199p = (i26 - getHeight()) - this.externalMargin;
            m2.j("MicroMsg.SnsCoverContainerLayout", "updateViewSize: " + this.f154197n + ", " + this.f154199p, null);
            AbsSnsBackPreview absSnsBackPreview = this.f154191e;
            ViewGroup.LayoutParams layoutParams = absSnsBackPreview != null ? absSnsBackPreview.getLayoutParams() : null;
            if (layoutParams != null) {
                int i27 = layoutParams.height;
                int i28 = this.f154197n;
                if (i27 != i28) {
                    layoutParams.height = i28;
                    AbsSnsBackPreview absSnsBackPreview2 = this.f154191e;
                    if (absSnsBackPreview2 != null) {
                        absSnsBackPreview2.setLayoutParams(layoutParams);
                    }
                }
            }
            p pVar = this.onViewSizeChanged;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(this.f154197n), Integer.valueOf(this.f154199p));
            }
            AbsSnsBackPreview absSnsBackPreview3 = this.f154191e;
            if (o.a(absSnsBackPreview3 != null ? Float.valueOf(absSnsBackPreview3.getTranslationY()) : null, 0.0f)) {
                SnsMethodCalculate.markStartTimeMs("opening", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
                float f16 = this.f154195i;
                float f17 = this.f154196m;
                float f18 = ((f16 - f17) * 0.0f) + f17;
                AbsSnsBackPreview absSnsBackPreview4 = this.f154191e;
                if (absSnsBackPreview4 != null) {
                    absSnsBackPreview4.setTranslationY(f18);
                }
                SnsMethodCalculate.markEndTimeMs("opening", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
            }
            SnsMethodCalculate.markEndTimeMs("updateViewSize", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        } else {
            SnsMethodCalculate.markEndTimeMs("updateViewSize", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        }
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
    }

    public final void setCoverClickListener(a aVar) {
        SnsMethodCalculate.markStartTimeMs("setCoverClickListener", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        this.coverClickListener = aVar;
        SnsMethodCalculate.markEndTimeMs("setCoverClickListener", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
    }

    public final void setExternalMargin(int i16) {
        SnsMethodCalculate.markStartTimeMs("setExternalMargin", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        this.externalMargin = i16;
        SnsMethodCalculate.markEndTimeMs("setExternalMargin", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
    }

    public final void setOnViewSizeChanged(p pVar) {
        SnsMethodCalculate.markStartTimeMs("setOnViewSizeChanged", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        this.onViewSizeChanged = pVar;
        SnsMethodCalculate.markEndTimeMs("setOnViewSizeChanged", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
    }

    public final void setPreview(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setPreview", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        this.f154194h.f274830b = z16;
        SnsMethodCalculate.markEndTimeMs("setPreview", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
    }
}
