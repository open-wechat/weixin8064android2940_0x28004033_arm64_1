package com.tencent.mm.plugin.recordvideo.ui.editor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/view/CustomAccessibilityViewTypeLayout;", "Landroid/widget/FrameLayout;", "", "getAccessibilityClassName", "", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "setAccessibilityClassName", "(Ljava/lang/String;)V", "accessibilityClassName", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class CustomAccessibilityViewTypeLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public String accessibilityClassName;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomAccessibilityViewTypeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null, 12, null);
        o.g(context, "context");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final String getAccessibilityClassName() {
        return this.accessibilityClassName;
    }

    public final void setAccessibilityClassName(String str) {
        o.g(str, "<set-?>");
        this.accessibilityClassName = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomAccessibilityViewTypeLayout(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, null, 8, null);
        o.g(context, "context");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.accessibilityClassName;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CustomAccessibilityViewTypeLayout(Context context, AttributeSet attributeSet, int i16, String accessibilityClassName, int i17, i iVar) {
        attributeSet = (i17 & 2) != 0 ? null : attributeSet;
        i16 = (i17 & 4) != 0 ? 0 : i16;
        accessibilityClassName = (i17 & 8) != 0 ? Button.class.getName() : accessibilityClassName;
        o.g(context, "context");
        o.g(accessibilityClassName, "accessibilityClassName");
        super(context, attributeSet, i16);
        this.accessibilityClassName = accessibilityClassName;
    }
}
