package com.tencent.mm.plugin.brandservice.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u0002\u00a2\u0006\u0004\b\n\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/brandservice/ui/widget/BizMaxSizeLinearLayout;", "Landroid/widget/LinearLayout;", "", "maxHeight", "Loh5/f0;", "setMaxHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class BizMaxSizeLinearLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f89213d;

    /* renamed from: e, reason: collision with root package name */
    public int f89214e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BizMaxSizeLinearLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f89213d = "MicroMsg.BizMaxSizeLinearLayout";
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18 = this.f89214e;
        if (i18 > 0) {
            i17 = View.MeasureSpec.makeMeasureSpec(i18, Integer.MIN_VALUE);
        }
        super.onMeasure(i16, i17);
    }

    public final void setMaxHeight(int i16) {
        this.f89214e = i16;
        m2.j(this.f89213d, "[setMaxHeight],maxHeight:" + this.f89214e, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BizMaxSizeLinearLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f89213d = "MicroMsg.BizMaxSizeLinearLayout";
    }
}
