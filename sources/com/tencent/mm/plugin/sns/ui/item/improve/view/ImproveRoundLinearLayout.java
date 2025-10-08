package com.tencent.mm.plugin.sns.ui.item.improve.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import f04.c;
import hh0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0006B\u001b\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013B#\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b\u0012\u0010\u0016J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/view/ImproveRoundLinearLayout;", "Landroid/widget/LinearLayout;", "", "percent", "Loh5/f0;", "setRadius", "Lf04/c;", "d", "Lf04/c;", "getCornerRadius", "()Lf04/c;", "setCornerRadius", "(Lf04/c;)V", "cornerRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ImproveRoundLinearLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public c cornerRadius;

    /* renamed from: e, reason: collision with root package name */
    public float f159448e;

    /* renamed from: f, reason: collision with root package name */
    public final Path f159449f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveRoundLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f159448e = 0.5f;
        this.f159449f = new Path();
        a(context, attributeSet, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i16) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveRoundLinearLayout");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.G, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.cornerRadius = new c(dimension, dimension, dimension, dimension);
        setWillNotDraw(false);
        typedArrayObtainStyledAttributes.recycle();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveRoundLinearLayout");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00be  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void dispatchDraw(android.graphics.Canvas r15) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveRoundLinearLayout.dispatchDraw(android.graphics.Canvas):void");
    }

    public final c getCornerRadius() {
        SnsMethodCalculate.markStartTimeMs("getCornerRadius", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveRoundLinearLayout");
        c cVar = this.cornerRadius;
        SnsMethodCalculate.markEndTimeMs("getCornerRadius", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveRoundLinearLayout");
        return cVar;
    }

    public final void setCornerRadius(c cVar) {
        SnsMethodCalculate.markStartTimeMs("setCornerRadius", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveRoundLinearLayout");
        this.cornerRadius = cVar;
        SnsMethodCalculate.markEndTimeMs("setCornerRadius", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveRoundLinearLayout");
    }

    public final void setRadius(float f16) {
        SnsMethodCalculate.markStartTimeMs("setRadius", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveRoundLinearLayout");
        if (f16 >= 0.0f && f16 <= 0.5f) {
            this.f159448e = f16;
            invalidate();
        }
        SnsMethodCalculate.markEndTimeMs("setRadius", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveRoundLinearLayout");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveRoundLinearLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f159448e = 0.5f;
        this.f159449f = new Path();
        a(context, attributeSet, i16);
    }
}
