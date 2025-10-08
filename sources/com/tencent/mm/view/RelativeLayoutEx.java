package com.tencent.mm.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.webview.ui.tools.widget.h1;
import kotlin.Metadata;
import s65.x4;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\fB\u001d\b\u0016\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019B%\b\u0016\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\b\u0018\u0010\u001cJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H\u0016R$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/view/RelativeLayoutEx;", "Landroid/widget/RelativeLayout;", "", "translationX", "Loh5/f0;", "setTranslationX", "alpha", "setTransitionAlpha", "translationY", "setTranslationY", "translationZ", "setTranslationZ", "Ls65/x4;", "d", "Ls65/x4;", "getTranslationCallback", "()Ls65/x4;", "setTranslationCallback", "(Ls65/x4;)V", "translationCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RelativeLayoutEx extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public x4 translationCallback;

    public RelativeLayoutEx(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final x4 getTranslationCallback() {
        return this.translationCallback;
    }

    @Override // android.view.View
    public void setTransitionAlpha(float f16) {
        super.setTransitionAlpha(f16);
        x4 x4Var = this.translationCallback;
        if (x4Var != null) {
            ((h1) x4Var).a(this);
        }
    }

    public final void setTranslationCallback(x4 x4Var) {
        this.translationCallback = x4Var;
    }

    @Override // android.view.View
    public void setTranslationX(float f16) {
        super.setTranslationX(f16);
        x4 x4Var = this.translationCallback;
        if (x4Var != null) {
            ((h1) x4Var).a(this);
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f16) {
        super.setTranslationY(f16);
        x4 x4Var = this.translationCallback;
        if (x4Var != null) {
            ((h1) x4Var).a(this);
        }
    }

    @Override // android.view.View
    public void setTranslationZ(float f16) {
        super.setTranslationZ(f16);
        x4 x4Var = this.translationCallback;
        if (x4Var != null) {
            ((h1) x4Var).a(this);
        }
    }

    public RelativeLayoutEx(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
