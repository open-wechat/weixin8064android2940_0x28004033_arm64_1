package com.tencent.mm.plugin.car_license_plate.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.widget.input.a5;
import com.tencent.mm.plugin.appbrand.widget.input.x5;
import com.tencent.mm.plugin.appbrand.widget.input.y5;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015B#\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\b\u0014\u0010\u0018J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016R.\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/car_license_plate/ui/RepeatKeyTouchFrameLayout;", "Landroid/widget/FrameLayout;", "Lcom/tencent/mm/plugin/appbrand/widget/input/x5;", "Landroid/view/View$OnClickListener;", "l", "Loh5/f0;", "setOnClickListener", "Lcom/tencent/mm/plugin/appbrand/widget/input/a5;", "value", "e", "Lcom/tencent/mm/plugin/appbrand/widget/input/a5;", "getRepeatKeyTouchListener", "()Lcom/tencent/mm/plugin/appbrand/widget/input/a5;", "setRepeatKeyTouchListener", "(Lcom/tencent/mm/plugin/appbrand/widget/input/a5;)V", "repeatKeyTouchListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-car-license-plate_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class RepeatKeyTouchFrameLayout extends FrameLayout implements x5 {

    /* renamed from: d, reason: collision with root package name */
    public final y5 f89258d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public a5 repeatKeyTouchListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatKeyTouchFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f89258d = new y5(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.x5
    public void a() {
        a5 a5Var = this.repeatKeyTouchListener;
        if (a5Var != null) {
            a5Var.a();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.x5
    public void b() {
        a5 a5Var = this.repeatKeyTouchListener;
        if (a5Var != null) {
            a5Var.b();
        }
    }

    public final a5 getRepeatKeyTouchListener() {
        return this.repeatKeyTouchListener;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f89258d.a(this, motionEvent);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        a5 a5Var = this.repeatKeyTouchListener;
        if (a5Var == null) {
            return false;
        }
        a5Var.a();
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
    }

    public final void setRepeatKeyTouchListener(a5 a5Var) {
        setClickable(a5Var != null);
        this.repeatKeyTouchListener = a5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatKeyTouchFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f89258d = new y5(this);
    }
}
