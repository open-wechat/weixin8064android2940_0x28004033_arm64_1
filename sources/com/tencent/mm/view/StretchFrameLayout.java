package com.tencent.mm.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import g4.u1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.p0;
import s65.s5;
import s65.t1;
import s65.t5;
import s65.u5;
import vk5.d0;
import vk5.g;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0002B'\b\u0007\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010!\u001a\u00020\f\u00a2\u0006\u0004\b\"\u0010#R.\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R.\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b\u00a8\u0006$"}, d2 = {"Lcom/tencent/mm/view/StretchFrameLayout;", "Landroid/widget/FrameLayout;", "Ls65/s5;", "value", "d", "Ls65/s5;", "getLayoutConfig", "()Ls65/s5;", "setLayoutConfig", "(Ls65/s5;)V", "layoutConfig", "", "", "e", "Ljava/util/List;", "getMStretchIds", "()Ljava/util/List;", "setMStretchIds", "(Ljava/util/List;)V", "mStretchIds", "Loh5/l;", "", "f", "Loh5/l;", "getMForceStretch", "()Loh5/l;", "setMForceStretch", "(Loh5/l;)V", "mForceStretch", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class StretchFrameLayout extends FrameLayout {

    /* renamed from: g, reason: collision with root package name */
    public static final t1 f200159g = new t1();

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public s5 layoutConfig;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public List mStretchIds;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public l mForceStretch;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StretchFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final s5 getLayoutConfig() {
        return this.layoutConfig;
    }

    public final l getMForceStretch() {
        return this.mForceStretch;
    }

    public final List<Integer> getMStretchIds() {
        return this.mStretchIds;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (this.layoutConfig == null) {
            return;
        }
        int i26 = i18 - i16;
        int i27 = i19 - i17;
        vk5.f fVar = new vk5.f((g) d0.h(new u1(this), new t5(this)));
        while (fVar.hasNext()) {
            View view = (View) fVar.next();
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            int i28 = ((FrameLayout.LayoutParams) layoutParams).gravity;
            int i29 = i28 & 7;
            int i36 = 0;
            int i37 = i29 != 3 ? i29 != 5 ? (i26 - measuredWidth) / 2 : i26 - measuredWidth : 0;
            int i38 = i28 & 112;
            if (i38 != 48) {
                i36 = i38 != 80 ? (i27 - measuredHeight) / 2 : i27 - measuredHeight;
            }
            view.layout(i37, i36, measuredWidth + i37, measuredHeight + i36);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015c  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.view.StretchFrameLayout.onMeasure(int, int):void");
    }

    public final void setLayoutConfig(s5 s5Var) {
        s5 s5Var2 = this.layoutConfig;
        this.layoutConfig = s5Var;
        if (o.b(s5Var2, s5Var)) {
            return;
        }
        s5 s5Var3 = this.layoutConfig;
        if (s5Var3 != null) {
            double d16 = getContext().getResources().getDisplayMetrics().widthPixels / 8;
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            double d17 = s5Var3.f352629a;
            layoutParams.width = d17 > 0.0d ? (int) (d17 * d16) : -2;
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            double d18 = s5Var3.f352630b;
            layoutParams2.height = d18 > 0.0d ? (int) (d18 * d16) : -2;
            vk5.f fVar = new vk5.f((g) d0.h(new u1(this), new u5(this)));
            while (fVar.hasNext()) {
                ViewGroup.LayoutParams layoutParams3 = ((View) fVar.next()).getLayoutParams();
                FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.gravity = s5Var3.f352631c;
                }
            }
        }
        requestLayout();
    }

    public final void setMForceStretch(l lVar) {
        o.g(lVar, "<set-?>");
        this.mForceStretch = lVar;
    }

    public final void setMStretchIds(List<Integer> list) {
        o.g(list, "<set-?>");
        this.mStretchIds = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StretchFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.mStretchIds = p0.f327427d;
        Boolean bool = Boolean.TRUE;
        this.mForceStretch = new l(bool, bool);
    }
}
