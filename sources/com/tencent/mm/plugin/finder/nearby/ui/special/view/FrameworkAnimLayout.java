package com.tencent.mm.plugin.finder.nearby.ui.special.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RCLinearLayout;
import d05.z;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rg2.i2;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/ui/special/view/FrameworkAnimLayout;", "Lcom/tencent/mm/ui/widget/RCLinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FrameworkAnimLayout extends RCLinearLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameworkAnimLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context context = getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        i2 i2Var = (i2) zVar.a((AppCompatActivity) context).a(i2.class);
        i2Var.getClass();
        HashSet hashSet = i2Var.f345713d;
        hashSet.add(this);
        m2.j("LiveSquareFrameworkLoadingUIC", "attachAnimView: size=" + hashSet.size() + ", view=" + this, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Context context = getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        i2 i2Var = (i2) zVar.a((AppCompatActivity) context).a(i2.class);
        i2Var.getClass();
        HashSet hashSet = i2Var.f345713d;
        hashSet.remove(this);
        m2.j("LiveSquareFrameworkLoadingUIC", "detachAnimView: size=" + hashSet.size() + ", view=" + this, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameworkAnimLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
