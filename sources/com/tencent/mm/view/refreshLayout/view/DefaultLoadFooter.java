package com.tencent.mm.view.refreshLayout.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import i75.c;
import i75.e;
import i75.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m75.b;
import oh5.k;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B%\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u000f\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/view/refreshLayout/view/DefaultLoadFooter;", "Landroid/widget/RelativeLayout;", "Li75/c;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Lm75/c;", "getSpinnerStyle", "()Lm75/c;", "spinnerStyle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DefaultLoadFooter extends RelativeLayout implements c {
    public DefaultLoadFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // i75.c
    public boolean a(boolean z16) {
        return true;
    }

    @Override // k75.e
    public void b(f refreshLayout, b oldState, b newState) {
        o.g(refreshLayout, "refreshLayout");
        o.g(oldState, "oldState");
        o.g(newState, "newState");
    }

    @Override // i75.g
    public void c(float f16, int i16, int i17) {
    }

    @Override // i75.g
    public void e(f refreshLayout, int i16, int i17) {
        o.g(refreshLayout, "refreshLayout");
    }

    @Override // i75.g
    public void f(f refreshLayout, int i16, int i17) {
        o.g(refreshLayout, "refreshLayout");
    }

    @Override // i75.g
    public void g(e kernel, int i16, int i17) {
        o.g(kernel, "kernel");
    }

    @Override // i75.g
    public m75.c getSpinnerStyle() {
        return m75.c.f303054b;
    }

    @Override // i75.g
    public View getView() {
        return this;
    }

    @Override // i75.g
    public int h(f refreshLayout, boolean z16) {
        o.g(refreshLayout, "refreshLayout");
        return 0;
    }

    @Override // i75.g
    public void i(boolean z16, float f16, int i16, int i17, int i18) {
    }

    public DefaultLoadFooter(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        throw new k("An operation is not implemented: Not yet implemented");
    }
}
