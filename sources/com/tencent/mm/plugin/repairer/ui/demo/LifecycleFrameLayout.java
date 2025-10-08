package com.tencent.mm.plugin.repairer.ui.demo;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.lifecycle.b0;
import androidx.lifecycle.m;
import androidx.lifecycle.y;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0004\u001a\u00020\u0003H\u0016R*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/demo/LifecycleFrameLayout;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/y;", "Landroidx/lifecycle/o;", "getLifecycle", "Lkotlin/Function0;", "Loh5/f0;", "e", "Ldi5/a;", "getOnRemove", "()Ldi5/a;", "setOnRemove", "(Ldi5/a;)V", "onRemove", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class LifecycleFrameLayout extends FrameLayout implements y {

    /* renamed from: d, reason: collision with root package name */
    public final b0 f148740d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public a onRemove;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LifecycleFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        o.g(context, "context");
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f148740d;
    }

    public final a getOnRemove() {
        return this.onRemove;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f148740d.f(m.ON_RESUME);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b0 b0Var = this.f148740d;
        b0Var.f(m.ON_PAUSE);
        b0Var.f(m.ON_DESTROY);
        a aVar = this.onRemove;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void setOnRemove(a aVar) {
        this.onRemove = aVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LifecycleFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, 0, 8, null);
        o.g(context, "context");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LifecycleFrameLayout(Context context, AttributeSet attributeSet, int i16, int i17, int i18, i iVar) {
        attributeSet = (i18 & 2) != 0 ? null : attributeSet;
        i16 = (i18 & 4) != 0 ? 0 : i16;
        i17 = (i18 & 8) != 0 ? 0 : i17;
        o.g(context, "context");
        super(context, attributeSet, i16, i17);
        this.f148740d = new b0(this);
    }
}
