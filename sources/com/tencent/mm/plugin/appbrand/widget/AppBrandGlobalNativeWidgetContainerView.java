package com.tencent.mm.plugin.appbrand.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsoluteLayout;
import com.tencent.mm.plugin.appbrand.page.fa;
import com.tencent.mm.plugin.appbrand.page.ld;
import com.tencent.mm.plugin.appbrand.page.md;
import com.tencent.mm.plugin.appbrand.page.z9;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public class AppBrandGlobalNativeWidgetContainerView extends AbsoluteLayout implements md, fa, ma5.a {

    /* renamed from: d, reason: collision with root package name */
    public final AbsoluteLayout f85716d;

    /* renamed from: e, reason: collision with root package name */
    public final List f85717e;

    /* renamed from: f, reason: collision with root package name */
    public i f85718f;

    public AppBrandGlobalNativeWidgetContainerView(Context context) {
        super(context);
        this.f85717e = new LinkedList();
        this.f85718f = null;
        this.f85716d = this;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.fa
    public void d(int i16, int i17, int i18, int i19, View view) {
        AbsoluteLayout absoluteLayout = this.f85716d;
        if (absoluteLayout != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            ViewGroup.LayoutParams layoutParams = absoluteLayout.getLayoutParams();
            if (layoutParams == null) {
                absoluteLayout.setLayoutParams(new ViewGroup.LayoutParams(width, height));
            } else if (width != layoutParams.width || height != layoutParams.height) {
                layoutParams.width = width;
                layoutParams.height = height;
                absoluteLayout.setLayoutParams(layoutParams);
            }
            absoluteLayout.scrollTo(i16, i17);
        }
        Iterator it = this.f85717e.iterator();
        while (it.hasNext()) {
            z9 z9Var = (z9) ((ld) it.next());
            float f16 = i16;
            z9Var.f82216d = f16;
            z9Var.f82213a.setX(z9Var.f82214b + f16);
            z9Var.f82213a.setY(z9Var.f82215c + i17);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        i iVar = this.f85718f;
        if (iVar != null) {
            com.tencent.mm.plugin.appbrand.widget.halfscreen.b0 b0Var = (com.tencent.mm.plugin.appbrand.widget.halfscreen.b0) iVar;
            b0Var.getClass();
            kotlin.jvm.internal.o.d(view);
            b0Var.f85898a.i(canvas, view, com.tencent.mm.plugin.appbrand.widget.halfscreen.n.f85950e);
        }
        return super.drawChild(canvas, view, j16);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.md
    public void e(ld ldVar) {
        if (ldVar == null) {
            return;
        }
        this.f85717e.remove(ldVar);
    }

    @Override // ma5.a
    public boolean h0(Canvas canvas) {
        draw(canvas);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.md
    public void k(ld ldVar) {
        if (ldVar == null) {
            return;
        }
        List list = this.f85717e;
        if (list.contains(ldVar)) {
            return;
        }
        list.add(ldVar);
    }

    public void setCapsuleBarBackgroundRenderer(i iVar) {
        if (this.f85718f == iVar) {
            return;
        }
        this.f85718f = iVar;
        invalidate();
    }

    public AppBrandGlobalNativeWidgetContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f85717e = new LinkedList();
        this.f85718f = null;
        this.f85716d = this;
    }

    public AppBrandGlobalNativeWidgetContainerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f85717e = new LinkedList();
        this.f85718f = null;
        this.f85716d = this;
    }
}
