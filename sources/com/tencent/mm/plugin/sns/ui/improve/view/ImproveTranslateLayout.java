package com.tencent.mm.plugin.sns.ui.improve.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.r6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.tools.f4;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import rz3.k0;
import rz3.l0;
import rz3.m0;
import rz3.n0;
import rz3.o0;
import w90.e;
import x90.x;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\b\u001c\u0010\u001dB%\b\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\b\u001c\u0010 J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\f\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001b\u0010\u0011\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\u0010R(\u0010\u0017\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveTranslateLayout;", "Lcom/tencent/mm/view/x2c/X2CLinearLayout;", "Landroid/view/View;", "getContentView", "Landroid/widget/TextView;", "d", "Loh5/g;", "getBrandWordingTv", "()Landroid/widget/TextView;", "brandWordingTv", "e", "getResultTv", "resultTv", "Landroid/graphics/drawable/Drawable;", "f", "getLoadingDrawable", "()Landroid/graphics/drawable/Drawable;", "loadingDrawable", "<set-?>", "g", "Landroid/view/View;", "getTranslateLayout", "()Landroid/view/View;", "translateLayout", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public abstract class ImproveTranslateLayout extends X2CLinearLayout {

    /* renamed from: i */
    public static final int f159273i = Color.parseColor("#19000000");

    /* renamed from: d, reason: from kotlin metadata */
    public final g brandWordingTv;

    /* renamed from: e, reason: from kotlin metadata */
    public final g resultTv;

    /* renamed from: f, reason: from kotlin metadata */
    public final g loadingDrawable;

    /* renamed from: g, reason: from kotlin metadata */
    public View translateLayout;

    /* renamed from: h */
    public boolean f159278h;

    public ImproveTranslateLayout(Context context) {
        super(context);
        this.brandWordingTv = h.a(new l0(this));
        this.resultTv = h.a(new o0(this));
        this.loadingDrawable = h.a(new n0(this));
        setOrientation(1);
        View contentView = getContentView();
        if (contentView != null) {
            addView(contentView, new LinearLayout.LayoutParams(-1, -2));
        }
        setOnTouchListener(k0.f351200d);
    }

    public static final /* synthetic */ TextView d(ImproveTranslateLayout improveTranslateLayout) {
        SnsMethodCalculate.markStartTimeMs("access$getResultTv", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        TextView resultTv = improveTranslateLayout.getResultTv();
        SnsMethodCalculate.markEndTimeMs("access$getResultTv", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        return resultTv;
    }

    private final TextView getBrandWordingTv() {
        SnsMethodCalculate.markStartTimeMs("getBrandWordingTv", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        Object value = this.brandWordingTv.getValue();
        o.f(value, "getValue(...)");
        TextView textView = (TextView) value;
        SnsMethodCalculate.markEndTimeMs("getBrandWordingTv", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        return textView;
    }

    private final Drawable getLoadingDrawable() {
        SnsMethodCalculate.markStartTimeMs("getLoadingDrawable", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        Object value = this.loadingDrawable.getValue();
        o.f(value, "getValue(...)");
        Drawable drawable = (Drawable) value;
        SnsMethodCalculate.markEndTimeMs("getLoadingDrawable", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        return drawable;
    }

    private final TextView getResultTv() {
        SnsMethodCalculate.markStartTimeMs("getResultTv", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        Object value = this.resultTv.getValue();
        o.f(value, "getValue(...)");
        TextView textView = (TextView) value;
        SnsMethodCalculate.markEndTimeMs("getResultTv", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        return textView;
    }

    public void e(r6 r6Var, int i16, String str, String str2, boolean z16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("finishTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        j();
        SnsMethodCalculate.markStartTimeMs("updateTranslateResultSizeAndColor", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        getResultTv().setTextSize(1, 15 * a.q(getContext()));
        if (i16 == 1) {
            getResultTv().setTextColor(a.d(getContext(), R.color.a6m));
            getResultTv().setBackground(a.i(getContext(), R.drawable.b2i));
        } else if (i16 == 2) {
            getResultTv().setTextColor(a.d(getContext(), R.color.a6k));
        }
        SnsMethodCalculate.markEndTimeMs("updateTranslateResultSizeAndColor", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        if (x8.K0(str)) {
            getResultTv().setText(R.string.jgm);
        } else {
            getResultTv().setText(str);
            ((e) ((x) bv4.n0.c(x.class))).Ta(getResultTv(), 2);
        }
        getResultTv().setCompoundDrawables(null, null, null, null);
        if (z16 && eo.h.c(11)) {
            f4.b(getResultTv(), new m0(r6Var));
        }
        if (x8.K0(str2)) {
            getBrandWordingTv().setText(R.string.b6e);
        } else {
            getBrandWordingTv().setText(str2);
        }
        getBrandWordingTv().setVisibility(0);
        SnsMethodCalculate.markEndTimeMs("finishTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
    }

    public abstract View getContentView();

    public final View getTranslateLayout() {
        SnsMethodCalculate.markStartTimeMs("getTranslateLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        View view = this.translateLayout;
        SnsMethodCalculate.markEndTimeMs("getTranslateLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        return view;
    }

    public final void i() {
        SnsMethodCalculate.markStartTimeMs("hideTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        View view = this.translateLayout;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/view/ImproveTranslateLayout", "hideTranslate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveTranslateLayout", "hideTranslate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("hideTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
    }

    public final void j() {
        SnsMethodCalculate.markStartTimeMs("setupTranslateView", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        View view = this.translateLayout;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/view/ImproveTranslateLayout", "setupTranslateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveTranslateLayout", "setupTranslateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f159278h) {
            SnsMethodCalculate.markEndTimeMs("setupTranslateView", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
            return;
        }
        this.f159278h = true;
        View viewInflate = ad.b(getContext()).inflate(R.layout.bl5, (ViewGroup) this, false);
        this.translateLayout = viewInflate;
        addView(viewInflate);
        SnsMethodCalculate.markEndTimeMs("setupTranslateView", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
    }

    public final void k() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("startTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
        j();
        getResultTv().setCompoundDrawables(getLoadingDrawable(), null, null, null);
        getResultTv().setCompoundDrawablePadding(a.b(getContext(), 3));
        getResultTv().setText(R.string.jgo);
        f4.b(getResultTv(), null);
        getBrandWordingTv().setVisibility(4);
        getResultTv().setTextSize(0, getBrandWordingTv().getTextSize());
        getResultTv().setTextColor(getContext().getResources().getColor(R.color.a6l));
        SnsMethodCalculate.markEndTimeMs("startTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout");
    }

    public ImproveTranslateLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.brandWordingTv = h.a(new l0(this));
        this.resultTv = h.a(new o0(this));
        this.loadingDrawable = h.a(new n0(this));
        setOrientation(1);
        View contentView = getContentView();
        if (contentView != null) {
            addView(contentView, new LinearLayout.LayoutParams(-1, -2));
        }
        setOnTouchListener(k0.f351200d);
    }

    public ImproveTranslateLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.brandWordingTv = h.a(new l0(this));
        this.resultTv = h.a(new o0(this));
        this.loadingDrawable = h.a(new n0(this));
        setOrientation(1);
        View contentView = getContentView();
        if (contentView != null) {
            addView(contentView, new LinearLayout.LayoutParams(-1, -2));
        }
        setOnTouchListener(k0.f351200d);
    }
}
