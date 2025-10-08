package com.tencent.mm.ui.anim.content;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import iw4.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/ui/anim/content/AnimSizeRelativeLayout;", "Landroid/widget/RelativeLayout;", "Liw4/l;", "d", "Liw4/l;", "getSizeAnimController", "()Liw4/l;", "sizeAnimController", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public class AnimSizeRelativeLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final l sizeAnimController;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimSizeRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        l lVar = new l(this);
        lVar.f274850c = true;
        this.sizeAnimController = lVar;
    }

    public final l getSizeAnimController() {
        return this.sizeAnimController;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        this.sizeAnimController.d(z16, i16, i17, i18, i19);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        l lVar = this.sizeAnimController;
        oh5.l lVarF = lVar.f(i16, i17);
        if (lVarF != null) {
            super.onMeasure(i16, i17);
            setMeasuredDimension(((Number) lVarF.f319907d).intValue(), ((Number) lVarF.f319908e).intValue());
            return;
        }
        super.onMeasure(i16, i17);
        oh5.l lVarE = lVar.e(i16, i17);
        if (lVarE != null) {
            setMeasuredDimension(((Number) lVarE.f319907d).intValue(), ((Number) lVarE.f319908e).intValue());
        }
    }
}
