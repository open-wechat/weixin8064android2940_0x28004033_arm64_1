package com.tencent.mm.accessibility.core.provider;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.neattextview.textview.view.NeatTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\r\u0010\u000e\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/accessibility/core/provider/TextViewSpannedModifier;", "Lcom/tencent/mm/accessibility/core/provider/Provider;", "Landroid/view/View;", "view", "Landroid/text/style/ClickableSpan;", "getIfOnlyClickableSpan", "Landroid/view/accessibility/AccessibilityEvent;", "event", "Loh5/f0;", "dealAccEvent", "", "getAuthority", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class TextViewSpannedModifier extends Provider {
    public static final int $stable = 0;
    public static final TextViewSpannedModifier INSTANCE = new TextViewSpannedModifier();
    public static final String TAG = "MicroMsg.Acc.TextViewSpannedModifier";

    private TextViewSpannedModifier() {
    }

    private final ClickableSpan getIfOnlyClickableSpan(View view) {
        CharSequence charSequenceA;
        boolean z16 = view instanceof NeatTextView;
        if (!z16 && !(view instanceof TextView)) {
            return null;
        }
        if (!(view instanceof TextView)) {
            if (z16) {
                charSequenceA = ((NeatTextView) view).a();
                o.d(charSequenceA);
            }
            return null;
        }
        charSequenceA = ((TextView) view).getText();
        o.d(charSequenceA);
        if (!(charSequenceA instanceof Spanned)) {
            logMsg(TAG, view, "TextViewSpannedModifier," + ((Object) charSequenceA) + " type wrong:" + charSequenceA.getClass() + ' ');
            return null;
        }
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) charSequenceA).getSpans(0, charSequenceA.length(), ClickableSpan.class);
        if (clickableSpanArr.length == 1 && clickableSpanArr[0] != null) {
            logMsg(TAG, view, "TextViewSpannedModifier," + ((Object) charSequenceA) + " success get Span");
            ClickableSpan clickableSpan = clickableSpanArr[0];
            o.e(clickableSpan, "null cannot be cast to non-null type android.text.style.ClickableSpan");
            return clickableSpan;
        }
        return null;
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealAccEvent(View view, AccessibilityEvent event) {
        ClickableSpan ifOnlyClickableSpan;
        o.g(view, "view");
        o.g(event, "event");
        if (event.getEventType() == 1 && AccUtil.INSTANCE.isTouchExplorationEnable() && (ifOnlyClickableSpan = getIfOnlyClickableSpan(view)) != null) {
            ifOnlyClickableSpan.onClick(view);
        }
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public int getAuthority() {
        return 4;
    }
}
