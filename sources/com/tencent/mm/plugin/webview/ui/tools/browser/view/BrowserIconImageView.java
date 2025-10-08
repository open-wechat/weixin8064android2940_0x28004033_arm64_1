package com.tencent.mm.plugin.webview.ui.tools.browser.view;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/browser/view/BrowserIconImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class BrowserIconImageView extends AppCompatImageView {

    /* renamed from: f, reason: collision with root package name */
    public final int f173962f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BrowserIconImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        Drawable drawableMutate;
        super.drawableStateChanged();
        if (!isEnabled() || !isFocusable()) {
            Drawable drawable = getDrawable();
            drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate == null) {
                return;
            }
            drawableMutate.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_ATOP));
            return;
        }
        if (isPressed()) {
            Drawable drawable2 = getDrawable();
            drawableMutate = drawable2 != null ? drawable2.mutate() : null;
            if (drawableMutate == null) {
                return;
            }
            drawableMutate.setColorFilter(new PorterDuffColorFilter(this.f173962f, PorterDuff.Mode.SRC_ATOP));
            return;
        }
        Drawable drawable3 = getDrawable();
        drawableMutate = drawable3 != null ? drawable3.mutate() : null;
        if (drawableMutate == null) {
            return;
        }
        drawableMutate.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_ATOP));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrowserIconImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f173962f = getResources().getColor(R.color.UN_BW_0_Alpha_0_1);
    }
}
