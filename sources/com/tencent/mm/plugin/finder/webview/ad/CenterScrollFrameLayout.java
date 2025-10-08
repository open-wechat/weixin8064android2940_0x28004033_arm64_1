package com.tencent.mm.plugin.finder.webview.ad;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import ep2.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u000e\u0010\u000fB#\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u00a2\u0006\u0004\b\u000e\u0010\u0011R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/webview/ad/CenterScrollFrameLayout;", "Lcom/tencent/mm/plugin/finder/webview/ad/ScrollFrameLayout;", "", "y", "I", "getPeekHeight", "()I", "setPeekHeight", "(I)V", "peekHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class CenterScrollFrameLayout extends ScrollFrameLayout {

    /* renamed from: y, reason: from kotlin metadata */
    public int peekHeight;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CenterScrollFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final int getPeekHeight() {
        return this.peekHeight;
    }

    @Override // com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout
    public boolean i(float f16, float f17, int i16, int i17) {
        m2.j("Finder.CenterScrollFrameLayout", "distanceY:" + f17 + " velocityY:" + i17, null);
        return f17 >= 10.0f && Math.abs(i17) > Math.abs(i16) && Math.abs(f17) > Math.abs(f16);
    }

    @Override // com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout
    public void j() {
        m();
        h();
    }

    @Override // com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout
    public void k() {
        m();
        h();
    }

    @Override // com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout
    public void l(float f16) {
        if (getMPointerTranslateY() + f16 < 0.0f) {
            setMPointerTranslateY(0.0f);
        } else {
            setMPointerTranslateY(getMPointerTranslateY() + f16);
        }
        setTranslationY(getMPointerTranslateY());
        m2.j("Finder.CenterScrollFrameLayout", "translationY :" + getTranslationY() + " offsetY:" + f16, null);
    }

    public final void m() {
        if (getMPointerTranslateY() > getScrollDownLimit()) {
            ScrollFrameLayout.d(this, this.peekHeight, false, 0, new b(this), 6, null);
        } else {
            ScrollFrameLayout.d(this, 0.0f, false, 0, null, 15, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTranslationY(this.peekHeight);
        ScrollFrameLayout.d(this, 0.0f, false, 300, null, 8, null);
    }

    public final void setPeekHeight(int i16) {
        this.peekHeight = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CenterScrollFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        setAllowVerticalIntercept(true);
        setScrollDownLimit(context.getResources().getDimension(R.dimen.bo));
    }
}
