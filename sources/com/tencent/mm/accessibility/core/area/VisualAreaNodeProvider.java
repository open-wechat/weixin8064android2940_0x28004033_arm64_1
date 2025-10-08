package com.tencent.mm.accessibility.core.area;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.tencent.mm.accessibility.core.provider.AccProviderFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB/\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\"\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0019\u0010\u0018\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/accessibility/core/area/VisualAreaNodeProvider;", "Landroid/view/accessibility/AccessibilityNodeProvider;", "Landroid/view/accessibility/AccessibilityNodeInfo;", "node", "Loh5/f0;", "modifyNodeRect", "", "virtualViewId", "action", "Landroid/os/Bundle;", "arguments", "", "performAction", "createAccessibilityNodeInfo", "Landroid/view/View;", "host", "Landroid/view/View;", "eLeft", "I", "eTop", "eRight", "eBottom", "Landroid/graphics/Rect;", "tmpRect", "Landroid/graphics/Rect;", "tmpRect2", "<init>", "(Landroid/view/View;IIII)V", "Companion", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class VisualAreaNodeProvider extends AccessibilityNodeProvider {
    public static final String TAG = "MicroMsg.Acc.VisualAreaNodeProvider";
    private final int eBottom;
    private final int eLeft;
    private final int eRight;
    private final int eTop;
    private final View host;
    private final Rect tmpRect;
    private final Rect tmpRect2;
    public static final int $stable = 8;

    public VisualAreaNodeProvider(View host, int i16, int i17, int i18, int i19) {
        o.g(host, "host");
        this.host = host;
        this.eLeft = i16;
        this.eTop = i17;
        this.eRight = i18;
        this.eBottom = i19;
        this.tmpRect = new Rect();
        this.tmpRect2 = new Rect();
    }

    private final void modifyNodeRect(AccessibilityNodeInfo accessibilityNodeInfo) {
        accessibilityNodeInfo.getBoundsInScreen(this.tmpRect);
        Rect rect = this.tmpRect;
        rect.left -= this.eLeft;
        rect.top -= this.eTop;
        rect.right += this.eRight;
        rect.bottom += this.eBottom;
        accessibilityNodeInfo.setBoundsInScreen(rect);
        AccProviderFactory.INSTANCE.dispatchNodeInfo(this.host, accessibilityNodeInfo);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo createAccessibilityNodeInfo(int virtualViewId) {
        if (virtualViewId != -1) {
            return null;
        }
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(this.host);
        this.host.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        if (this.host.isClickable() || this.host.isLongClickable()) {
            o.d(accessibilityNodeInfoObtain);
            modifyNodeRect(accessibilityNodeInfoObtain);
        }
        return accessibilityNodeInfoObtain;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public boolean performAction(int virtualViewId, int action, Bundle arguments) {
        return this.host.performAccessibilityAction(action, arguments);
    }
}
