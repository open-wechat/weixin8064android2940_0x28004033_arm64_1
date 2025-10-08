package com.tencent.mm.plugin.flutter.finder.live.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.lifecycle.b0;
import androidx.lifecycle.m;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/flutter/finder/live/base/view/LifeCycledFrameLayout;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/y;", "Landroidx/lifecycle/o;", "getLifecycle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-flutter-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class LifeCycledFrameLayout extends FrameLayout implements y {

    /* renamed from: d, reason: collision with root package name */
    public final b0 f129096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeCycledFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f129096d = new b0(this);
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f129096d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2.j("Finder.LifeCycledFrameLayout", "onAttachedToWindow...", null);
        b0 b0Var = this.f129096d;
        b0Var.f(m.ON_CREATE);
        b0Var.f(m.ON_START);
        b0Var.f(m.ON_RESUME);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2.j("Finder.LifeCycledFrameLayout", "onDetachedFromWindow... ", null);
        b0 b0Var = this.f129096d;
        b0Var.f(m.ON_PAUSE);
        b0Var.f(m.ON_STOP);
        b0Var.f(m.ON_DESTROY);
    }
}
